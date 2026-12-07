package io.github.acnxo.sdk.ylmf.open.dto;

/**
 * PendingFileMeta
 *
 * @author CNXNC
 * @since 20260822
 */
public class PendingFileMeta {

    private Integer idx;

    private String fileName;

    private String filePath;

    private String fileId;

    private String preId;

    private Long fileSize;

    /**
     *  115文件（文件夹的）标识码
     */
    private String fileSha1;

    private String fileSha1Prefix128K;

    private String pickCode;
    private String fileType;
    private Integer topUpload;
    private String signKey;
    private String signCheck;
    private String signVal;

    public Integer getIdx() {
        return idx;
    }

    public void setIdx(Integer idx) {
        this.idx = idx;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getPreId() {
        return preId;
    }

    public void setPreId(String preId) {
        this.preId = preId;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileSha1() {
        return fileSha1;
    }

    public void setFileSha1(String fileSha1) {
        this.fileSha1 = fileSha1;
    }

    public String getFileSha1Prefix128K() {
        return fileSha1Prefix128K;
    }

    public void setFileSha1Prefix128K(String fileSha1Prefix128K) {
        this.fileSha1Prefix128K = fileSha1Prefix128K;
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Integer getTopUpload() {
        return topUpload;
    }

    public void setTopUpload(Integer topUpload) {
        this.topUpload = topUpload;
    }

    public String getSignKey() {
        return signKey;
    }

    public void setSignKey(String signKey) {
        this.signKey = signKey;
    }

    public String getSignCheck() {
        return signCheck;
    }

    public void setSignCheck(String signCheck) {
        this.signCheck = signCheck;
    }

    public String getSignVal() {
        return signVal;
    }

    public void setSignVal(String signVal) {
        this.signVal = signVal;
    }
}
