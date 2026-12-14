package io.github.acnxo.sdk.ylmf.oss.service;

import com.acanx.annotation.Alpha;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;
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
     * 文件上传
     * @param input
     * @return
     */
    ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn input);


}
