package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * AuthDeviceCodeRi
 *
 * 获取用于登录的二维码信息入参
 *
 * @author CNXNC
 * @since 20261207
 */
public class AuthDeviceCodeRi {

    /** 开放平台 client_id */
    private String clientId;

    /** PKCE 校验用的 code_verifier（当前接口不使用，后续扩展保留） */
    private String codeVerifier;

    /** PKCE 校验用的 code_challenge */
    private String codeChallenge;

    public AuthDeviceCodeRi() {
    }

    public AuthDeviceCodeRi(String clientId, String codeVerifier, String codeChallenge) {
        this.clientId = clientId;
        this.codeVerifier = codeVerifier;
        this.codeChallenge = codeChallenge;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getCodeVerifier() {
        return codeVerifier;
    }

    public void setCodeVerifier(String codeVerifier) {
        this.codeVerifier = codeVerifier;
    }

    public String getCodeChallenge() {
        return codeChallenge;
    }

    public void setCodeChallenge(String codeChallenge) {
        this.codeChallenge = codeChallenge;
    }

    @Override
    public String toString() {
        return "AuthDeviceCodeRi(clientId=" + clientId
                + ", codeVerifier=" + codeVerifier
                + ", codeChallenge=" + codeChallenge
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AuthDeviceCodeRi)) {
            return false;
        }
        AuthDeviceCodeRi other = (AuthDeviceCodeRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.clientId, other.clientId)
                && Objects.equals(this.codeVerifier, other.codeVerifier)
                && Objects.equals(this.codeChallenge, other.codeChallenge);
    }

    protected boolean canEqual(Object other) {
        return other instanceof AuthDeviceCodeRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.clientId,
                this.codeVerifier,
                this.codeChallenge);
    }
}
