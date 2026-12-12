package io.github.acnxo.sdk.oss.ali.service.impl;

import com.acanx.c.MimeConst;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import com.acanx.util.json.JSONConfig;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.common.CallbackResolver;
import io.github.acnxo.sdk.ylmf.open.context.OSSBucketContext;
import io.github.acnxo.sdk.ylmf.open.context.OssUploadContext;
import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;
import io.github.acnxo.sdk.ylmf.open.dto.CallbackMeta;
import io.github.acnxo.sdk.ylmf.open.dto.PendingFileMeta;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfClientException;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfErrorCode;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.oss.ali.model.OssUploadRestIn;
import io.github.acnxo.sdk.ylmf.open.rio.UploadFileRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.oss.ali.service.OssUploadService;
import io.github.acnxo.sdk.ylmf.open.service.impl.MultipartSwitch;
import io.github.acnxo.sdk.ylmf.open.upload.ConsoleProgressListener;
import io.github.acnxo.sdk.ylmf.open.upload.CountingInputStream;
import io.github.acnxo.sdk.ylmf.open.upload.ProgressCallback;
import io.github.acnxo.sdk.ylmf.open.util.UploadUtil;
import io.github.acnxo.sdk.ylmf.open.util.OssV4SignUtil;
import io.github.acnxo.sdk.ylmf.open.util.URLUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * OssMultipartUploadService
 *
 * <p>OSS 分片上传（Multipart Upload）独立实现（方案：OssMultipartUploadDesign.md）。
 * 与 {@link OssSingleDirectUploadServiceImpl} 完全隔离：不共享状态、不修改现有直传逻辑。
 * 复用同一套 V4 签名（{@link OssV4SignUtil}）、回调组装（{@link CallbackResolver}）
 * 与通道（BaseHTTP），仅将「单次 PUT 整文件」改为「init → 分片 PUT → complete」三步。</p>
 *
 * <ul>
 *   <li>三步协议：① {@code POST ?sequential&uploads} 发起取 uploadId（Sequential 顺序分片，
 *       115 登记的必要条件，见 {@link #initiateUpload}）；② {@code PUT ?partNumber&uploadId}
 *       逐片上传（V1 顺序，并发参数预留）；③ {@code POST ?uploadId} 提交分片清单完成，
 *       complete 请求带 {@code x-oss-callback} 触发 115 回调登记；</li>
 *   <li>异常清理：分片中途失败时 abort（{@code DELETE ?uploadId}）释放未完成任务，再按
 *       1201/1202/1011 映射上抛；</li>
 *   <li>内存：任意时刻只驻留一个分片（默认 5MB，可配置），峰值内存与文件大小无关。</li>
 * </ul>
 *
 * <p>开关与参数见 {@link MultipartSwitch}（默认关闭，试验失败可关开关回退直传）。</p>
 *
 * @author CNXNC
 * @since 20260829
 */
public class OssMultipartUploadV2ServiceImpl implements OssUploadService {

    private static final Logger logger = LoggerFactory.getLogger(OssMultipartUploadV2ServiceImpl.class);

    /** BaseHTTP 通道请求超时（毫秒）：与直传一致，大文件分片链路需足够大 */
    private static final int AUTIL_READ_TIMEOUT_MILLIS = 10 * 60 * 1000;

    /** OSS 错误响应 XML 解析（Code/Message） */
    private static final Pattern XML_CODE = Pattern.compile("<Code>(.*?)</Code>");
    private static final Pattern XML_MESSAGE = Pattern.compile("<Message>(.*?)</Message>");

    /** 发起分片响应中的 UploadId 解析 */
    private static final Pattern XML_UPLOAD_ID = Pattern.compile("<UploadId>(.*?)</UploadId>");

    /** 进度回调（null 时按文件大小创建默认 ConsoleProgressListener） */
    private final ProgressCallback progressCallback;

    public OssMultipartUploadV2ServiceImpl() {
        this(null);
    }

    /**
     * @param progressCallback 进度回调；null 时按文件大小创建默认 ConsoleProgressListener
     */
    public OssMultipartUploadV2ServiceImpl(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    /**
     * 分片上传入口（与 {@link OssSingleDirectUploadServiceImpl#upload} 同签名，门面按开关/阈值分发）。
     *
     * @param ctx 统一上传上下文
     * @return 上传结果
     */
    @Override
    public ProApiResponse<UploadLocalFileRo> upload(OssUploadContext ctx) {
        OssUploadRestIn in = UploadUtil.convertOssUploadContextToUploadRestIn(ctx.getSession(), ctx.getBucket(), ctx.getFile(), ctx.getCallback());
        return upload(in);
    }

    // ==================== ① 发起分片 ====================

    /**
     * 发起分片（POST /{bucket}/{object}?sequential&uploads），解析响应中的 uploadId。
     *
     * <p>必须携带 {@code sequential} 空值参数（Sequential 顺序分片模式）：P1 实证（E6）
     * 证实 115 的 fhnfile bucket 仅对 Sequential 模式分片在 complete 时触发回调登记，
     * 标准模式（仅 {@code ?uploads}）complete 返回 2xx 但不登记——与 OpenList 对接 115Open
     * 的 Go 实现（{@code InitiateMultipartUpload(object, oss.Sequential())}）行为一致。</p>
     *
     * <p>请求头与直传对齐（含 x-oss-hash-sha1 全文件 sha1）；回调不在此请求携带
     * （OSS 标准行为：回调随 complete 触发）。</p>
     *
     * @param in 统一上传上下文
     * @return uploadId
     * @throws IOException 网络/IO 异常
     */
    private String initiateUpload(OssUploadRestIn in) throws IOException {
        String bucket = in.getBucket();
        String object = in.getObject();
        String resourcePath = "/" + bucket + "/" + object;
        // sequential 空值参数：参与 V4 签名（CanonicalQueryString 空值省略 "=value"），
        // URL 形态 ?sequential&uploads（与 aliyun-oss-go-sdk oss.Sequential() 逐字节一致）
        Map<String, String> queryParams = Map.of("sequential", "", "uploads", "");

        Map<String, String> headers = baseHeaders(in);
        headers.put("x-oss-hash-sha1", in.getFileSha1());

        String url = buildUrl(in.getEndpoint(), bucket, object, "sequential&uploads");
        HResponse response = send("POST", url, resourcePath, queryParams, headers, in, null);
        if (response.isError()) {
            throw new IOException(response.getErrorMessage());
        }
        int status = response.getStatusCode();
        String body = response.getBody();
        if (status >= 200 && status < 300) {
            String uploadId = group(body, XML_UPLOAD_ID);
            if (uploadId == null || uploadId.isEmpty()) {
                throw new YlmfClientException(YlmfErrorCode.SYSTEM_ERROR,
                        "发起分片响应缺少 UploadId: " + body);
            }
            return uploadId;
        }
        throw buildOssError(status, body);
    }

    // ==================== ② 上传分片 ====================

    /**
     * 逐片上传（V1 顺序分片）：单次流式读取一个分片后立即发送，内存只驻留单片。
     *
     * <p>分片大小来自 {@link MultipartSwitch#partSizeBytes()}（可配置）；最后一片
     * 以实际读取为准（可小于分片大小）。并发参数（{@link MultipartSwitch#concurrency()}）
     * 首版预留：仅顺序执行，稳定后再放开并发。</p>
     *
     * @param restIn      统一上传上下文
     * @param localFile 本地待上传文件（已校验存在）
     * @param fileSize 文件大小
     * @param uploadId 发起分片返回的 uploadId
     * @return 分片清单（partNumber + ETag）
     * @throws IOException 网络/IO 异常
     */
    private List<PartEtag> uploadParts(OssUploadRestIn restIn, File localFile, long fileSize,
                                       String uploadId) throws IOException {
        int concurrency = MultipartSwitch.concurrency();
        if (concurrency > 1) {
            logger.warn("并发分片暂未启用（V1 顺序上传），当前配置 concurrency={}", concurrency);
        }
        int partSize = MultipartSwitch.partSizeBytes();
        List<PartEtag> parts = new ArrayList<>();
        ProgressCallback callback = resolveCallback(fileSize);
        try (CountingInputStream in = new CountingInputStream(
                new FileInputStream(localFile), fileSize, callback)) {
            long remaining = fileSize;
            int partNumber = 1;
            while (remaining > 0) {
                int len = (int) Math.min(partSize, remaining);
                byte[] part = readFully(in, len);
                String etag = uploadPart(restIn, partNumber, uploadId, part);
                parts.add(new PartEtag(partNumber, etag));
                logger.info("分片上传完成 partNumber={} size={} etag={}",
                        partNumber, part.length, etag);
                partNumber++;
                remaining -= part.length;
            }
        }
        logger.info("分片全部上传完成 parts={} uploadId={}", parts.size(), uploadId);
        return parts;
    }

    /**
     * 上传单个分片（PUT /{bucket}/{object}?partNumber={n}&uploadId={id}），返回 ETag。
     *
     * @param restIn       统一上传上下文
     * @param partNumber 分片序号（1 起）
     * @param uploadId   uploadId
     * @param part       分片字节（内存只驻留当前分片）
     * @return 分片 ETag（去引号）
     * @throws IOException 网络/IO 异常
     */
    private String uploadPart(OssUploadRestIn restIn, int partNumber, String uploadId, byte[] part)
            throws IOException {
        String bucket = restIn.getBucket();
        String object = restIn.getObject();
        String resourcePath = "/" + bucket + "/" + object;
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("partNumber", String.valueOf(partNumber));
        queryParams.put("uploadId", uploadId);

        Map<String, String> headers = baseHeaders(restIn);
        String query = "partNumber=" + partNumber + "&uploadId=" + uploadId;
        String url = buildUrl(restIn.getEndpoint(), bucket, object, query);
        HResponse response = send("PUT", url, resourcePath, queryParams, headers, restIn, part);
        if (response.isError()) {
            throw new IOException(response.getErrorMessage());
        }
        int status = response.getStatusCode();
        if (status >= 200 && status < 300) {
            String etag = stripQuotes(response.getHeader("ETag"));
            if (etag == null || etag.isEmpty()) {
                throw new YlmfClientException(YlmfErrorCode.SYSTEM_ERROR,
                        "分片上传响应缺少 ETag partNumber=" + partNumber);
            }
            return etag;
        }
        throw buildOssError(status, response.getBody());
    }

    // ==================== ③ 完成分片 ====================

    /**
     * 完成分片（POST /{bucket}/{object}?uploadId={id}），提交分片清单 XML；
     * 携带 x-oss-callback / x-oss-callback-var 触发 115 回调登记，与直传回调语义一致。
     *
     * @param in      统一上传上下文
     * @param uploadId uploadId
     * @param parts    分片清单（partNumber + ETag，须按序）
     * @return 上传结果（回调响应体 + 合并对象 ETag/requestId）
     * @throws IOException 网络/IO 异常
     */
    private ProApiResponse<UploadLocalFileRo> completeUpload(OssUploadRestIn in, String uploadId,
                                                             List<PartEtag> parts) throws IOException {
        String bucket = in.getBucket();
        String object = in.getObject();
        String resourcePath = "/" + bucket + "/" + object;
        Map<String, String> queryParams = Map.of("uploadId", uploadId);

        Map<String, String> headers = baseHeaders(in);
        // 回调随 complete 触发（OSS 标准行为），头值与直传逐字节一致
        CallbackVar mergedVar = CallbackResolver.mergeVar(
                bucket, in.getCallbackVar(), object, in.getFileSha1(),
                in.getFileSize());
        headers.put("x-oss-callback", CallbackResolver.buildCallbackHeader(in.getCallback()));
        headers.put("x-oss-callback-var", CallbackResolver.buildCallbackVarHeader(mergedVar));
        // 注意：complete 请求不携带 x-oss-hash-sha1 —— P1 实证（E5）证实 115/OSS 在分片
        // complete 阶段拒绝该头（400 Sha1CheckNotSupport），sha1 语义仅 initiate 阶段被接受

        byte[] body = buildCompleteBody(parts);
        String url = buildUrl(in.getEndpoint(), bucket, object, "uploadId=" + uploadId);
        HResponse response = send("POST", url, resourcePath, queryParams, headers, in, body);
        if (response.isError()) {
            throw new IOException(response.getErrorMessage());
        }
        int status = response.getStatusCode();
        String responseBody = response.getBody();
        if (status >= 200 && status < 300) {
            // 与直传一致：2xx 响应体为回调响应 JSON
            ProApiResponse<UploadFileRo> res = null;
            if (responseBody != null && !responseBody.isEmpty()) {
                TypeReference<ProApiResponse<UploadFileRo>> typeReference = new TypeReference<>() {};
                res = JSONUtil.deserialize(responseBody, typeReference.getType(), JSONConfig.builder().build());
            }
            String etag = stripQuotes(response.getHeader("ETag"));
            String requestId = response.getHeader("x-oss-request-id");
            UploadLocalFileRo data = UploadLocalFileRo.from(res == null ? null : res.getData());
            data.setEtag(etag);
            data.setRequestId(requestId);
            data.setUploadWay("Multipart");
            return ProApiResponse.success(data, "OK");
        }
        logger.error("分片完成被 OSS 拒绝 status:{} body:{}", status, responseBody);
        throw buildOssError(status, responseBody);
    }

    /** 分片清单 XML（<CompleteMultipartUpload><Part><PartNumber>..<ETag>..</Part>…</CompleteMultipartUpload>） */
    private byte[] buildCompleteBody(List<PartEtag> parts) {
        StringBuilder sb = new StringBuilder();
        sb.append("<CompleteMultipartUpload>");
        for (PartEtag part : parts) {
            sb.append("<Part><PartNumber>").append(part.partNumber())
                    .append("</PartNumber><ETag>").append(part.etag())
                    .append("</ETag></Part>");
        }
        sb.append("</CompleteMultipartUpload>");
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    // ==================== 异常清理 ====================

    /**
     * 中止分片任务（DELETE ?uploadId），失败仅记日志、不掩盖原始异常。
     * uploadId 为 null（发起失败）时跳过。
     */
    private void abortQuietly(OssUploadRestIn in, String uploadId) {
        if (uploadId == null || uploadId.isEmpty()) {
            return;
        }
        try {
            String bucket = in.getBucket();
            String object = in.getObject();
            String resourcePath = "/" + bucket + "/" + object;
            Map<String, String> queryParams = Map.of("uploadId", uploadId);
            Map<String, String> headers = baseHeaders(in);
            String url = buildUrl(in.getEndpoint(), bucket, object, "uploadId=" + uploadId);
            HResponse response = send("DELETE", url, resourcePath, queryParams, headers, in, null);
            logger.info("分片任务已中止 uploadId={} status={}", uploadId, response.getStatusCode());
        } catch (Exception e) {
            logger.warn("分片任务中止失败 uploadId={}，残留任务由 OBS 侧超时/生命周期兜底", uploadId, e);
        }
    }

    // ==================== 通道与公共规则（与直传对齐） ====================

    /** 基础请求头（Content-Type / x-oss-date / x-oss-security-token / 签名头） */
    private Map<String, String> baseHeaders(OssUploadRestIn in) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", MimeConst.OCTET_STREAM);
        headers.put("x-oss-content-sha256", OssV4SignUtil.UNSIGNED_PAYLOAD);
        headers.put("x-oss-date", OssV4SignUtil.nowDateTime());
        headers.put("x-oss-security-token", in.getSecurityToken());
        headers.put("x-oss-forbid-overwrite", "false");
        return headers;
    }

    /**
     * 通道发送（BaseHTTP，java.net.http 内核），V4 签名在请求头中注入 Authorization。
     *
     * @param method      HTTP 方法（POST/PUT/DELETE）
     * @param url         完整请求 URL（含 query）
     * @param resourcePath 签名资源路径（"/" + bucket + "/" + object，未编码）
     * @param queryParams 签名查询参数（参与 CanonicalQueryString，字典序）
     * @param headers     请求头（含 x-oss-* 系列）
     * @param in         上传上下文（取签名凭证）
     * @param body        请求体（可 null）
     * @return 响应
     * @throws IOException 网络/IO 异常
     */
    private HResponse send(String method, String url, String resourcePath, Map<String, String> queryParams,
                           Map<String, String> headers, OssUploadRestIn in, byte[] body) throws IOException {
        String authorization = OssV4SignUtil.buildAuthorization(
                in.getAccessKeyId(),
                in.getAccessKeySecret(),
                in.getRegion(),
                headers.get("x-oss-date"), method, resourcePath, queryParams, headers, null);
        headers.put("Authorization", authorization);

        HRequest.Builder requestBuilder = HRequest.builder()
                .httpVersion(java.net.http.HttpClient.Version.HTTP_2)
                .method(method)
                .url(url)
                .headers(headers)
                .readTimeout(AUTIL_READ_TIMEOUT_MILLIS);
        if (body != null) {
            requestBuilder.bodyBytes(body);
        }
        return BaseHTTP.getHttpResponse(requestBuilder.build());
    }

    /** 组装对象请求 URL（虚拟主机/路径风格），末尾拼接 query */
    private static String buildUrl(String endpoint, String bucket, String object, String query) {
        String base = URLUtil.buildObjectUrl(endpoint, bucket, object);
        return query == null || query.isEmpty() ? base : base + "?" + query;
    }

    /** 进度回调解析：未注入时按文件大小创建默认 ConsoleProgressListener（与直传口径一致） */
    private ProgressCallback resolveCallback(long fileSize) {
        return progressCallback != null ? progressCallback : new ConsoleProgressListener(fileSize);
    }

    /** 从流中读满 len 字节（EOF 提前时按实际字节数返回） */
    private static byte[] readFully(InputStream in, int len) throws IOException {
        byte[] buf = new byte[len];
        int total = 0;
        while (total < len) {
            int read = in.read(buf, total, len - total);
            if (read < 0) {
                break;
            }
            total += read;
        }
        return total == len ? buf : java.util.Arrays.copyOf(buf, total);
    }

    /** 构造 OSS 拒绝异常（与直传 1201 契约一致） */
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

    /** ETag 头值去引号（与直传行为一致） */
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

    /** 分片清单项（partNumber + ETag） */
    private record PartEtag(int partNumber, String etag) {
    }


    /**
     * 文件上传
     *
     * @param session
     * @param bucket
     * @param file
     * @param callback
     * @return
     */
    @Override
    public ProApiResponse<UploadLocalFileRo> upload(UploadSessionContext session, OSSBucketContext bucket, PendingFileMeta file, CallbackMeta callback) {
        return null;
    }

    /**
     * 文件上传
     *
     * @param in
     * @return
     */
    @Override
    public ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn in) {
        File localFile = new File(in.getFilePath());
        long fileSize = in.getFileSize();
        String uploadId = null;
        long start = System.currentTimeMillis();
        try {
            // 与直传一致：文件不存在等非法参数归入 1011 兜底
            if (!localFile.exists() || !localFile.isFile()) {
                throw new IllegalArgumentException("文件不存在或不是有效文件: " + localFile.getAbsolutePath());
            }
            // ① 发起分片（POST ?uploads），带 x-oss-hash-sha1（对齐直传校验语义）
            uploadId = initiateUpload(in);
            logger.info("分片上传发起成功 uploadId={} bucket={} object={} size={}",
                    uploadId, in.getBucket(), in.getObject(), fileSize);
            // ② 逐片上传（V1 顺序分片，并发参数预留）
            List<PartEtag> parts = uploadParts(in, localFile, fileSize, uploadId);
            // ③ 完成（POST ?uploadId + 分片清单），回调随 complete 触发 115 登记
            return completeUpload(in, uploadId, parts);
        } catch (YlmfClientException e) {
            abortQuietly(in, uploadId);
            throw e;
        } catch (IOException e) {
            abortQuietly(in, uploadId);
            logger.error("分片上传网络异常: {}", e.getMessage());
            throw new YlmfClientException(YlmfErrorCode.OSS_NETWORK_ERROR,
                    e.getClass().getSimpleName() + " " + e.getMessage(), e);
        } catch (RuntimeException e) {
            abortQuietly(in, uploadId);
            logger.error("分片上传运行时异常: {}", e.getMessage());
            throw new YlmfClientException(YlmfErrorCode.SYSTEM_ERROR, e.getMessage(), e);
        } finally {
            logger.info("分片上传结束 耗时: {}ms", System.currentTimeMillis() - start);
        }
    }
}
