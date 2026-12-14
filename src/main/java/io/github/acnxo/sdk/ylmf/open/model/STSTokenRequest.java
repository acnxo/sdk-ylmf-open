package io.github.acnxo.sdk.ylmf.open.model;

import io.github.acnxo.sdk.validator.annotation.Required;

import java.util.Objects;

/**
 * STSTokenRequest
 *
 * @author CNXNC
 * @since 20261210
 */
public class STSTokenRequest {

    @Required(message = "accessToken不能为空")
    private String accessToken;

    public STSTokenRequest() {
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public String toString() {
        return "STSTokenRequest(accessToken=" + accessToken + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof STSTokenRequest)) {
            return false;
        }
        STSTokenRequest other = (STSTokenRequest) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken);
    }

    protected boolean canEqual(Object other) {
        return other instanceof STSTokenRequest;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken);
    }
}
