package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * DeviceCodeToTokenRi
 *
 * 通过设备码（二维码授权）获取 Token 入参
 *
 * @author CNXNC
 * @since 20261207
 */
public class DeviceCodeToTokenRi {

    /** 二维码唯一标识 */
    private String uid;

    /** PKCE 校验用的 code_verifier */
    private String codeVerifier;

    public DeviceCodeToTokenRi() {
    }

    public DeviceCodeToTokenRi(String uid, String codeVerifier) {
        this.uid = uid;
        this.codeVerifier = codeVerifier;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getCodeVerifier() {
        return codeVerifier;
    }

    public void setCodeVerifier(String codeVerifier) {
        this.codeVerifier = codeVerifier;
    }

    @Override
    public String toString() {
        return "DeviceCodeToTokenRi(uid=" + uid
                + ", codeVerifier=" + codeVerifier
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DeviceCodeToTokenRi)) {
            return false;
        }
        DeviceCodeToTokenRi other = (DeviceCodeToTokenRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.uid, other.uid)
                && Objects.equals(this.codeVerifier, other.codeVerifier);
    }

    protected boolean canEqual(Object other) {
        return other instanceof DeviceCodeToTokenRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.uid,
                this.codeVerifier);
    }
}
