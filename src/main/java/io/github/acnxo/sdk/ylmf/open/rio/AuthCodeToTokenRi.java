package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * AuthCodeToTokenRi
 *
 * 授权码换取 Token 入参
 *
 * @author CNXNC
 * @since 20261207
 */
@Data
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
}
