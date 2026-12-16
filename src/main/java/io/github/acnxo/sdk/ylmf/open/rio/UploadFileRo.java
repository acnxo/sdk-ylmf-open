package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * UploadFileRo
 *
 * 文件上传 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
public class UploadFileRo {

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** 文件大小（字节） */
    @JsonProperty("file_size")
    private Long fileSize;

    /** 文件ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 缩略图URL（可能为空） */
    @JsonProperty("thumb_url")
    private String thumbUrl;

    /** 文件SHA1值 */
    private String sha1;

    /** 账号ID */
    private Integer aid;

    /** 文件名 */
    @JsonProperty("file_name")
    private String fileName;

    /** 目录ID */
    private String cid;

    /** 是否视频（0：否，1：是） */
    @JsonProperty("is_video")
    private Integer isVideo;

    public UploadFileRo() {
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getThumbUrl() {
        return thumbUrl;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public String getSha1() {
        return sha1;
    }

    public void setSha1(String sha1) {
        this.sha1 = sha1;
    }

    public Integer getAid() {
        return aid;
    }

    public void setAid(Integer aid) {
        this.aid = aid;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public Integer getIsVideo() {
        return isVideo;
    }

    public void setIsVideo(Integer isVideo) {
        this.isVideo = isVideo;
    }

    @Override
    public String toString() {
        return "UploadFileRo(pickCode=" + pickCode
                + ", fileSize=" + fileSize
                + ", fileId=" + fileId
                + ", thumbUrl=" + thumbUrl
                + ", sha1=" + sha1
                + ", aid=" + aid
                + ", fileName=" + fileName
                + ", cid=" + cid
                + ", isVideo=" + isVideo
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UploadFileRo)) {
            return false;
        }
        UploadFileRo other = (UploadFileRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.pickCode, other.pickCode)
                && Objects.equals(this.fileSize, other.fileSize)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.thumbUrl, other.thumbUrl)
                && Objects.equals(this.sha1, other.sha1)
                && Objects.equals(this.aid, other.aid)
                && Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.cid, other.cid)
                && Objects.equals(this.isVideo, other.isVideo);
    }

    protected boolean canEqual(Object other) {
        return other instanceof UploadFileRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.pickCode,
                this.fileSize,
                this.fileId,
                this.thumbUrl,
                this.sha1,
                this.aid,
                this.fileName,
                this.cid,
                this.isVideo);
    }
}
