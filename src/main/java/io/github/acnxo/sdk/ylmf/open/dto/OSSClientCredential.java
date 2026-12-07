package io.github.acnxo.sdk.ylmf.open.dto;

import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;

public class OSSClientCredential {
    private  String region;
    private  String endpoint;
    private  String accessKeyId;
    private  String accessKeySecret;
    private  String securityToken;
    private  String expiration;


    public OSSClientCredential(String region, String endpoint, String accessKeyId, String accessKeySecret, String securityToken, String expiration) {
        this.endpoint = endpoint;
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        this.securityToken = securityToken;
        this.region = region;
        this.expiration = expiration;
    }

    public OSSClientCredential(UploadSessionContext context) {
        this.region = context.getRegion();
        this.endpoint = context.getEndpoint();
        this.accessKeyId = context.getAccessKeyId();
        this.accessKeySecret = context.getAccessKeySecret();
        this.securityToken = context.getSecurityToken();
        this.expiration = context.getExpiration();
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getAccessKeyId() {
        return accessKeyId;
    }

    public void setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
    }

    public String getAccessKeySecret() {
        return accessKeySecret;
    }

    public void setAccessKeySecret(String accessKeySecret) {
        this.accessKeySecret = accessKeySecret;
    }

    public String getSecurityToken() {
        return securityToken;
    }

    public void setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
    }
}