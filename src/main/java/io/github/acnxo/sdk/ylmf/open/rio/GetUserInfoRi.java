package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetUserInfoRi
 *
 * 获取用户空间和vip信息入参
 *
 * @author CNXNC
 * @since 20260822
 */
public class GetUserInfoRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    public GetUserInfoRi() {
    }



    public GetUserInfoRi(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public String toString() {
        return "GetUserInfoRi(accessToken=" + accessToken + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetUserInfoRi)) {
            return false;
        }
        GetUserInfoRi other = (GetUserInfoRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetUserInfoRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken);
    }
}
