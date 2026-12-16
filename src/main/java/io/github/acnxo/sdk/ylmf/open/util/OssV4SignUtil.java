package io.github.acnxo.sdk.ylmf.open.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * OssV4SignUtil
 *
 * <p>阿里云 OSS V4 签名工具（OSS4-HMAC-SHA256，纯 JDK，无第三方依赖）。</p>
 *
 * <p>实现基准：与 aliyun-sdk-oss 3.18.5 {@code OSSV4Signer} 行为<b>逐字节一致</b>
 * （通过反编译字节码交叉验证，TC-L2 用例以 SDK 实际 Authorization 为比对基准）：</p>
 *
 * <ul>
 *   <li>参与签名的头 = 默认头（content-type / content-md5）∪ 全部 x-oss-* 头 ∪ 附加头（additional）；
 *       CanonicalHeaders 按头名小写字典序排列，值 trim。</li>
 *   <li>CanonicalRequest 的 SignedHeaders 行 = {@code join(";", additionalHeaders)}
 *       （SDK 语义：默认头与 x-oss-* 头无需列出，与 AWS SigV4 不同）。</li>
 *   <li>Payload 哈希：读取请求头 {@code x-oss-content-sha256}，缺省为 {@code UNSIGNED-PAYLOAD}。</li>
 *   <li>密钥链：{@code HMAC("aliyun_v4"+SK, date) → HMAC(region) → HMAC("oss") → HMAC("aliyun_v4_request")}。</li>
 *   <li>URL 编码：{@code urlEncode(v, true)} 保留 '/'；{@code urlEncode(v, false)} 转义 '/'。</li>
 * </ul>
 *
 * @author CNXNC
 * @since 20260823
 */
public final class OssV4SignUtil {

    /** 签名算法标识 */
    public static final String OSS4_HMAC_SHA256 = "OSS4-HMAC-SHA256";

    /** Scope 终止段（SDK 常量 aliyun_v4_request） */
    public static final String TERMINATOR = "aliyun_v4_request";

    /** 产品名（Scope 第三段） */
    public static final String PRODUCT = "oss";

    /** 未签名 payload 占位 */
    public static final String UNSIGNED_PAYLOAD = "UNSIGNED-PAYLOAD";

    /** 默认签名头（与 SDK DEFAULT_SIGNED_HEADERS 一致） */
    private static final Set<String> DEFAULT_SIGNED_HEADERS = Set.of("content-type", "content-md5");

    /** x-oss- 前缀 */
    private static final String X_OSS_PREFIX = "x-oss-";

    /** ISO8601 时间格式（x-oss-date，GMT） */
    private static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'").withZone(ZoneOffset.UTC);

    /** 日期格式（Scope 第一段） */
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd").withZone(ZoneOffset.UTC);

    private static final char[] HEX = "0123456789abcdef".toCharArray();

    private OssV4SignUtil() {
    }

    // ==================== 对外入口 ====================

    /**
     * 组装完整 Authorization 头（与 SDK {@code OSSV4Signer.sign} 一致）。
     *
     * @param accessKeyId   STS AccessKeyId
     * @param accessKeySecret STS AccessKeySecret
     * @param region        区域（如 cn-shenzhen）
     * @param dateTime      x-oss-date（ISO8601，如 20260823T120000Z；与签名时间必须一致）
     * @param method        HTTP 方法（PUT）
     * @param resourcePath  资源路径（"/" + object，未编码）
     * @param queryParams   查询参数（可为空）
     * @param headers       请求头（含 x-oss-* 系列；大小写不敏感）
     * @param additionalHeaders 附加签名头名（SDK 语义：默认头与 x-oss-* 之外的头；通常为空）
     * @return Authorization 头值
     */
    public static String buildAuthorization(String accessKeyId, String accessKeySecret, String region,
                                            String dateTime, String method, String resourcePath,
                                            Map<String, String> queryParams, Map<String, String> headers,
                                            Set<String> additionalHeaders) {
        String date = dateTime.substring(0, 8);
        Set<String> additional = resolveAdditionalSignedHeaders(headers, additionalHeaders);
        String canonicalRequest = buildCanonicalRequest(method, resourcePath, queryParams, headers, additional);
        String scope = buildScope(date, region);
        String stringToSign = buildStringToSign(canonicalRequest, dateTime, scope);
        byte[] signingKey = buildSigningKey(accessKeySecret, date, region);
        String signature = buildSignature(signingKey, stringToSign);
        return buildAuthorizationHeader(accessKeyId, scope, signature, additional);
    }

    /**
     * 生成当前 UTC 时间的 x-oss-date 值（ISO8601，yyyyMMdd'T'HHmmss'Z'）。
     */
    public static String nowDateTime() {
        return DATE_TIME_FORMAT.format(ZonedDateTime.now(ZoneOffset.UTC));
    }

    // ==================== CanonicalRequest ====================

    /**
     * 构建 CanonicalRequest（SDK {@code buildCanonicalRequest} 逐段复刻）。
     */
    public static String buildCanonicalRequest(String method, String resourcePath,
                                               Map<String, String> queryParams, Map<String, String> headers,
                                               Set<String> additionalSignedHeaders) {
        Set<String> additional = additionalSignedHeaders == null ? Set.of() : additionalSignedHeaders;
        StringBuilder sb = new StringBuilder();
        sb.append(method).append('\n');
        // CanonicalURI：encodePath=true（保留 '/'）
        sb.append(urlEncode(resourcePath, true)).append('\n');
        // CanonicalQueryString：TreeMap 字典序，key/value 均 urlEncode(false)，空值省略 "=value"
        sb.append(buildCanonicalQueryString(queryParams)).append('\n');
        // CanonicalHeaders：TreeMap（头名小写、值 trim），仅签名头
        sb.append(buildCanonicalHeaders(headers, additional)).append('\n');
        // SignedHeaders：join(";", additional)（SDK 语义，可为空串）
        sb.append(String.join(";", additional)).append('\n');
        // HashedPayload：x-oss-content-sha256 头值，缺省 UNSIGNED-PAYLOAD
        String contentSha256 = getHeader(headers, "x-oss-content-sha256");
        sb.append((contentSha256 == null || contentSha256.isEmpty()) ? UNSIGNED_PAYLOAD : contentSha256);
        return sb.toString();
    }

    private static String buildCanonicalQueryString(Map<String, String> queryParams) {
        if (queryParams == null || queryParams.isEmpty()) {
            return "";
        }
        // TreeMap 自然序（key 不转小写，SDK 行为）
        TreeMap<String, String> sorted = new TreeMap<>();
        queryParams.forEach((k, v) -> sorted.put(
                urlEncode(String.valueOf(k).trim(), false),
                v == null ? null : urlEncode(v.trim(), false)));
        StringBuilder sb = new StringBuilder();
        String sep = "";
        for (Map.Entry<String, String> e : sorted.entrySet()) {
            sb.append(sep).append(e.getKey());
            if (e.getValue() != null && !e.getValue().isEmpty()) {
                sb.append('=').append(e.getValue());
            }
            sep = "&";
        }
        return sb.toString();
    }

    private static String buildCanonicalHeaders(Map<String, String> headers, Set<String> additionalSignedHeaders) {
        TreeMap<String, String> sorted = new TreeMap<>();
        if (headers != null) {
            for (Map.Entry<String, String> e : headers.entrySet()) {
                String lower = e.getKey().toLowerCase();
                if (hasSignedHeaders(lower, additionalSignedHeaders)) {
                    sorted.put(lower, e.getValue() == null ? "" : e.getValue().trim());
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : sorted.entrySet()) {
            sb.append(e.getKey()).append(':').append(e.getValue()).append('\n');
        }
        return sb.toString();
    }

    /**
     * 解析附加签名头（SDK {@code resolveAdditionalSignedHeaders} 复刻）：
     * 调用方声明 ∩ 实际存在于请求头 ∩ 非默认头 ∩ 非 x-oss-*。
     */
    static Set<String> resolveAdditionalSignedHeaders(Map<String, String> headers, Set<String> additionalHeaders) {
        TreeSet<String> result = new TreeSet<>();
        if (additionalHeaders == null || headers == null) {
            return result;
        }
        for (String name : additionalHeaders) {
            String lower = name.toLowerCase();
            if (headers.keySet().stream().anyMatch(k -> k.toLowerCase().equals(lower))
                    && !hasDefaultSignedHeaders(lower)) {
                result.add(lower);
            }
        }
        return result;
    }

    private static boolean hasSignedHeaders(String lower, Set<String> additionalSignedHeaders) {
        return hasDefaultSignedHeaders(lower) || additionalSignedHeaders.contains(lower);
    }

    private static boolean hasDefaultSignedHeaders(String lower) {
        return DEFAULT_SIGNED_HEADERS.contains(lower) || lower.startsWith(X_OSS_PREFIX);
    }

    // ==================== StringToSign / Scope / 密钥链 ====================

    /**
     * 构建 StringToSign（SDK {@code buildStringToSign} 复刻）。
     */
    public static String buildStringToSign(String canonicalRequest, String dateTime, String scope) {
        return OSS4_HMAC_SHA256 + "\n"
                + dateTime + "\n"
                + scope + "\n"
                + sha256Hex(canonicalRequest.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 构建 Scope：{date}/{region}/oss/aliyun_v4_request。
     */
    public static String buildScope(String date, String region) {
        return date + "/" + region + "/" + PRODUCT + "/" + TERMINATOR;
    }

    /**
     * 密钥链推导（SDK {@code buildSigningKey} 复刻，TC-SIGN-08 逐步断言）。
     */
    public static byte[] buildSigningKey(String accessKeySecret, String date, String region) {
        byte[] dateKey = hmacSha256(("aliyun_v4" + accessKeySecret).getBytes(StandardCharsets.UTF_8),
                date.getBytes(StandardCharsets.UTF_8));
        byte[] regionKey = hmacSha256(dateKey, region.getBytes(StandardCharsets.UTF_8));
        byte[] serviceKey = hmacSha256(regionKey, PRODUCT.getBytes(StandardCharsets.UTF_8));
        return hmacSha256(serviceKey, TERMINATOR.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 计算最终签名（hex）。
     */
    public static String buildSignature(byte[] signingKey, String stringToSign) {
        return hex(hmacSha256(signingKey, stringToSign.getBytes(StandardCharsets.UTF_8)));
    }

    /**
     * 组装 Authorization 头（SDK {@code buildAuthorization} 复刻）。
     */
    public static String buildAuthorizationHeader(String accessKeyId, String scope, String signature,
                                                  Set<String> additionalSignedHeaders) {
        StringBuilder sb = new StringBuilder();
        sb.append(OSS4_HMAC_SHA256)
                .append(" Credential=").append(accessKeyId).append('/').append(scope);
        if (additionalSignedHeaders != null && !additionalSignedHeaders.isEmpty()) {
            sb.append(",AdditionalHeaders=").append(String.join(";", additionalSignedHeaders));
        }
        sb.append(",Signature=").append(signature);
        return sb.toString();
    }

    // ==================== 编码 / 哈希 ====================

    /**
     * URL 编码（SDK {@code HttpUtil.urlEncode(str, encodePath)} 复刻）：
     * URLEncoder 输出后还原 '~'（%7E→~），encodePath=true 时还原 '/'（%2F→/），
     * false 时 '/' 保持 %2F 转义。
     */
    public static String urlEncode(String value, boolean encodePath) {
        if (value == null) {
            return "";
        }
        String encoded = java.net.URLEncoder.encode(value, StandardCharsets.UTF_8)
                .replace("+", "%20")
                .replace("*", "%2A")
                .replace("%7E", "~");
        if (encodePath) {
            encoded = encoded.replace("%2F", "/");
        }
        return encoded;
    }

    /**
     * 从请求头取头值（键大小写不敏感）。
     */
    public static String getHeader(Map<String, String> headers, String name) {
        if (headers == null) {
            return null;
        }
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey().equalsIgnoreCase(name)) {
                return e.getValue();
            }
        }
        return null;
    }

    private static byte[] hmacSha256(byte[] key, byte[] data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return mac.doFinal(data);
        } catch (Exception e) {
            throw new IllegalStateException("HmacSHA256 不可用", e);
        }
    }

    static String sha256Hex(byte[] data) {
        try {
            return hex(MessageDigest.getInstance("SHA-256").digest(data));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 不可用", e);
        }
    }

    private static String hex(byte[] bytes) {
        char[] out = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int v = bytes[i] & 0xFF;
            out[i * 2] = HEX[v >>> 4];
            out[i * 2 + 1] = HEX[v & 0x0F];
        }
        return new String(out);
    }

    // ==================== 调试辅助 ====================

    /**
     * 输出签名中间产物（CanonicalRequest / StringToSign），用于 TC-SIGN-01/02 逐段断言与排障。
     */
    public static String canonicalRequest(String method, String resourcePath,
                                          Map<String, String> queryParams, Map<String, String> headers,
                                          Set<String> additionalHeaders) {
        Set<String> additional = resolveAdditionalSignedHeaders(headers, additionalHeaders);
        return buildCanonicalRequest(method, resourcePath, queryParams, headers, additional);
    }

    /**
     * 附加头名集合序列化（调试/断言用）。
     */
    public static String joinAdditionalHeaders(Set<String> additionalHeaders) {
        if (additionalHeaders == null) {
            return "";
        }
        return additionalHeaders.stream().sorted().collect(Collectors.joining(";"));
    }
}
