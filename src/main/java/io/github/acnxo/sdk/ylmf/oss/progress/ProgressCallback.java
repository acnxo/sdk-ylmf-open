package io.github.acnxo.sdk.ylmf.oss.progress;

/**
 * ProgressCallback
 *
 * <p>上传进度回调（TECH-PLAN-001 P1-T06）：HTTP 直传实现（{@link CountingInputStream}）
 * 的字节级进度通知接口，与 SDK 侧 {@code ProgressListener} 语义对齐
 * （累计字节 / 总字节 / 完成态 / 失败原因）。</p>
 *
 * @author CNXNC
 * @since 20260823
 */
@FunctionalInterface
public interface ProgressCallback {

    /**
     * 进度事件回调。
     *
     * @param transferred 累计已传输字节数（单调递增，≥0）
     * @param total       总字节数（>0）
     * @param done        是否已结束（正常完成或失败）
     * @param error       失败原因（done 且失败时非 null；正常完成时为 null）
     */
    void onProgress(long transferred, long total, boolean done, Throwable error);

}
