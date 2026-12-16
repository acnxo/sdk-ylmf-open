package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UploadLocalFileRo
 *
 * @author CNXNC
 * @since 20260822
 */
public class UploadLocalFileRo {

    /**
     * 由 115 侧文件信息构造（字段同构复制；{@code src} 为 null 时返回空对象）。
     *
     * @param src 115 侧文件信息（如回调响应 Data）
     * @return 本地文件上传结果（etag/requestId/uploadWay 需调用方另行填充）
     */
    public static UploadLocalFileRo from(UploadFileRo src) {
        UploadLocalFileRo ro = new UploadLocalFileRo();
        if (null == src) {
            return ro;
        }
        ro.setPickCode(src.getPickCode());
        ro.setFileSize(src.getFileSize());
        ro.setFileId(src.getFileId());
        ro.setThumbUrl(src.getThumbUrl());
        ro.setSha1(src.getSha1());
        ro.setAid(src.getAid());
        ro.setFileName(src.getFileName());
        ro.setCid(src.getCid());
        ro.setIsVideo(src.getIsVideo());
        return ro;
    }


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


    /***  以下是官方接口未直接返回的字段   ***/

    @JsonProperty("request_id")
    private String requestId;

    /**
     *  文件的MD5特征值
     */
    private String etag;

    /** 文件名 */
    @JsonProperty("upload_way")
    private String uploadWay;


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

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getEtag() {
        return etag;
    }

    public void setEtag(String etag) {
        this.etag = etag;
    }

    public String getUploadWay() {
        return uploadWay;
    }

    public void setUploadWay(String uploadWay) {
        this.uploadWay = uploadWay;
    }
}
