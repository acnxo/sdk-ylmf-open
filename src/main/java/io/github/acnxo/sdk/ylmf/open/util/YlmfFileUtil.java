package io.github.acnxo.sdk.ylmf.open.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * YlmfFileUtil
 *
 * @author CNXNC
 * @since 20251025
 */
public class YlmfFileUtil {


    /**
     *  计算文件的前128KB的sha1值
     *
     *
     * @param filePath
     * @return
     */
    public static String calculateSHA1First128KB(String filePath){
        StringBuilder hexString = null;
        try {
            // 创建SHA-1摘要实例
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            try (FileInputStream fis = new FileInputStream(filePath)) {
                byte[] buffer = new byte[8192]; // 8KB缓冲区
                int totalRead = 0;
                int read;
                // 读取文件直到达到128KB或文件结束
                while (totalRead < 131072 && (read = fis.read(buffer)) != -1) {
                    // 计算本次需要处理的数据量（不超过128KB限制）
                    int toProcess = Math.min(read, 131072 - totalRead);
                    // 更新摘要
                    digest.update(buffer, 0, toProcess);
                    totalRead += toProcess;
                    // 如果已达到128KB，则停止读取
                    if (totalRead >= 131072) {
                        break;
                    }
                }
            }
            // 完成哈希计算并转换为十六进制字符串
            byte[] hashBytes = digest.digest();
            hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return hexString.toString();
    }


    /**
     *   创建文件夹
     *
     * @param filePath
     */
    public static void createDirIfNotExists(String filePath){
        File file = new File(filePath);
        if (!file.exists() && (filePath.endsWith(File.separator) || filePath.endsWith("/"))) {
            mkdirs(file);
        } else if(!file.exists() && file.isFile()) {
            mkdirs(file.getParentFile());
        }
    }

    /**
     *   创建目录，忽略并发下已存在的目录
     *
     * @param dir 目标目录
     */
    private static void mkdirs(File dir) {
        if (null != dir && !dir.mkdirs() && !dir.exists()) {
            throw new IllegalStateException("创建目录失败: " + dir.getAbsolutePath());
        }
    }
}
