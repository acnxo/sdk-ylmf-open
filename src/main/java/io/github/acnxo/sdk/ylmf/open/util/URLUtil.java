package io.github.acnxo.sdk.ylmf.open.util;

import com.acanx.c.Const;

import java.nio.charset.StandardCharsets;

/**
 * URLUtil
 *
 * @author CNXNC
 * @since 20261208
 */
public class URLUtil {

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



}
