package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

/**
 * GetFileDownloadUrlRo
 *
 * 获取文件下载地址 响应数据；data 以文件ID为key
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class GetFileDownloadUrlRo {

    /** 文件ID对应的下载信息 */
    private Map<String, DownUrlItem> data;

    @Data
    public static class DownUrlItem {

        /** 文件名 */
        @JsonProperty("file_name")
        private String fileName;

        /** 文件大小 */
        @JsonProperty("file_size")
        private Long fileSize;

        /** 文件提取码 */
        @JsonProperty("pick_code")
        private String pickCode;

        /** 文件sha1值 */
        private String sha1;

        /** 下载地址信息 */
        private UrlItem url;
    }

    @Data
    public static class UrlItem {

        /** 文件下载地址 */
        private String url;
    }
}
