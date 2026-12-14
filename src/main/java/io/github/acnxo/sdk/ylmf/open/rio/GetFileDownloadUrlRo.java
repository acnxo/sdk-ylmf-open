package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;
import java.util.Objects;

/**
 * GetFileDownloadUrlRo
 *
 * 获取文件下载地址 响应数据；data 以文件ID为key
 *
 * @author CNXNC
 * @since 20260822
 */
public class GetFileDownloadUrlRo {

    /** 文件ID对应的下载信息 */
    private Map<String, DownUrlItem> data;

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

        public DownUrlItem() {
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public Long getFileSize() {
            return fileSize;
        }

        public void setFileSize(Long fileSize) {
            this.fileSize = fileSize;
        }

        public String getPickCode() {
            return pickCode;
        }

        public void setPickCode(String pickCode) {
            this.pickCode = pickCode;
        }

        public String getSha1() {
            return sha1;
        }

        public void setSha1(String sha1) {
            this.sha1 = sha1;
        }

        public UrlItem getUrl() {
            return url;
        }

        public void setUrl(UrlItem url) {
            this.url = url;
        }

        @Override
        public String toString() {
            return "GetFileDownloadUrlRo.DownUrlItem(fileName=" + fileName
                    + ", fileSize=" + fileSize
                    + ", pickCode=" + pickCode
                    + ", sha1=" + sha1
                    + ", url=" + url
                    + ")";
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof DownUrlItem)) {
                return false;
            }
            DownUrlItem other = (DownUrlItem) o;
            if (!other.canEqual(this)) {
                return false;
            }
            return Objects.equals(this.fileName, other.fileName)
                    && Objects.equals(this.fileSize, other.fileSize)
                    && Objects.equals(this.pickCode, other.pickCode)
                    && Objects.equals(this.sha1, other.sha1)
                    && Objects.equals(this.url, other.url);
        }

        protected boolean canEqual(Object other) {
            return other instanceof DownUrlItem;
        }

        @Override
        public int hashCode() {
            return Objects.hash(
                    this.fileName,
                    this.fileSize,
                    this.pickCode,
                    this.sha1,
                    this.url);
        }
    }

    public static class UrlItem {

        /** 文件下载地址 */
        private String url;

        public UrlItem() {
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override
        public String toString() {
            return "GetFileDownloadUrlRo.UrlItem(url=" + url + ")";
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof UrlItem)) {
                return false;
            }
            UrlItem other = (UrlItem) o;
            if (!other.canEqual(this)) {
                return false;
            }
            return Objects.equals(this.url, other.url);
        }

        protected boolean canEqual(Object other) {
            return other instanceof UrlItem;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.url);
        }
    }

    public GetFileDownloadUrlRo() {
    }

    public Map<String, DownUrlItem> getData() {
        return data;
    }

    public void setData(Map<String, DownUrlItem> data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "GetFileDownloadUrlRo(data=" + data + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetFileDownloadUrlRo)) {
            return false;
        }
        GetFileDownloadUrlRo other = (GetFileDownloadUrlRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.data, other.data);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetFileDownloadUrlRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.data);
    }
}
