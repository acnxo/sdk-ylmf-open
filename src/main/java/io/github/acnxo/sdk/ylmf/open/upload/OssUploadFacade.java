package io.github.acnxo.sdk.ylmf.open.upload;

import io.github.acnxo.sdk.ylmf.open.context.OssStsTokenApplier;
import io.github.acnxo.sdk.ylmf.open.context.OssUploadContext;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.open.service.impl.MultipartSwitch;
import io.github.acnxo.sdk.ylmf.open.service.impl.OssHttpUploadServiceImpl;
import io.github.acnxo.sdk.ylmf.open.service.impl.OssMultipartUploadService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.atomic.AtomicLong;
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
 * @deprecated 上传门面已由 {@link io.github.acnxo.sdk.oss.ali.OssUploadFacadeV2} 取代，
 *             仅保留用于平滑过渡，后续版本删除。
 */
@Deprecated(since = "0.0.6", forRemoval = true)
public class OssUploadFacade {

    private static final Logger logger = LoggerFactory.getLogger(OssUploadFacade.class);

    /** STS 凭证提前刷新阈值（R10：剩余有效期低于该值触发刷新） */
    static final long STS_REFRESH_LEAD_MINUTES = 5L;

    /** 上传模式（埋点输出；SDK 分支下线后固定为 HTTP 直传） */
    private static final String MODE_HTTP = "HTTP";

    /** 上传模式（分片上传路径，MultipartSwitch 开关开启且文件达阈值时进入） */
    private static final String MODE_HTTP_MULTIPART = "HTTP-MULTIPART";

    /** 对比埋点总开关（运行中可改）：false 时不输出耗时/ETag/requestId 埋点日志 */
    public static volatile boolean METRICS_ENABLED = true;

    /** HTTP 实现（V4 签名直传） */
    private final OssHttpUploadServiceImpl httpService;

    /** 分片上传实现（独立类，开关控制；默认关闭时不参与，试验失败可关开关回退直传） */
    private final OssMultipartUploadService multipartService;

    /** 115 STS 凭证获取器（R10 刷新入口；null 表示不启用自动刷新） */
    private volatile Supplier<OssUploadSTSTokenRo> stsRefresher;

    /** 凭证刷新累计计数（AC-10 埋点） */
    private final AtomicLong refreshCount = new AtomicLong();

    public OssUploadFacade(OssHttpUploadServiceImpl httpService) {
        this(httpService, new OssMultipartUploadService());
    }

    /**
     * 双实现注入构造器（可测性）：测试可注入 fake 分片服务验证分发逻辑；
     * 生产路径走 {@link #OssUploadFacade(OssHttpUploadServiceImpl)} 使用默认分片实现。
     *
     * @param httpService      HTTP 直传实现
     * @param multipartService 分片上传实现
     */
    OssUploadFacade(OssHttpUploadServiceImpl httpService, OssMultipartUploadService multipartService) {
        this.httpService = httpService;
        this.multipartService = multipartService;
    }

    /**
     * 注入 STS 凭证获取器（R10；由持有 115 accessToken 的上层注入）。
     *
     * @param stsRefresher 返回 115 {@code /open/upload/get_token} 的 Data（不得为 null）
     */
    public void setStsRefresher(Supplier<OssUploadSTSTokenRo> stsRefresher) {
        this.stsRefresher = stsRefresher;
    }

    /**
     * 执行上传（SDK 分支已下线，固定走 HTTP 直传；分片开关开启且文件达阈值时走分片路径）。
     *
     * @param ctx 统一上传上下文
     * @return 上传结果
     */
    public ProApiResponse<UploadLocalFileRo> upload(OssUploadContext ctx) {
        ensureFreshCredential(ctx);
        long start = System.currentTimeMillis();
        long fileSize = ctx.getFile().getFileSize();
        // 分片路径：开关开启 且 文件大小达阈值 才进入；否则走现有直传（行为完全不变，可回退）
        boolean multipart = MultipartSwitch.isEnabled() && fileSize >= MultipartSwitch.minSizeBytes();
        ProApiResponse<UploadLocalFileRo> result =
                multipart ? multipartService.upload(ctx) : httpService.upload(ctx);
        metrics(start, result, null, multipart ? MODE_HTTP_MULTIPART : MODE_HTTP);
        return result;
    }

    /**
     * R10：上传前检查 STS 凭证剩余有效期，临近过期（&lt;5 分钟）时经
     * {@code getOSSUploadSTSToken} 刷新会话上下文（HTTP 实现每次从上下文读取，立即生效，
     * TC-R10-01/02）。
     */
    private void ensureFreshCredential(OssUploadContext ctx) {
        Supplier<OssUploadSTSTokenRo> refresher = this.stsRefresher;
        if (refresher == null || ctx.getSession() == null || !isExpiringSoon(ctx.getSession().getExpiration())) {
            return;
        }
        synchronized (this) {
            if (!isExpiringSoon(ctx.getSession().getExpiration())) {
                return;
            }
            try {
                OssUploadSTSTokenRo dto = refresher.get();
                if (dto == null) {
                    logger.warn("STS 凭证刷新返回空，本次跳过刷新");
                    return;
                }
                // 更新会话上下文（HTTP 实现每次从上下文读取，立即生效）
                OssStsTokenApplier.applyTo(ctx.getSession(), dto);
                refreshCount.incrementAndGet();
                logger.info("STS 凭证已刷新，新过期时间: {}", ctx.getSession().getExpiration());
            } catch (RuntimeException e) {
                logger.error("STS 凭证刷新失败，继续使用旧凭证上传: {}", e.getMessage());
            }
        }
    }

    private static boolean isExpiringSoon(String expiration) {
        if (expiration == null || expiration.isEmpty()) {
            return false;
        }
        try {
            Instant exp = Instant.parse(expiration);
            return exp.isBefore(Instant.now().plus(STS_REFRESH_LEAD_MINUTES, ChronoUnit.MINUTES));
        } catch (Exception e) {
            // 过期时间格式异常：不刷新，交由 OSS 侧错误处理
            return false;
        }
    }

    /** 对比埋点（AC-11：模式/耗时/ETag/requestId/刷新次数） */
    private void metrics(long start, ProApiResponse<UploadLocalFileRo> result, Throwable error, String mode) {
        if (!METRICS_ENABLED) {
            return;
        }
        UploadLocalFileRo data = result == null ? null : result.getData();
        logger.info("[OSS-UPLOAD-METRICS] mode={} costMs={} etag={} requestId={} refreshCount={} error={}",
                mode,
                System.currentTimeMillis() - start,
                data == null ? null : data.getEtag(),
                data == null ? null : data.getRequestId(),
                refreshCount.get(),
                error == null ? null : error.getMessage());
    }

    /** 凭证刷新累计次数（AC-10 埋点） */
    public long getRefreshCount() {
        return refreshCount.get();
    }
}
