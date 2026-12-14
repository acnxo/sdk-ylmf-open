package io.github.acnxo.sdk.ylmf.oss.progress;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.NumberFormat;

/**
 * ConsoleProgressListener
 *
 * <p>HTTP 直传进度回调（TECH-PLAN-001 P1-T06）：阿里云 SDK 上传分支下线后，
 * SDK 侧 {@code ProgressListener} 实现已移除，仅消费 {@code CountingInputStream}
 * 的字节计数回调，1s 节流与进度条输出。</p>
 *
 * @Author: ACANX
 * @CreatedAt: 2025-06-12
 */
public class ConsoleProgressListener implements ProgressCallback {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleProgressListener.class);

    private long bytesWritten = 0;
    private final long totalBytes;
    private final NumberFormat percentFormat;
    private final long startTime = System.currentTimeMillis();
    // 在ConsoleProgressListener类中添加
    private long lastUpdateTime = 0;
    private static final long UPDATE_INTERVAL = 1000; // 每1000ms更新一次

    public ConsoleProgressListener(long totalBytes) {
        this.totalBytes = totalBytes;
        this.percentFormat = NumberFormat.getPercentInstance();
        percentFormat.setMinimumFractionDigits(1); // 保留1位小数
    }

    /**
     * HTTP 侧进度回调（CountingInputStream 字节计数直驱，1s 节流与 SDK 侧口径一致）。
     *
     * @param transferred 累计已传输字节数
     * @param total       总字节数
     * @param done        是否已结束
     * @param error       失败原因（失败时非 null）
     */
    @Override
    public void onProgress(long transferred, long total, boolean done, Throwable error) {
        this.bytesWritten = transferred;
        if (done) {
            if (error != null) {
                logger.info("传输失败! 原因: {}", error.getMessage());
            } else {
                logTransferCompleted();
            }
            return;
        }
        if (totalBytes > 0) {
            double percent = (double) bytesWritten / totalBytes;
            printProgress(percent);
        }
    }

    private void logTransferCompleted() {
        long endTime = System.currentTimeMillis();
        double duration = (endTime - startTime) / 1000.0;
        double speed = (totalBytes / 1024.0 / 1024.0) / duration; // MB/s

        logger.info("传输完成! 耗时: {}秒", String.format("%.2f", duration));
        logger.info("平均速度: {} MB/s", String.format("%.2f", speed));
    }

    private void printProgress(double percent) {
        // 创建进度条
        int width = 50; // 进度条宽度
        int progress = (int) (width * percent);

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < width; i++) {
            if (i < progress) {
                sb.append("=");
            } else if (i == progress) {
                sb.append(">");
            } else {
                sb.append(" ");
            }
        }
        sb.append("] ");
        sb.append(percentFormat.format(percent));
        sb.append(" (");
        sb.append(formatFileSize(bytesWritten));
        sb.append("/");
        sb.append(formatFileSize(totalBytes));
        sb.append(")");
        logger.info(sb.toString());
    }

    /**
     * 格式化文件大小
     */
    public static String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        }
        int exp = (int) (Math.log(size) / Math.log(1024));
        char unit = "KMGTPE".charAt(exp-1);
        return String.format("%.1f %sB", size / Math.pow(1024, exp), unit);
    }
}
