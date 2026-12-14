package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * AuthCodeToTokenRi
 *
 * 授权码换取 Token 入参
 *
 * @author CNXNC
 * @since 20261207
 */
public class AuthCodeToTokenRi {

    /** 开放平台 client_id */
    private String clientId;

    /** 开放平台 client_secret */
    private String clientSecret;

    /** 授权码 */
    private String code;

    /** 授权类型 */
    private String grantType;

    /** 回调地址 */
    private String redirectUri;

    public AuthCodeToTokenRi() {
    }

    public AuthCodeToTokenRi(String clientId, String clientSecret, String code, String grantType, String redirectUri) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.code = code;
        this.grantType = grantType;
        this.redirectUri = redirectUri;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getGrantType() {
        return grantType;
    }

    public void setGrantType(String grantType) {
        this.grantType = grantType;
    }

    public String getRedirectUri() {
        return redirectUri;
    }

    public void setRedirectUri(String redirectUri) {
        this.redirectUri = redirectUri;
    }

    @Override
    public String toString() {
        return "AuthCodeToTokenRi(clientId=" + clientId
                + ", clientSecret=" + clientSecret
                + ", code=" + code
                + ", grantType=" + grantType
                + ", redirectUri=" + redirectUri
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AuthCodeToTokenRi)) {
            return false;
        }
        AuthCodeToTokenRi other = (AuthCodeToTokenRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.clientId, other.clientId)
                && Objects.equals(this.clientSecret, other.clientSecret)
                && Objects.equals(this.code, other.code)
                && Objects.equals(this.grantType, other.grantType)
                && Objects.equals(this.redirectUri, other.redirectUri);
    }

    protected boolean canEqual(Object other) {
        return other instanceof AuthCodeToTokenRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.clientId,
                this.clientSecret,
                this.code,
                this.grantType,
                this.redirectUri);
    }
}
