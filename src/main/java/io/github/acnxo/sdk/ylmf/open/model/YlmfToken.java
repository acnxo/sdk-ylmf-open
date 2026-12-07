package io.github.acnxo.sdk.ylmf.open.model;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class YlmfToken {

    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("refresh_token")
    private String refreshToken;

    @JsonProperty("expires_in")
    private Long expiresIn;

    public YlmfToken() {
    }

    public YlmfToken(String accessToken, String refreshToken, Long expiresIn) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresIn = expiresIn;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof YlmfToken ylmfToken)) return false;
        return Objects.equals(getAccessToken(), ylmfToken.getAccessToken()) && Objects.equals(getRefreshToken(), ylmfToken.getRefreshToken()) && Objects.equals(getExpiresIn(), ylmfToken.getExpiresIn());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getAccessToken(), getRefreshToken(), getExpiresIn());
    }

    @Override
    public String toString() {
        return "YlmfToken{" +
                "accessToken='" + accessToken + '\'' +
                ", refreshToken='" + refreshToken + '\'' +
                ", expiresIn=" + expiresIn +
                '}';
    }
}
