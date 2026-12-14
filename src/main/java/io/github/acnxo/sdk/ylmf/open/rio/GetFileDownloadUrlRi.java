package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetFileDownloadUrlRi
 *
 * 根据文件提取码取文件下载地址入参
 *
 * @author CNXNC
 * @since 20260822
 */
public class GetFileDownloadUrlRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 文件提取码 */
    private String pickCode;

    public GetFileDownloadUrlRi() {
    }

    public GetFileDownloadUrlRi(String accessToken, String pickCode) {
        this.accessToken = accessToken;
        this.pickCode = pickCode;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getPickCode() {
        return pickCode;
    }

    public void setPickCode(String pickCode) {
        this.pickCode = pickCode;
    }

    @Override
    public String toString() {
        return "GetFileDownloadUrlRi(accessToken=" + accessToken
                + ", pickCode=" + pickCode
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetFileDownloadUrlRi)) {
            return false;
        }
        GetFileDownloadUrlRi other = (GetFileDownloadUrlRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.pickCode, other.pickCode);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetFileDownloadUrlRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.pickCode);
    }
}
