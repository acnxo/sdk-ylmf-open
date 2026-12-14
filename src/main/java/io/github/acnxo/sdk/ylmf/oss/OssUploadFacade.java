package io.github.acnxo.sdk.ylmf.oss;

import com.acanx.annotation.Alpha;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;
import io.github.acnxo.sdk.ylmf.oss.service.OssUploadService;
import io.github.acnxo.sdk.ylmf.oss.service.impl.MultipartSwitch;
import io.github.acnxo.sdk.ylmf.oss.service.impl.OssMultipartUploadServiceImpl;
import io.github.acnxo.sdk.ylmf.oss.service.impl.OssSingleDirectUploadServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

/**
 * OssUploadFacade
 *
 * <p>上传门面（TECH-PLAN-001 §1.2）：阿里云 SDK 上传实现（oss.impl.sdk 包）已下线，
 * 现仅走 HTTP 直传（V4 签名，{@code OssHttpUploadServiceImpl} 单一实现），保留对比埋点
 * （AC-11，受 {@link #METRICS_ENABLED} 控制）与 STS 凭证临近过期的自动刷新（R10，P1-T08）。</p>
 *
 * <p>对外 API 零变化：{@code NetDiskClient}/{@code YlmfClient} 的上传调用继续委托本门面。</p>
 *
 * @author CNXNC
 * @since 20260823
 */
@Alpha
public class OssUploadFacade {
    private static final Logger logger = LoggerFactory.getLogger(OssUploadFacade.class);


    /** HTTP 实现（V4 签名直传） */
    private final OssUploadService httpService;

    /** 分片上传实现（独立类，开关控制；默认关闭时不参与，试验失败可关开关回退直传） */
    private final OssUploadService multipartService;

    private  OssUploadService uploadService;

    /** 115 STS 凭证获取器（R10 刷新入口；null 表示不启用自动刷新） */
    private volatile Supplier<OssUploadSTSTokenRo> stsRefresher;



    public OssUploadFacade(OssSingleDirectUploadServiceImpl httpService) {
        this(httpService, new OssMultipartUploadServiceImpl());
    }

    /**
     * 双实现注入构造器（可测性）：测试可注入 fake 分片服务验证分发逻辑；
     * 生产路径走 {@link #OssUploadFacade(OssSingleDirectUploadServiceImpl)} 使用默认分片实现。
     *
     * @param httpService      HTTP 直传实现
     * @param multipartService 分片上传实现
     */
    public OssUploadFacade(OssUploadService httpService, OssUploadService multipartService) {
        this.httpService = httpService;
        this.multipartService = multipartService;
    }

    /**
     * 执行上传（SDK 分支已下线，固定走 HTTP 直传；分片开关开启且文件达阈值时走分片路径）。
     *
     * @param restIn 统一上传上下文
     * @return 上传结果
     */
    public ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn restIn) {
        long fileSize = restIn.getFileSize();
        // 分片路径：开关开启 且 文件大小达阈值 才进入；否则走现有直传（行为完全不变，可回退）
        boolean multipart = MultipartSwitch.isMultipart(fileSize);
        if (multipart) {
            logger.info("采用分片上传");
            uploadService = multipartService;
        } else {
            logger.info("采用HTTP直传");
            uploadService = httpService;
        }
        return uploadService.upload(restIn);
    }















}
