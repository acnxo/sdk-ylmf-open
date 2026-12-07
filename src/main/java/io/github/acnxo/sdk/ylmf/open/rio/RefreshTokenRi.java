package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

public final class RefreshTokenRi {
    /**
     *   之前的到的（还未过期的）RefreshToken
     */
    private final String refreshToken;

    public RefreshTokenRi(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String oldRefreshToken() {
        return refreshToken;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (RefreshTokenRi) obj;
        return Objects.equals(this.refreshToken, that.refreshToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(refreshToken);
    }

    @Override
    public String toString() {
        return "RefreshTokenRi[" +
                "oldRefreshToken=" + refreshToken + ']';
    }

}