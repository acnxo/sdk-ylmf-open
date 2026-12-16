package io.github.acnxo.sdk.ylmf.open.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * FileSignChecker
 *
 * @author CNXNC
 * @since 20250904
 */
public class FileSignChecker {

    /**
     * 计算文件中指定字节范围的SHA-1哈希值（大写）
     *
     * @param filePath    文件路径
     * @param signCheckStr 格式为"start-end"的字符串，例如"2392148-2392298"
     * @return 指定字节范围的SHA-1哈希值（大写）
     * @throws IOException              文件读取异常
     * @throws NoSuchAlgorithmException SHA-1算法不可用异常
     * @throws IllegalArgumentException 参数格式错误异常
     */
    public static String calculateSignVal(String filePath, String signCheckStr)
            throws IOException, NoSuchAlgorithmException, IllegalArgumentException {
        // 解析sign_check字符串
        int[] range = parseSignCheck(signCheckStr);
        int start = range[0];
        int end = range[1];

        // 验证范围有效性
        if (start < 0 || end < start) {
            throw new IllegalArgumentException("Invalid byte range: " + signCheckStr);
        }

        // 计算需要读取的字节数
        int length = end - start + 1;

        // 创建SHA-1摘要实例
        MessageDigest digest = MessageDigest.getInstance("SHA-1");

        try (FileInputStream fis = new FileInputStream(filePath)) {
            // 跳过起始位置之前的字节
            long skipped = fis.skip(start);
            if (skipped != start) {
                throw new IOException("Failed to skip to position " + start +
                        ", only skipped " + skipped + " bytes");
            }

            // 读取指定范围的字节
            byte[] buffer = new byte[Math.min(8192, length)];
            int totalRead = 0;
            int read;

            while (totalRead < length && (read = fis.read(buffer, 0,
                    Math.min(buffer.length, length - totalRead))) != -1) {
                digest.update(buffer, 0, read);
                totalRead += read;

                if (totalRead >= length) {
                    break;
                }
            }

            // 检查是否读取了足够的字节
            if (totalRead < length) {
                throw new IOException("File is too short. Expected " + length +
                        " bytes from position " + start +
                        ", but only read " + totalRead + " bytes");
            }
        }

        // 完成哈希计算并转换为大写十六进制字符串
        byte[] hashBytes = digest.digest();
        StringBuilder hexString = new StringBuilder();

        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }

        return hexString.toString().toUpperCase();
    }

    /**
     * 解析sign_check字符串，提取起始和结束位置
     *
     * @param signCheckStr 格式为"start-end"的字符串
     * @return 包含起始和结束位置的数组
     * @throws IllegalArgumentException 如果格式无效
     */
    private static int[] parseSignCheck(String signCheckStr) throws IllegalArgumentException {
        // 使用正则表达式匹配数字-数字格式
        Pattern pattern = Pattern.compile("^(\\d+)-(\\d+)$");
        Matcher matcher = pattern.matcher(signCheckStr.trim());

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid sign_check format: " + signCheckStr +
                    ". Expected format: 'start-end'");
        }

        try {
            int start = Integer.parseInt(matcher.group(1));
            int end = Integer.parseInt(matcher.group(2));
            return new int[]{start, end};
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number in sign_check: " + signCheckStr, e);
        }
    }

    /**
     * 示例使用方法
     */
    public static void main(String[] args) {
        try {
            String filePath = "path/to/your/file.ext"; // 替换为实际文件路径
            String signCheck = "2392148-2392298"; // 替换为实际的sign_check值

            String signVal = calculateSignVal(filePath, signCheck);
            System.out.println("Sign Val (SHA-1 of bytes " + signCheck + "): " + signVal);

            // 测试示例：获取0-99字节
            String testSignVal = calculateSignVal(filePath, "0-99");
            System.out.println("Sign Val (SHA-1 of bytes 0-99): " + testSignVal);

        } catch (IOException | NoSuchAlgorithmException | IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
