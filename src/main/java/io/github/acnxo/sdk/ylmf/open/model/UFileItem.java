package io.github.acnxo.sdk.ylmf.open.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UFileItem
 *
 * 115 开放平台 获取文件列表 返回的文件(夹)项
 *
 *  参考  <a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a>
 *
 * @author CNXNC
 * @since 20260818
 */
public class UFileItem {

    /** 文件ID */
    @JsonProperty("fid")
    private String fileId;

    /** 文件sha1值 */
    @JsonProperty("sha1")
    private String sha1;

    /** 文件(夹)名称 */
    @JsonProperty("fn")
    private String fileName;

    /** 文件大小 */
    @JsonProperty("fs")
    private Long fileSize;

    /** 修改时间 */
    @JsonProperty("upt")
    private Long updateTime;

    /** 修改时间 */
    @JsonProperty("uet")
    private Long editTime;

    /** 上传时间 */
    @JsonProperty("uppt")
    private Long uploadTime;

    /** 文件提取码 */
    @JsonProperty("pc")
    private String pickCode;

    /** 父目录ID */
    @JsonProperty("pid")
    private String parentId;

    /** 文件状态；1 正常，7 删除(回收站)，120 彻底删除 */
    @JsonProperty("aid")
    private String aid;

    /** 文件上传状态；0/2 未上传完成，1 已上传完成 */
    @JsonProperty("fta")
    private String fta;

    /** 是否星标；1：星标 */
    @JsonProperty("ism")
    private String isStar;

    /** 是否加密；1：加密 */
    @JsonProperty("isp")
    private Integer isEncrypted;

    /** 是否分享；0 否，1 是 */
    @JsonProperty("iss")
    private Integer isShare;

    /** 接口原字段 */
    @JsonProperty("ic")
    private String ic;

    /** 文件分类；0 文件夹，1 文件 */
    @JsonProperty("fc")
    private String fileCategory;

    /** 文件后缀名 */
    @JsonProperty("ico")
    private String ico;

    /** 音频长度 */
    @JsonProperty("fatr")
    private String fatr;

    /** 文件备注 */
    @JsonProperty("fdesc")
    private String fileDesc;

    /** 接口原字段 */
    @JsonProperty("fvs")
    private Integer fvs;

    /** 文件唯一标识 */
    @JsonProperty("fuuid")
    private Long fileUuid;

    /** 文件类型 */
    @JsonProperty("ftype")
    private String fileType;

    /** 文件标签 */
    @JsonProperty("fflabel")
    private String fileLabel;

    /** 动态图片地址 */
    @JsonProperty("d_img")
    private String dImg;

    /** 文件标签列表 */
    @JsonProperty("fl")
    private List<FileLabel> fileLabels;

    /** 是否置顶；0 否，1 是 */
    @JsonProperty("is_top")
    private Integer isTop;

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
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

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    public Long getEditTime() {
        return editTime;
    }

    public void setEditTime(Long editTime) {
        this.editTime = editTime;
    }

    public Long getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Long uploadTime) {
        this.uploadTime = uploadTime;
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

    public String getAid() {
        return aid;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public String getFta() {
        return fta;
    }

    public void setFta(String fta) {
        this.fta = fta;
    }

    public String getIsStar() {
        return isStar;
    }

    public void setIsStar(String isStar) {
        this.isStar = isStar;
    }

    public Integer getIsEncrypted() {
        return isEncrypted;
    }

    public void setIsEncrypted(Integer isEncrypted) {
        this.isEncrypted = isEncrypted;
    }

    public Integer getIsShare() {
        return isShare;
    }

    public void setIsShare(Integer isShare) {
        this.isShare = isShare;
    }

    public String getIc() {
        return ic;
    }

    public void setIc(String ic) {
        this.ic = ic;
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

    public String getFatr() {
        return fatr;
    }

    public void setFatr(String fatr) {
        this.fatr = fatr;
    }

    public String getFileDesc() {
        return fileDesc;
    }

    public void setFileDesc(String fileDesc) {
        this.fileDesc = fileDesc;
    }

    public Integer getFvs() {
        return fvs;
    }

    public void setFvs(Integer fvs) {
        this.fvs = fvs;
    }

    public Long getFileUuid() {
        return fileUuid;
    }

    public void setFileUuid(Long fileUuid) {
        this.fileUuid = fileUuid;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileLabel() {
        return fileLabel;
    }

    public void setFileLabel(String fileLabel) {
        this.fileLabel = fileLabel;
    }

    public String getDImg() {
        return dImg;
    }

    public void setDImg(String dImg) {
        this.dImg = dImg;
    }

    public List<FileLabel> getFileLabels() {
        return fileLabels;
    }

    public void setFileLabels(List<FileLabel> fileLabels) {
        this.fileLabels = fileLabels;
    }

    public Integer getIsTop() {
        return isTop;
    }

    public void setIsTop(Integer isTop) {
        this.isTop = isTop;
    }


    @Override
    public String toString() {
        return "UFileItem{" +
                "fileId='" + fileId + '\'' +
                ", sha1='" + sha1 + '\'' +
                ", fileName='" + fileName + '\'' +
                ", fileSize=" + fileSize +
                ", updateTime=" + updateTime +
                ", editTime=" + editTime +
                ", uploadTime=" + uploadTime +
                ", pickCode='" + pickCode + '\'' +
                ", parentId='" + parentId + '\'' +
                ", aid='" + aid + '\'' +
                ", fta='" + fta + '\'' +
                ", isStar='" + isStar + '\'' +
                ", isEncrypted=" + isEncrypted +
                ", isShare=" + isShare +
                ", ic='" + ic + '\'' +
                ", fileCategory='" + fileCategory + '\'' +
                ", ico='" + ico + '\'' +
                ", fatr='" + fatr + '\'' +
                ", fileDesc='" + fileDesc + '\'' +
                ", fvs=" + fvs +
                ", fileUuid=" + fileUuid +
                ", fileType='" + fileType + '\'' +
                ", fileLabel='" + fileLabel + '\'' +
                ", dImg='" + dImg + '\'' +
                ", fileLabels=" + fileLabels +
                ", isTop=" + isTop +
                '}';
    }
}
