package io.github.acnxo.sdk.oss.ali.service.impl;

import com.acanx.annotation.Alpha;
import com.acanx.util.FileUtil;
import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import io.github.acnxo.sdk.oss.ali.service.OssUploadService;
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
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.open.upload.ConsoleProgressListener;
import io.github.acnxo.sdk.ylmf.open.upload.CountingInputStream;
import io.github.acnxo.sdk.ylmf.open.upload.ProgressCallback;
import io.github.acnxo.sdk.ylmf.open.util.OssV4SignUtil;
import io.github.acnxo.sdk.ylmf.open.util.URLUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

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
 */
@Alpha
public class OssSingleDirectUploadServiceImpl implements OssUploadService {
    private static final Logger logger = LoggerFactory.getLogger(OssSingleDirectUploadServiceImpl.class);

    /** 进度回调（null 时按文件大小创建默认 ConsoleProgressListener）  TODO 多线程环境下的线程安全问题后续需要解决 */
    private final ProgressCallback progressCallback;

    /**
     * @param progressCallback 进度回调；null 时按文件大小创建默认 ConsoleProgressListener
     */
    public OssSingleDirectUploadServiceImpl(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }


    @Deprecated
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
        String fileSha1 = ctx.getFile().getFileSha1();
        Map<String, String> headers = AliyunOssServiceImpl.getHeaders(ctx.getSession(), dateTime, cbStr, cbVarStr, bucket, object,fileSha1);

        // 3. 通道发送
        String url = URLUtil.buildObjectUrl(endpoint, bucket, object);
        long start = System.currentTimeMillis();
        try {
            // 与 SDK 一致：文件不存在等非法参数归入 1011 兜底（TC-L4-03）
            if (!localFile.exists() || !localFile.isFile()) {
                throw new IllegalArgumentException("文件不存在或不是有效文件: " + localFile.getAbsolutePath());
            }
            return executeUpload(url, headers, localFile, fileSize);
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
     * @param input 输入
     * @return   结构化的请求结果
     */
    @Override
    public ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn input) {
        // OSS对象参数
        String region = input.getRegion();
        String endpoint = input.getEndpoint();
        String bucket = input.getBucket();
        // 认证参数
        String ak = input.getAccessKeyId();
        String sk =  input.getAccessKeySecret();
        String securityToken = input.getSecurityToken();
        // 上传的对象参数
        String object = input.getObject();
        System.out.println("INPUT " + input.getFilePath());
        File localFile = new File(input.getFilePath());
        long fileSize = input.getFileSize();
        String flagOverWrite = Boolean.toString(input.getFlagOverWrite());

        // 与 SDK 一致：文件不存在等非法参数归入 1011 兜底（TC-L4-03）
        if (!localFile.exists() || !localFile.isFile()) {
            // TODO YlmfErrorCode 需要支持文件不存在的异常错误编号
            throw new IllegalArgumentException("文件不存在或不是有效文件: " + localFile.getAbsolutePath());
        }

        String fileSha1 = input.getFileSha1();
        if (StringUtil.isBlank(input.getFileSha1()) && (localFile.exists() && localFile.isFile())) {
            fileSha1 = FileUtil.getFileSHA1(localFile);
        }

        // 上传回调参数
        // 1. 组装请求头（值与 SDK 侧逐字节一致）
        String cbStr = CallbackResolver.buildCallbackHeader(input.getCallback());
        CallbackVar mergedVar = CallbackResolver.mergeVar(bucket, input.getCallbackVar(), object, fileSha1, fileSize);
        String cbVarStr = CallbackResolver.buildCallbackVarHeader(mergedVar);

        // 其他公共参数
        String dateTime = OssV4SignUtil.nowDateTime();

        Map<String, String> headers = AliyunOssServiceImpl.getUploadRequestHeaders(dateTime, securityToken, fileSha1, flagOverWrite, cbStr, cbVarStr, bucket, object, ak, sk, region);

        // 3. 通道发送
        String url = URLUtil.buildObjectUrl(endpoint, bucket, object);
        long start = System.nanoTime();
        try {

            return executeUpload(url, headers, localFile, fileSize);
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
            logger.info("HTTP 直传结束 耗时: {} ns", System.nanoTime() - start);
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
    public ProApiResponse<UploadLocalFileRo> executeUpload(
            String url, Map<String, String> headers, File localFile, long fileSize) throws IOException {
        ProgressCallback pcb = resolveCallback(fileSize);
        // 读取文件（计数 + 进度回调；读取完成触发 done=true）
        byte[] content;
        try (CountingInputStream counting = new CountingInputStream(
                new FileInputStream(localFile), fileSize, pcb)
        ) {
            content = counting.readAllBytes();
        }
        return AliyunOssServiceImpl.executeHttpPut(url, headers, content);
    }

    /** 进度回调解析：未注入时按文件大小创建默认 ConsoleProgressListener（与 SDK 侧输出口径一致） */
    private ProgressCallback resolveCallback(long fileSize) {
        return progressCallback != null ? progressCallback : new ConsoleProgressListener(fileSize);
    }

}
