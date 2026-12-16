package io.github.acnxo.sdk.ylmf.open.context;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UploadSessionContext
 *
 * @author CNXNC
 * @since 20260823
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UploadSessionContext {

    /**
     * 上传模式（Single/Multi/Directory）
     *
     * <p>当前链路未消费（HTTP 直传不使用），保留作预留字段：后续批量/目录上传
     * 按模式分流时启用。</p>
     */
    @JsonProperty("upload_mode")
    private String uploadMode;

    private String endpoint;
    private String region;
    @JsonProperty("access_key_secret")
    private String accessKeySecret;
    @JsonProperty("access_key_id")
    private String accessKeyId;
    @JsonProperty("security_token")
    private String securityToken;
    private String expiration;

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
}
