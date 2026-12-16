package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/**
 * GetFileInfoRo
 *
 * 获取文件(夹)详情 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
public class GetFileInfoRo {

    /** 包含文件总数量 */
    private String count;

    /** 文件(夹)总大小 */
    private String size;

    /** 文件(夹)总大小(字节单位) */
    @JsonProperty("size_byte")
    private Integer sizeByte;

    /** 包含文件夹总数量 */
    @JsonProperty("folder_count")
    private String folderCount;

    /** 视频时长；-1：正在统计，其他数值为视频时长的数值(单位秒) */
    @JsonProperty("play_long")
    private Long playLong;

    /** 是否开启展示视频时长 */
    @JsonProperty("show_play_long")
    private Long showPlayLong;

    /** 上传时间 */
    private String ptime;

    /** 修改时间 */
    private String utime;

    /** 文件名 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** sha1值 */
    private String sha1;

    /** 文件(夹)ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 是否星标 */
    @JsonProperty("is_mark")
    private String isMark;

    /** 文件(夹)最近打开时间 */
    @JsonProperty("open_time")
    private Long openTime;

    /** 文件属性；1：文件；0：文件夹 */
    @JsonProperty("file_category")
    private String fileCategory;

    /** 文件(夹)所在的路径 */
    private List<PathItem> paths;

    public static class PathItem {

        /** 父目录ID */
        @JsonProperty("file_id")
        private String fileId;

        /** 父目录名称 */
        @JsonProperty("file_name")
        private String fileName;

        public PathItem() {
        }

        public String getFileId() {
            return fileId;
        }

        public void setFileId(String fileId) {
            this.fileId = fileId;
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public String toString() {
            return "GetFileInfoRo.PathItem(fileId=" + fileId
                    + ", fileName=" + fileName
                    + ")";
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof PathItem)) {
                return false;
            }
            PathItem other = (PathItem) o;
            if (!other.canEqual(this)) {
                return false;
            }
            return Objects.equals(this.fileId, other.fileId)
                    && Objects.equals(this.fileName, other.fileName);
        }

        protected boolean canEqual(Object other) {
            return other instanceof PathItem;
        }

        @Override
        public int hashCode() {
            return Objects.hash(
                    this.fileId,
                    this.fileName);
        }
    }

    public GetFileInfoRo() {
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Integer getSizeByte() {
        return sizeByte;
    }

    public void setSizeByte(Integer sizeByte) {
        this.sizeByte = sizeByte;
    }

    public String getFolderCount() {
        return folderCount;
    }

    public void setFolderCount(String folderCount) {
        this.folderCount = folderCount;
    }

    public Long getPlayLong() {
        return playLong;
    }

    public void setPlayLong(Long playLong) {
        this.playLong = playLong;
    }

    public Long getShowPlayLong() {
        return showPlayLong;
    }

    public void setShowPlayLong(Long showPlayLong) {
        this.showPlayLong = showPlayLong;
    }

    public String getPtime() {
        return ptime;
    }

    public void setPtime(String ptime) {
        this.ptime = ptime;
    }

    public String getUtime() {
        return utime;
    }

    public void setUtime(String utime) {
        this.utime = utime;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getIsMark() {
        return isMark;
    }

    public void setIsMark(String isMark) {
        this.isMark = isMark;
    }

    public Long getOpenTime() {
        return openTime;
    }

    public void setOpenTime(Long openTime) {
        this.openTime = openTime;
    }

    public String getFileCategory() {
        return fileCategory;
    }

    public void setFileCategory(String fileCategory) {
        this.fileCategory = fileCategory;
    }

    public List<PathItem> getPaths() {
        return paths;
    }

    public void setPaths(List<PathItem> paths) {
        this.paths = paths;
    }

    @Override
    public String toString() {
        return "GetFileInfoRo(count=" + count
                + ", size=" + size
                + ", sizeByte=" + sizeByte
                + ", folderCount=" + folderCount
                + ", playLong=" + playLong
                + ", showPlayLong=" + showPlayLong
                + ", ptime=" + ptime
                + ", utime=" + utime
                + ", fileName=" + fileName
                + ", pickCode=" + pickCode
                + ", sha1=" + sha1
                + ", fileId=" + fileId
                + ", isMark=" + isMark
                + ", openTime=" + openTime
                + ", fileCategory=" + fileCategory
                + ", paths=" + paths
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetFileInfoRo)) {
            return false;
        }
        GetFileInfoRo other = (GetFileInfoRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.count, other.count)
                && Objects.equals(this.size, other.size)
                && Objects.equals(this.sizeByte, other.sizeByte)
                && Objects.equals(this.folderCount, other.folderCount)
                && Objects.equals(this.playLong, other.playLong)
                && Objects.equals(this.showPlayLong, other.showPlayLong)
                && Objects.equals(this.ptime, other.ptime)
                && Objects.equals(this.utime, other.utime)
                && Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.pickCode, other.pickCode)
                && Objects.equals(this.sha1, other.sha1)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.isMark, other.isMark)
                && Objects.equals(this.openTime, other.openTime)
                && Objects.equals(this.fileCategory, other.fileCategory)
                && Objects.equals(this.paths, other.paths);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetFileInfoRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.count,
                this.size,
                this.sizeByte,
                this.folderCount,
                this.playLong,
                this.showPlayLong,
                this.ptime,
                this.utime,
                this.fileName,
                this.pickCode,
                this.sha1,
                this.fileId,
                this.isMark,
                this.openTime,
                this.fileCategory,
                this.paths);
    }
}
