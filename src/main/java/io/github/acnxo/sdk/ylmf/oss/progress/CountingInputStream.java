package io.github.acnxo.sdk.ylmf.oss.progress;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * CountingInputStream
 *
 * <p>字节计数流（TECH-PLAN-001 P1-T06）：包装上传请求体输入流，逐字节累计传输量，
 * 以 1s 节流触发 {@link ProgressCallback}（与 {@code ConsoleProgressListener} 节流口径一致），
 * 流结束（正常/异常）时回调 done=true。</p>
 *
 * @author CNXNC
 * @since 20260823
 */
public class CountingInputStream extends FilterInputStream {

    /** 进度回调节流间隔（毫秒），与 ConsoleProgressListener.UPDATE_INTERVAL 一致 */
    public static final long CALLBACK_INTERVAL_MILLIS = 1000L;

    /** 期望传输的总字节数（用于进度百分比计算） */
    private final long total;

    /** 进度回调（1s 节流触发；null 时静默不回调） */
    private final ProgressCallback callback;

    /** 累计已传输字节数（每次 read 累加） */
    private long transferred;

    /** 上次回调时间戳（毫秒，用于 1s 节流判断） */
    private long lastCallbackTime;

    /** 流结束标记（防止 close/abort 重复触发完成回调） */
    private boolean finished;

    public CountingInputStream(InputStream in, long total, ProgressCallback callback) {
        super(in);
        this.total = total;
        this.callback = callback;
    }

    @Override
    public int read() throws IOException {
        int b = super.read();
        if (b != -1) {
            transferred++;
            maybeNotify(false, null);
        }
        return b;
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        int n = super.read(b, off, len);
        if (n > 0) {
            transferred += n;
            maybeNotify(false, null);
        }
        return n;
    }

    @Override
    public int read(byte[] b) throws IOException {
        return read(b, 0, b.length);
    }

    @Override
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            finish(null);
        }
    }

    /**
     * 标记流异常结束（由调用方在传输失败时调用，保证 done=true + error 回调）。
     *
     * <p>注意：底层 HTTP 实体可能在传输完成后自动关闭本流并触发 {@code finish(null)}
     * （done=true + error=null），此时本方法仍会以错误<b>升级</b>完成事件，
     * 保证失败场景 error 非空（TC-L5-04）。</p>
     */
    public void abort(Throwable error) {
        finished = true;
        maybeNotify(true, error);
    }

    /** 累计已传输字节数 */
    public long getTransferred() {
        return transferred;
    }

    private void maybeNotify(boolean done, Throwable error) {
        long now = System.currentTimeMillis();
        if (done || now - lastCallbackTime >= CALLBACK_INTERVAL_MILLIS) {
            lastCallbackTime = now;
            if (callback != null) {
                callback.onProgress(transferred, total, done, error);
            }
        }
    }

    private void finish(Throwable error) {
        if (!finished) {
            finished = true;
            maybeNotify(true, error);
        }
    }
}
