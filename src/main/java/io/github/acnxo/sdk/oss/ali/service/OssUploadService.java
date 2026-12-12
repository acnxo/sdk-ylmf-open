package io.github.acnxo.sdk.oss.ali.service;

import com.acanx.annotation.Alpha;
import io.github.acnxo.sdk.ylmf.open.context.OSSBucketContext;
import io.github.acnxo.sdk.ylmf.open.context.OssUploadContext;
import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;
import io.github.acnxo.sdk.ylmf.open.dto.CallbackMeta;
import io.github.acnxo.sdk.ylmf.open.dto.PendingFileMeta;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.oss.ali.model.OssUploadRestIn;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;


/**
 * OssUploadService
 *
 * <p>阿里云 OSS 上传服务契约：单文件直传与分片上传两种通道的统一抽象。</p>
 *
 * @author CNXNC
 * @since 20261213
 */
@Alpha
public interface OssUploadService {


    /**
     *  文件上传
     *
     * @param ctx
     * @return
     * @deprecated 入参 {@link OssUploadContext} 已标记为过时，本重载随之废弃；
     *             请改用 {@link #upload(OssUploadRestIn)}，后续版本删除。
     */
    @Deprecated(since = "0.0.6", forRemoval = true)
    ProApiResponse<UploadLocalFileRo> upload(OssUploadContext ctx);


    /**
     * 文件上传
     * @param session
     * @param bucket
     * @param file
     * @param callback
     * @return
     */
    @Deprecated
    ProApiResponse<UploadLocalFileRo> upload(UploadSessionContext  session, OSSBucketContext bucket, PendingFileMeta file, CallbackMeta callback);


    /**
     * 文件上传
     * @param input
     * @return
     */
    ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn input);


}
