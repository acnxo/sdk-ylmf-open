package io.github.acnxo.sdk.ylmf.open.context;

import io.github.acnxo.sdk.ylmf.open.common.OssStsTokenApplier;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

/**
 * UploadProxy
 *
 * @author CNXNC
 * @since 20261213
 */
public class FileUploadProxy {
    private static final Logger logger = LoggerFactory.getLogger(FileUploadProxy.class);

    /** STS 凭证提前刷新阈值（R10：剩余有效期低于该值触发刷新） */
    static final long STS_REFRESH_LEAD_MINUTES = 5L;
    /** 对比埋点总开关（运行中可改）：false 时不输出耗时/ETag/requestId 埋点日志 */
    public static volatile boolean METRICS_ENABLED = true;

    /**
     * R10：上传前检查 STS 凭证剩余有效期，临近过期（&lt;5 分钟）时经
     * {@code getOSSUploadSTSToken} 刷新会话上下文（HTTP 实现每次从上下文读取，立即生效，
     * TC-R10-01/02）。
     */
    // TODO
    public  void ensureFreshCredential(Supplier<OssUploadSTSTokenRo> stsRefresher, AtomicLong refreshCount, OssUploadRestIn restIn) {
//        Supplier<OssUploadSTSTokenRo> refresher = this.stsRefresher;

        Supplier<OssUploadSTSTokenRo> refresher = null;
        if (refresher == null || restIn == null || !isExpiringSoon(restIn.getExpiration())) {
            return;
        }
        synchronized (this) {
            if (!isExpiringSoon(restIn.getExpiration())) {
                return;
            }
            try {
                OssUploadSTSTokenRo dto = refresher.get();
                if (dto == null) {
                    logger.warn("STS 凭证刷新返回空，本次跳过刷新");
                    return;
                }
                // 更新会话上下文（HTTP 实现每次从上下文读取，立即生效）
                OssStsTokenApplier.applyTo(dto, restIn);
                refreshCount.incrementAndGet();
                logger.info("STS 凭证已刷新，新过期时间: {}", restIn.getExpiration());
            } catch (RuntimeException e) {
                logger.error("STS 凭证刷新失败，继续使用旧凭证上传: {}", e.getMessage());
            }
        }
    }

    public static boolean isExpiringSoon(String expiration) {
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
    public void metrics(AtomicLong refreshCount, long start, ProApiResponse<UploadLocalFileRo> result, Throwable error, String mode) {
        if (!METRICS_ENABLED) {
            return;
        }
        UploadLocalFileRo data = result == null ? null : result.getData();
        logger.info("[OSS-UPLOAD-METRICS][Mode:{}|CostUs:{}|ETAG:{}|RequestId:{}|RefreshCount:{}|Error:{}]",
                mode,
                System.nanoTime() - start,
                data == null ? null : data.getEtag(),
                data == null ? null : data.getRequestId(),
                refreshCount.get(),
                error == null ? null : error.getMessage());
    }

}
