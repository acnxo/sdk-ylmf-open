package io.github.acnxo.sdk.ylmf.open.model;

import java.util.Objects;

/**
 * YlmfTokenRequest
 *
 * @author CNXNC
 * @since 20261210
 */
public class YlmfTokenRequest {

    private String body;


    public YlmfTokenRequest() {
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public String toString() {
        return "YlmfTokenRequest(body=" + body + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof YlmfTokenRequest)) {
            return false;
        }
        YlmfTokenRequest other = (YlmfTokenRequest) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.body, other.body);
    }

    protected boolean canEqual(Object other) {
        return other instanceof YlmfTokenRequest;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.body);
    }
}
