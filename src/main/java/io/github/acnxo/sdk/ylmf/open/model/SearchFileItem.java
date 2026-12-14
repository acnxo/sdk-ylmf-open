package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * SearchFileItem
 *
 * @author CNXNC
 * @since 20261207
 */
public class SearchFileItem {

    /** 文件ID */
    @JsonProperty("file_id")
    private String fileId;

    /** 用户ID */
    @JsonProperty("user_id")
    private String userId;

    /** 文件sha1值 */
    private String sha1;

    /** 文件名称 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件大小 */
    @JsonProperty("file_size")
    private String fileSize;

    /** 上传时间 */
    @JsonProperty("user_ptime")
    private String userPtime;

    /** 更新时间 */
    @JsonProperty("user_utime")
    private String userUtime;

    /** 文件提取码 */
    @JsonProperty("pick_code")
    private String pickCode;

    /** 父目录ID */
    @JsonProperty("parent_id")
    private String parentId;

    /** 文件的状态，aid 的别名。1 正常，7 删除(回收站)，120 彻底删除 */
    @JsonProperty("area_id")
    private String areaId;

    /** 文件是否隐藏。0 未隐藏，1 已隐藏 */
    @JsonProperty("is_private")
    private Integer isPrivate;

    /** 1：文件；0：文件夹 */
    @JsonProperty("file_category")
    private String fileCategory;

    /** 文件后缀 */
    private String ico;

    public SearchFileItem() {
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSha1() {
        return sha1;
    }

    public void setSha1(String sha1) {
        this.sha1 = sha1;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileSize() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize;
    }

    public String getUserPtime() {
        return userPtime;
    }

    public void setUserPtime(String userPtime) {
        this.userPtime = userPtime;
    }

    public String getUserUtime() {
        return userUtime;
    }

    public void setUserUtime(String userUtime) {
        this.userUtime = userUtime;
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public Integer getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(Integer isPrivate) {
        this.isPrivate = isPrivate;
    }

    public String getFileCategory() {
        return fileCategory;
    }

    public void setFileCategory(String fileCategory) {
        this.fileCategory = fileCategory;
    }

    public String getIco() {
        return ico;
    }

    public void setIco(String ico) {
        this.ico = ico;
    }

    @Override
    public String toString() {
        return "SearchFileItem(fileId=" + fileId
                + ", userId=" + userId
                + ", sha1=" + sha1
                + ", fileName=" + fileName
                + ", fileSize=" + fileSize
                + ", userPtime=" + userPtime
                + ", userUtime=" + userUtime
                + ", pickCode=" + pickCode
                + ", parentId=" + parentId
                + ", areaId=" + areaId
                + ", isPrivate=" + isPrivate
                + ", fileCategory=" + fileCategory
                + ", ico=" + ico
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SearchFileItem)) {
            return false;
        }
        SearchFileItem other = (SearchFileItem) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.userId, other.userId)
                && Objects.equals(this.sha1, other.sha1)
                && Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.fileSize, other.fileSize)
                && Objects.equals(this.userPtime, other.userPtime)
                && Objects.equals(this.userUtime, other.userUtime)
                && Objects.equals(this.pickCode, other.pickCode)
                && Objects.equals(this.parentId, other.parentId)
                && Objects.equals(this.areaId, other.areaId)
                && Objects.equals(this.isPrivate, other.isPrivate)
                && Objects.equals(this.fileCategory, other.fileCategory)
                && Objects.equals(this.ico, other.ico);
    }

    protected boolean canEqual(Object other) {
        return other instanceof SearchFileItem;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.fileId,
                this.userId,
                this.sha1,
                this.fileName,
                this.fileSize,
                this.userPtime,
                this.userUtime,
                this.pickCode,
                this.parentId,
                this.areaId,
                this.isPrivate,
                this.fileCategory,
                this.ico);
    }
}
