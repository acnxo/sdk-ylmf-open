package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.Const;
import com.acanx.c.MimeConst;
import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import com.acanx.util.json.JSONConfig;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.common.CallbackResolver;
import io.github.acnxo.sdk.ylmf.open.context.OssUploadContext;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfClientException;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfErrorCode;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.UploadFileRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.open.upload.ConsoleProgressListener;
import io.github.acnxo.sdk.ylmf.open.upload.CountingInputStream;
import io.github.acnxo.sdk.ylmf.open.upload.ProgressCallback;
import io.github.acnxo.sdk.ylmf.open.util.OssV4SignUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * OssHttpUploadServiceImpl
 *
 * <p>HTTP 直传唯一实现（双客户端隔离重构后的通道整合）：承载请求组装（content-type / x-oss-*）、
 * V4 签名（{@link OssV4SignUtil}）、URL 构造、AUtil-HTTP BaseHTTP 通道发送、异常映射
 * （4xx/5xx → 1201、网络异常 → 1202、其他 → 1011）与 ETag 去引号等全部公共规则。
 * 异常统一经 {@link YlmfClientException} + {@link YlmfErrorCode} 输出（{@code [code:%d|message:%s]}）。</p>
 *
 * <ul>
 *   <li>发送：{@link HRequest}（java.net.http 内核）+ {@link BaseHTTP#getHttpResponse}；
 *       请求体使用 {@code bodyBytes(byte[])}（autil-core 1.3.1-SNAPSHOT+ 的原始字节能力），
 *       <b>任意二进制内容字节保真</b>（修复 InvalidSha1 问题）；</li>
 *   <li>进度：文件读取阶段经 {@link CountingInputStream} 计数（BaseHTTP 无发送阶段增量）；</li>
 *   <li>URL 风格：IP/localhost → 路径风格，域名（含 -internal）→ 虚拟主机风格（SDK OSSUtils 规则复刻）。</li>
 * </ul>
 *
 * <p><b>通道限制</b>：整文件内存驻留（byte[]），不适用超大文件（Apache 流式通道已下线，
 * 超大文件场景需拆分上传）。</p>
 *
 * <p><b>历史沿革</b>：原分层结构（{@code AbstractOssHttpUploadServiceImpl} 模板基类 +
 * {@code OssHttpAUtilUploadServiceImpl} 通道实现 + 本类选择器）在阿里云 SDK 与 Apache
 * httpclient5 通道相继下线后仅剩单一通道，已整合为单类实现（2026-08-28）。</p>
 *
 * @author CNXNC
 * @since 20260823
 * @deprecated 直传实现已由 {@link io.github.acnxo.sdk.oss.ali.service.impl.OssSingleDirectUploadServiceImpl}
 *             取代，仅保留用于平滑过渡，后续版本删除。
 */
@Deprecated(since = "0.0.6", forRemoval = true)
public class OssHttpUploadServiceImpl {

    private static final Logger logger = LoggerFactory.getLogger(OssHttpUploadServiceImpl.class);

    /** OSS 错误响应 XML 解析（Code/Message） */
    private static final Pattern XML_CODE = Pattern.compile("<Code>(.*?)</Code>");
    private static final Pattern XML_MESSAGE = Pattern.compile("<Message>(.*?)</Message>");

    /** BaseHTTP 通道请求超时（毫秒）：含请求体发送与响应读取，大文件需足够大 */
    static final int AUTIL_READ_TIMEOUT_MILLIS = 10 * 60 * 1000;

    /** 进度回调（null 时按文件大小创建默认 ConsoleProgressListener） */
    private final ProgressCallback progressCallback;

    public OssHttpUploadServiceImpl() {
        this(null);
    }

    /**
     * @param progressCallback 进度回调；null 时按文件大小创建默认 ConsoleProgressListener
     */
    public OssHttpUploadServiceImpl(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    public ProApiResponse<UploadLocalFileRo> upload(OssUploadContext ctx) {
        String bucket = ctx.getBucket().getBucket();
        String object = ctx.getBucket().getObject();
        String endpoint = ctx.getSession().getEndpoint();
        File localFile = new File(ctx.getFile().getFilePath());
        long fileSize = ctx.getFile().getFileSize();

        // 1. 组装请求头（值与 SDK 侧逐字节一致）
        String dateTime = OssV4SignUtil.nowDateTime();
        String cbStr = CallbackResolver.buildCallbackHeader(ctx.getCallback().getCallback());
        CallbackVar mergedVar = CallbackResolver.mergeVar(
                bucket, ctx.getCallback().getCallbackVar(), object, ctx.getFile().getFileSha1(), fileSize);
        String cbVarStr = CallbackResolver.buildCallbackVarHeader(mergedVar);

        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", MimeConst.OCTET_STREAM);
        headers.put("x-oss-content-sha256", OssV4SignUtil.UNSIGNED_PAYLOAD);
        headers.put("x-oss-date", dateTime);
        headers.put("x-oss-security-token", ctx.getSession().getSecurityToken());
        headers.put("x-oss-hash-sha1", ctx.getFile().getFileSha1());
        headers.put("x-oss-forbid-overwrite", "false");
        headers.put("x-oss-callback", cbStr);
        headers.put("x-oss-callback-var", cbVarStr);

        // 2. V4 签名（与 SDK 同规则，TC-L2 逐字节比对）
        String resourcePath = "/" + bucket + "/" + object;
        String authorization = OssV4SignUtil.buildAuthorization(
                ctx.getSession().getAccessKeyId(),
                ctx.getSession().getAccessKeySecret(),
                ctx.getSession().getRegion(),
                dateTime, "PUT", resourcePath, null, headers, null);
        headers.put("Authorization", authorization);

        // 3. 通道发送
        String url = buildObjectUrl(endpoint, bucket, object);
        long start = System.currentTimeMillis();
        try {
            // 与 SDK 一致：文件不存在等非法参数归入 1011 兜底（TC-L4-03）
            if (!localFile.exists() || !localFile.isFile()) {
                throw new IllegalArgumentException("文件不存在或不是有效文件: " + localFile.getAbsolutePath());
            }
            return executePut(url, headers, localFile, fileSize);
        } catch (YlmfClientException e) {
            // 服务端拒绝（1201）等已映射业务异常直接上抛，保持契约（避免被 1011 兜底吞掉）
            throw e;
        } catch (IOException e) {
            logger.error("HTTP 直传网络异常: {}", e.getMessage());
            throw new YlmfClientException(YlmfErrorCode.OSS_NETWORK_ERROR,
                    e.getClass().getSimpleName() + " " + e.getMessage(), e);
        } catch (RuntimeException e) {
            logger.error("HTTP 直传运行时异常: {}", e.getMessage());
            throw new YlmfClientException(YlmfErrorCode.SYSTEM_ERROR, e.getMessage(), e);
        } finally {
            logger.info("HTTP 直传结束 耗时: {}ms", System.currentTimeMillis() - start);
        }
    }

    /**
     * 通道发送（AUtil-HTTP BaseHTTP，java.net.http 内核）。
     *
     * @param url       已组装的完整上传 URL
     * @param headers   已签名的请求头（含 Authorization）
     * @param localFile 本地待上传文件（已校验存在）
     * @param fileSize  文件大小
     * @return 上传结果
     * @throws IOException 网络/IO 异常（上层映射 1202）
     */
    private ProApiResponse<UploadLocalFileRo> executePut(String url, Map<String, String> headers,
                                                         File localFile, long fileSize) throws IOException {
        ProgressCallback callback = resolveCallback(fileSize);
        // 读取文件（计数 + 进度回调；读取完成触发 done=true）
        byte[] content;
        try (CountingInputStream counting = new CountingInputStream(
                new FileInputStream(localFile), fileSize, callback)) {
            content = counting.readAllBytes();
        }

        logger.info("URL {}", StringUtil.maskToken(url, url.length()-36, url.length()-7));
        HRequest request = HRequest.builder()
                .httpVersion(java.net.http.HttpClient.Version.HTTP_2)
                .method("PUT")
                .url(url)
                .headers(headers)
                // 原始字节请求体（autil-core 1.3.1-SNAPSHOT+ bodyBytes）：二进制保真，
                // 修复 String body（UTF-8 编码）导致的 InvalidSha1
                .bodyBytes(content)
                // BaseHTTP 默认 readTimeout 15s 不足，大文件/慢链路需放宽
                .readTimeout(AUTIL_READ_TIMEOUT_MILLIS)
                .build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        if (response.isError()) {
            logger.error("BaseHTTP 请求异常: {}", response.getErrorMessage());
            throw new IOException(response.getErrorMessage());
        }

        int status = response.getStatusCode();
        String responseBody = response.getBody();
        ProApiResponse<UploadFileRo> res = null;
        if (status >= 200 && status < 300) {
            // 与 SDK 侧一致：打印回调响应体
            if (responseBody != null && !responseBody.isEmpty()) {
                TypeReference<ProApiResponse<UploadFileRo>> typeReference = new TypeReference<>() {};
                res = JSONUtil.deserialize(responseBody, typeReference.getType(), JSONConfig.builder().build());
            }
            String etag = stripQuotes(response.getHeader("ETag"));
            String requestId = response.getHeader("x-oss-request-id");
            Map<String, List<String>> headersMap = response.getHeaders();
            logger.info("以下是接口响应头:");
            for (Map.Entry<String, List<String>> entry : headersMap.entrySet()) {
                logger.info("{}: {}", entry.getKey(), entry.getValue());
            }
            UploadLocalFileRo data = UploadLocalFileRo.from(res == null ? null : res.getData());
            data.setEtag(etag);
            data.setRequestId(requestId);
            data.setUploadWay("Normal");
            return ProApiResponse.success(data, "OK");
        }
        logger.error("HTTP 直传被 OSS 拒绝 status:{} body:{}", status, responseBody);
        throw buildOssError(status, responseBody);
    }

    /** 进度回调解析：未注入时按文件大小创建默认 ConsoleProgressListener（与 SDK 侧输出口径一致） */
    private ProgressCallback resolveCallback(long fileSize) {
        return progressCallback != null ? progressCallback : new ConsoleProgressListener(fileSize);
    }

    // ==================== 公共规则（与 SDK 行为对齐） ====================

    /** 构造 OSS 拒绝异常（与 SDK OSSException → 1201 契约一致） */
    private YlmfClientException buildOssError(int status, String body) {
        String code = group(body, XML_CODE);
        String message = group(body, XML_MESSAGE);
        if (code == null || code.isEmpty()) {
            code = "HTTP_" + status;
        }
        if (message == null || message.isEmpty()) {
            message = "HTTP " + status;
        }
        return new YlmfClientException(YlmfErrorCode.OSS_SERVICE_ERROR, code + " " + message);
    }

    private static String group(String body, Pattern p) {
        if (body == null) {
            return null;
        }
        Matcher m = p.matcher(body);
        return m.find() ? m.group(1) : null;
    }

    /** ETag 头值去引号（SDK getETag() 实测返回去引号值，TC-L3 以 SDK 行为为基准） */
    private static String stripQuotes(String etag) {
        if (etag == null) {
            return null;
        }
        String v = etag.trim();
        if (v.length() >= 2 && v.startsWith("\"") && v.endsWith("\"")) {
            return v.substring(1, v.length() - 1);
        }
        return v;
    }

    // ==================== URL 构造（与 SDK OSSUtils 规则逐条复刻，TC-L1-02/03） ====================

    /**
     * 组装对象上传 URL：
     * <ul>
     *   <li>IP / localhost endpoint → 路径风格 {@code http://{endpoint}/{bucket}/{object}}
     *       （本地/MockOssServer 测试链路为纯 HTTP JDK HttpServer，协议必须为 http）；</li>
     *   <li>域名 endpoint（含 -internal 内网）→ 虚拟主机风格 {@code https://{bucket}.{endpoint}/{object}}
     *       （生产场景强制 TLS）。</li>
     * </ul>
     *
     * @param endpoint 纯 host（可含端口，如 127.0.0.1:44767 / oss-cn-shenzhen.aliyuncs.com）
     * @param bucket   存储桶
     * @param object   对象 key（未编码，内部按 SDK urlEncodeKey 规则分段编码）
     */
    public static String buildObjectUrl(String endpoint, String bucket, String object) {
        String encodedKey = urlEncodeKey(object);
        if (isIpOrLocalhost(endpoint)) {
            return "http://" + endpoint + "/" + bucket + "/" + encodedKey;
        }
        return "https://" + bucket + "." + endpoint + "/" + encodedKey;
    }

    /**
     * 对象 key 的 URL 编码（SDK {@code OSSUtils.urlEncodeKey} 复刻）：
     * 不以 '/' 开头时按 '/' 分段编码（段内 '/' → %2F、'~' → %7E 不还原），段间保留 '/'，
     * 末尾连续 '/' 保留；以 '/' 开头时整串编码。
     */
    static String urlEncodeKey(String key) {
        if (key.startsWith("/")) {
            return urlEncodeAll(key);
        }
        StringBuilder sb = new StringBuilder();
        String[] parts = key.split("/");
        sb.append(urlEncodeAll(parts[0]));
        for (int i = 1; i < parts.length; i++) {
            sb.append('/').append(urlEncodeAll(parts[i]));
        }
        // 末尾连续 '/' 保留（SDK 行为）
        for (int i = key.length() - 1; i >= 0 && key.charAt(i) == '/'; i--) {
            sb.append('/');
        }
        return sb.toString();
    }

    /**
     * 整串 URL 编码（SDK {@code HttpUtil.urlEncode(str, charset)} 复刻）：
     * URLEncoder + '+'→%20、'*'→%2A、'~'→%7E、'/'→%2F（不还原任何字符）。
     */
    static String urlEncodeAll(String value) {
        return java.net.URLEncoder.encode(value, StandardCharsets.UTF_8)
                .replace("+", "%20")
                .replace("*", "%2A")
                .replace("~", "%7E")
                .replace("/", "%2F");
    }

    /**
     * endpoint 是否为 IP / localhost（SDK {@code isIpOrLocalhost} 语义）：
     * true → 路径风格；false → 虚拟主机风格。
     */
    static boolean isIpOrLocalhost(String endpoint) {
        if (endpoint == null || endpoint.isEmpty()) {
            return false;
        }
        String host = endpoint;
        int colonIdx = host.indexOf(':');
        if (colonIdx > 0) {
            host = host.substring(0, colonIdx);
        }
        String h = host.toLowerCase();
        if (Const.LOCALHOST.equals(h) || h.startsWith("127.") || "::1".equals(h) || h.contains(":")) {
            return true;
        }
        return h.matches("\\d{1,3}(\\.\\d{1,3}){3}");
    }
}
