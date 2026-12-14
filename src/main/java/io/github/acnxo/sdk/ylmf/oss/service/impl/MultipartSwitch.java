package io.github.acnxo.sdk.ylmf.oss.service.impl;

/**
 * MultipartSwitch
 *
 * <p>分片上传（OSS Multipart Upload）开关与参数（方案：OssMultipartUploadDesign.md）。</p>
 *
 * <p>仅在类加载时读取一次并缓存 static final；运行期热路径只做 boolean 比较与常量读，
 * 任何路径都不读取环境变量/系统属性。默认关闭——不影响现有直传行为，试验失败可关开关回退。</p>
 *
 * <p>配置（环境变量优先，其次系统属性，最后默认值）：</p>
 * <ul>
 *   <li>YLMF_OSS_MULTIPART_ENABLED：总开关，默认 false；</li>
 *   <li>YLMF_OSS_MULTIPART_MIN_SIZE：分片触发阈值（字节），默认 32MB（2026-08-29 用户确认）；</li>
 *   <li>YLMF_OSS_MULTIPART_PART_SIZE：分片大小（字节），默认 5MB，支持配置；</li>
 *   <li>YLMF_OSS_MULTIPART_CONCURRENCY：并发上传分片数，默认 1（顺序，首版预留）。</li>
 * </ul>
 *
 * @author CNXNC
 * @since 20260829
 */
public final class MultipartSwitch {
    /** 上传模式（埋点输出；SDK 分支下线后固定为 HTTP 直传） */
    public static final String MODE_HTTP_SINGLE_DIRECT = "HTTP-SINGLEDIRECT";
    /** 上传模式（分片上传路径，MultipartSwitch 开关开启且文件达阈值时进入） */
    public static final String MODE_HTTP_MULTIPART = "HTTP-MULTIPART";

    /** 分片功能总开关：默认关闭（false），显式开启才走分片路径 */
    private static final boolean ENABLED =
            boolOf("YLMF_OSS_MULTIPART_ENABLED", "ylmf.oss.multipart.enabled", false);

    /** 分片触发阈值（字节）：文件小于该值仍走现有直传 */
    private static final long MIN_SIZE_BYTES =
            longOf("YLMF_OSS_MULTIPART_MIN_SIZE", "ylmf.oss.multipart.minSize", 32L * 1024 * 1024);

    /** 分片大小（字节）：默认 5MB（100KB~5GB 合法区间） */
    private static final int PART_SIZE_BYTES =
            intOf("YLMF_OSS_MULTIPART_PART_SIZE", "ylmf.oss.multipart.partSize", 5 * 1024 * 1024);

    /** 并发上传分片数：默认 1（顺序，稳字优先）；后续按内存规格调大 */
    private static final int CONCURRENCY =
            intOf("YLMF_OSS_MULTIPART_CONCURRENCY", "ylmf.oss.multipart.concurrency", 1);

    public static boolean isEnabled() {
        return ENABLED;
    }

    public static long minSizeBytes() {
        return MIN_SIZE_BYTES;
    }

    public static int partSizeBytes() {
        return PART_SIZE_BYTES;
    }

    public static int concurrency() {
        return CONCURRENCY;
    }

    private static boolean boolOf(String envName, String propName, boolean defaultValue) {
        String env = System.getenv(envName);
        if (env != null && !env.isBlank()) {
            return Boolean.parseBoolean(env);
        }
        return Boolean.parseBoolean(System.getProperty(propName, String.valueOf(defaultValue)));
    }

    private static long longOf(String envName, String propName, long defaultValue) {
        String env = System.getenv(envName);
        if (env != null && !env.isBlank()) {
            return parseLong(env, defaultValue, envName);
        }
        return parseLong(System.getProperty(propName, String.valueOf(defaultValue)), defaultValue, propName);
    }

    private static int intOf(String envName, String propName, int defaultValue) {
        String env = System.getenv(envName);
        if (env != null && !env.isBlank()) {
            return parseInt(env, defaultValue, envName);
        }
        return parseInt(System.getProperty(propName, String.valueOf(defaultValue)), defaultValue, propName);
    }

    /** 数值解析兜底：非法值回退默认并打日志，避免配置错误导致启动失败 */
    private static long parseLong(String value, long defaultValue, String name) {
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            System.err.println("配置 " + name + " 非法，使用默认值 " + defaultValue + ": " + value);
            return defaultValue;
        }
    }

    private static int parseInt(String value, int defaultValue, String name) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            System.err.println("配置 " + name + " 非法，使用默认值 " + defaultValue + ": " + value);
            return defaultValue;
        }
    }

    private MultipartSwitch() {
    }



    public static boolean isMultipart(long fileSize) {
        return isEnabled() && fileSize >= minSizeBytes();
    }

    public static String getUploadMode(long fileSize) {
        boolean m =  isMultipart(fileSize);
        return m ? MODE_HTTP_MULTIPART : MODE_HTTP_SINGLE_DIRECT;
    }
}
