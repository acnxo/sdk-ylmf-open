package io.github.acnxo.sdk.ylmf.oss.model;

import com.acanx.annotation.Alpha;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.acnxo.sdk.validator.annotation.Required;
import io.github.acnxo.sdk.ylmf.open.model.CallbackRequest;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;

import java.util.Objects;

/**
 * UploadRestIn
 *
 * @author CNXNC
 * @since 20261208
 */
@Alpha
public class OssUploadRestIn {

    /**
     * 上传模式（Single/Multi/Directory）
     *
     * <p>当前链路未消费（HTTP 直传不使用），保留作预留字段：后续批量/目录上传
     * 按模式分流时启用。</p>
     */
    @JsonProperty("upload_mode")
    private String uploadMode;

    @Required(message = "endpoint不能为空")
    private String endpoint;

    @Required(message = "region不能为空")
    private String region;

    @Required(message = "bucket不能为空")
    private String bucket;


    @Required(message = "sk不能为空")
    @JsonProperty("sk")
    private String accessKeySecret;

    @Required(message = "ak不能为空")
    @JsonProperty("ak")
    private String accessKeyId;

    @Required(message = "st(securityToken)不能为空")
    @JsonProperty("st")
    private String securityToken;
    @Required(message = "expiration不能为空")
    private String expiration;



    private String object;

    private String key;

    /**
     *   上传覆盖标识  默认为false
     */
    @Required(message = "flagOverWrite不能为空")
    private Boolean flagOverWrite = false;


    private Integer idx;

    /**
     *  上传后保存的文件名
     */
    private String fileName;

    @Required(message = "filePath不能为空")
    private String filePath;

    private String fileId;

    private String preId;

    @Required(message = "fileSize不能为空")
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

    @Required(message = "endpoint不能为空")
    @JsonProperty("callback")
    private CallbackRequest callback;

    @Required(message = "endpoint不能为空")
    @JsonProperty("callback_var")
    private CallbackVar callbackVar;

    public OssUploadRestIn() {
    }

    public String getUploadMode() {
        return uploadMode;
    }

    public void setUploadMode(String uploadMode) {
        this.uploadMode = uploadMode;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket;
    }

    public String getAccessKeySecret() {
        return accessKeySecret;
    }

    public void setAccessKeySecret(String accessKeySecret) {
        this.accessKeySecret = accessKeySecret;
    }

    public String getAccessKeyId() {
        return accessKeyId;
    }

    public void setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
    }

    public String getSecurityToken() {
        return securityToken;
    }

    public void setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
    }

    public String getExpiration() {
        return expiration;
    }

    public void setExpiration(String expiration) {
        this.expiration = expiration;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Boolean getFlagOverWrite() {
        return flagOverWrite;
    }

    public void setFlagOverWrite(Boolean flagOverWrite) {
        this.flagOverWrite = flagOverWrite;
    }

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

    public CallbackRequest getCallback() {
        return callback;
    }

    public void setCallback(CallbackRequest callback) {
        this.callback = callback;
    }

    public CallbackVar getCallbackVar() {
        return callbackVar;
    }

    public void setCallbackVar(CallbackVar callbackVar) {
        this.callbackVar = callbackVar;
    }

    @Override
    public String toString() {
        return "OssUploadRestIn(uploadMode=" + uploadMode
                + ", endpoint=" + endpoint
                + ", region=" + region
                + ", bucket=" + bucket
                + ", accessKeySecret=" + accessKeySecret
                + ", accessKeyId=" + accessKeyId
                + ", securityToken=" + securityToken
                + ", expiration=" + expiration
                + ", object=" + object
                + ", key=" + key
                + ", flagOverWrite=" + flagOverWrite
                + ", idx=" + idx
                + ", fileName=" + fileName
                + ", filePath=" + filePath
                + ", fileId=" + fileId
                + ", preId=" + preId
                + ", fileSize=" + fileSize
                + ", fileSha1=" + fileSha1
                + ", fileSha1Prefix128K=" + fileSha1Prefix128K
                + ", pickCode=" + pickCode
                + ", fileType=" + fileType
                + ", topUpload=" + topUpload
                + ", signKey=" + signKey
                + ", signCheck=" + signCheck
                + ", signVal=" + signVal
                + ", callback=" + callback
                + ", callbackVar=" + callbackVar
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OssUploadRestIn)) {
            return false;
        }
        OssUploadRestIn other = (OssUploadRestIn) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.uploadMode, other.uploadMode)
                && Objects.equals(this.endpoint, other.endpoint)
                && Objects.equals(this.region, other.region)
                && Objects.equals(this.bucket, other.bucket)
                && Objects.equals(this.accessKeySecret, other.accessKeySecret)
                && Objects.equals(this.accessKeyId, other.accessKeyId)
                && Objects.equals(this.securityToken, other.securityToken)
                && Objects.equals(this.expiration, other.expiration)
                && Objects.equals(this.object, other.object)
                && Objects.equals(this.key, other.key)
                && Objects.equals(this.flagOverWrite, other.flagOverWrite)
                && Objects.equals(this.idx, other.idx)
                && Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.filePath, other.filePath)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.preId, other.preId)
                && Objects.equals(this.fileSize, other.fileSize)
                && Objects.equals(this.fileSha1, other.fileSha1)
                && Objects.equals(this.fileSha1Prefix128K, other.fileSha1Prefix128K)
                && Objects.equals(this.pickCode, other.pickCode)
                && Objects.equals(this.fileType, other.fileType)
                && Objects.equals(this.topUpload, other.topUpload)
                && Objects.equals(this.signKey, other.signKey)
                && Objects.equals(this.signCheck, other.signCheck)
                && Objects.equals(this.signVal, other.signVal)
                && Objects.equals(this.callback, other.callback)
                && Objects.equals(this.callbackVar, other.callbackVar);
    }

    protected boolean canEqual(Object other) {
        return other instanceof OssUploadRestIn;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.uploadMode,
                this.endpoint,
                this.region,
                this.bucket,
                this.accessKeySecret,
                this.accessKeyId,
                this.securityToken,
                this.expiration,
                this.object,
                this.key,
                this.flagOverWrite,
                this.idx,
                this.fileName,
                this.filePath,
                this.fileId,
                this.preId,
                this.fileSize,
                this.fileSha1,
                this.fileSha1Prefix128K,
                this.pickCode,
                this.fileType,
                this.topUpload,
                this.signKey,
                this.signCheck,
                this.signVal,
                this.callback,
                this.callbackVar);
    }
}
