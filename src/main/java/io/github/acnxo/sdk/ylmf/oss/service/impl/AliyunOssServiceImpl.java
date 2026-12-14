package io.github.acnxo.sdk.ylmf.oss.service.impl;

import com.acanx.c.MimeConst;
import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import com.acanx.util.json.JSONConfig;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfClientException;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfErrorCode;
import io.github.acnxo.sdk.ylmf.oss.model.AliOssHttpResponse;
import io.github.acnxo.sdk.ylmf.oss.model.AliOssApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.UploadFileRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.open.util.OssV4SignUtil;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * AliyunOssServiceImpl
 *
 * @author CNXNC
 * @since 20261208
 */
public class AliyunOssServiceImpl {
    private static final Logger logger = LoggerFactory.getLogger(AliyunOssServiceImpl.class);

    /** BaseHTTP 通道请求超时（毫秒）：含请求体发送与响应读取，大文件需足够大 */
    static final int AUTIL_READ_TIMEOUT_MILLIS = 10 * 60 * 1000;
    /** OSS 错误响应 XML 解析（Code/Message） */
    private static final Pattern XML_CODE = Pattern.compile("<Code>(.*?)</Code>");
    private static final Pattern XML_MESSAGE = Pattern.compile("<Message>(.*?)</Message>");
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String X_OSS_CONTENT_SHA_256 = "x-oss-content-sha256";
    public static final String X_OSS_DATE = "x-oss-date";
    public static final String X_OSS_SECURITY_TOKEN = "x-oss-security-token";
    public static final String X_OSS_HASH_SHA_1 = "x-oss-hash-sha1";
    public static final String X_OSS_FORBID_OVERWRITE = "x-oss-forbid-overwrite";
    public static final String X_OSS_CALLBACK = "x-oss-callback";
    public static final String X_OSS_CALLBACK_VAR = "x-oss-callback-var";
    public static final String AUTHORIZATION = "Authorization";
    public static final String PUT = "PUT";
    public static final String NORMAL = "Normal";
    public static final String X_OSS_REQUEST_ID = "x-oss-request-id";
    public static final String OK = "OK";
    public static final String E_TAG = "ETag";

    /**
     *   直接上传
     *
     *
     */



    public static @NonNull ProApiResponse<UploadLocalFileRo> executeHttpPut(String url, Map<String, String> headers, byte[] content){
        logger.info("URL {}", StringUtil.maskToken(url, url.length()-36, url.length()-7));
        AliOssApiResponse<UploadFileRo> result = putUploadFileRest(url, headers, content);
        Map<String, String> headersMap = result.getHeaders();
        String etag = stripQuotes(result.getHeaders().get(E_TAG));
        String requestId = result.getHeaders().get(X_OSS_REQUEST_ID);
        logger.info("以下是接口响应头:");
        for (String header : headersMap.keySet()) {
            logger.info("{}: {}", header, headersMap.get(header));
        }
        if (AliOssApiResponse.isOK(result)){
            UploadLocalFileRo data = UploadLocalFileRo.from(result.getData());
            data.setRequestId(requestId);
            data.setEtag(etag);
            data.setUploadWay(NORMAL);
            return ProApiResponse.success(data, OK);
        } else {
            ProApiResponse<UploadLocalFileRo> rrr= new ProApiResponse<>(null);
            rrr.setCode(result.getCode());
            rrr.setMessage(result.getMessage());
            return rrr;
        }
    }

    public static @NonNull Map<String, String> getUploadRequestHeaders(String dateTime, String securityToken, String fileSha1, String flagOverWrite, String cbStr, String cbVarStr, String bucket, String object, String ak, String sk, String region) {
        Map<String, String> headers = new HashMap<>();
        headers.put(CONTENT_TYPE, MimeConst.OCTET_STREAM);
        headers.put(X_OSS_CONTENT_SHA_256, OssV4SignUtil.UNSIGNED_PAYLOAD);
        headers.put(X_OSS_DATE, dateTime);
        headers.put(X_OSS_SECURITY_TOKEN, securityToken);
        headers.put(X_OSS_HASH_SHA_1, fileSha1);
        headers.put(X_OSS_FORBID_OVERWRITE, flagOverWrite);
        headers.put(X_OSS_CALLBACK, cbStr);
        headers.put(X_OSS_CALLBACK_VAR, cbVarStr);
        // 2. V4 签名（与 SDK 同规则，TC-L2 逐字节比对）
        String resourcePath = "/" + bucket + "/" + object;
        String authorization = OssV4SignUtil.buildAuthorization(ak, sk, region, dateTime, PUT, resourcePath, null, headers, null);
        headers.put(AUTHORIZATION, authorization);
        return headers;
    }

    public static @NonNull Map<String, String> getHeaders(UploadSessionContext session, String dateTime, String cbStr, String cbVarStr, String bucket, String object, String sha1) {
        Map<String, String> headers = new HashMap<>();
        headers.put(CONTENT_TYPE, MimeConst.OCTET_STREAM);
        headers.put(X_OSS_CONTENT_SHA_256, OssV4SignUtil.UNSIGNED_PAYLOAD);
        headers.put(X_OSS_DATE, dateTime);
        headers.put(X_OSS_SECURITY_TOKEN, session.getSecurityToken());
        headers.put(X_OSS_HASH_SHA_1, sha1);
        headers.put(X_OSS_FORBID_OVERWRITE, "false");
        headers.put(X_OSS_CALLBACK, cbStr);
        headers.put(X_OSS_CALLBACK_VAR, cbVarStr);

        // 2. V4 签名（与 SDK 同规则，TC-L2 逐字节比对）
        String resourcePath = "/" + bucket + "/" + object;
        String authorization = OssV4SignUtil.buildAuthorization(
                session.getAccessKeyId(), session.getAccessKeySecret(), session.getRegion(),
                dateTime, PUT, resourcePath, null, headers, null);
        headers.put(AUTHORIZATION, authorization);
        return headers;
    }



    // ==================== 公共规则（与 SDK 行为对齐） ====================

    /** 构造 OSS 拒绝异常（与 SDK OSSException → 1201 契约一致） */
    private static YlmfClientException buildOssError(int status, String body) {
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


    public static AliOssHttpResponse putSingleDirectUploadRequest(String url, Map<String, String> headers, byte[] content) {
        HRequest request = HRequest.builder()
                .httpVersion(java.net.http.HttpClient.Version.HTTP_2)
                .method(PUT)
                .url(url)
                .headers(headers)
                // 原始字节请求体（autil-core 1.3.1-SNAPSHOT+ bodyBytes）：二进制保真，
                // 修复 String body（UTF-8 编码）导致的 InvalidSha1
                .bodyBytes(content)
                // BaseHTTP 默认 readTimeout 15s 不足，大文件/慢链路需放宽
                .readTimeout(AUTIL_READ_TIMEOUT_MILLIS)
                .build();
        HResponse response = BaseHTTP.getHttpResponse(request);
        int status = response.getStatusCode();
        String responseBody = response.getBody();
        Map<String, List<String>> responseHeaders = response.getHeaders();
        for (String key : headers.keySet()) {
            System.out.println(key + ": " + responseHeaders.get(key));
        }
        return new AliOssHttpResponse(status, null, responseBody);
    }

    /**
     *    上传结果转换
     *
     * @param url
     * @param headers
     * @param content
     * @return
     */
    public static AliOssApiResponse<UploadFileRo> putUploadFileRest(String url, Map<String, String> headers, byte[] content) {
        AliOssHttpResponse result = putSingleDirectUploadRequest(url, headers, content);
        if (AliOssHttpResponse.isSuccess(result) && AliOssHttpResponse.hasData(result)) {
            // 与 SDK 侧一致：打印回调响应体
            TypeReference<AliOssApiResponse<UploadFileRo>> typeReference = new TypeReference<>() {};
            AliOssApiResponse<UploadFileRo> response = JSONUtil.deserialize(result.getBody(), typeReference.getType(), JSONConfig.builder().build());
            response.setStatusCode(result.getStatusCode());
            response.setHeaders(new HashMap<>());
            return response;
        } else if (AliOssHttpResponse.isError(result)) {
            logger.error("BaseHTTP 请求异常: {}", result.getBody());
            throw new YlmfClientException(YlmfErrorCode.OSS_NETWORK_ERROR, result.getStatusCode() + " "  + result.getBody());
        }
        logger.error("HTTP 直传被 OSS 拒绝 status:{} body:{}", result.getStatusCode(), result.getBody());
        throw buildOssError(result.getStatusCode(), result.getBody());
    }



    /**
     *
     *
     *  分片上传
     *
     *
     *
     */


}
