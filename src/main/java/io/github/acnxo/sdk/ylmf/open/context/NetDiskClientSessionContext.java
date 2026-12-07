package io.github.acnxo.sdk.ylmf.open.context;

/**
 * UploadContext
 *
 * @author CNXNC
 * @since 20260822
 */
public class NetDiskClientSessionContext {
    /**
     *   TOKEN
     */
    private String accessToken;

    /**
     *   refreshToken
     */
    private String refreshToken;

    /**
     *   过期时间
     */
    private long expiresIn;


    public NetDiskClientSessionContext(String accessToken, String refreshToken, long expiresIn) {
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
    public void setRefreshToken(String refreshToken) {}

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }
}
