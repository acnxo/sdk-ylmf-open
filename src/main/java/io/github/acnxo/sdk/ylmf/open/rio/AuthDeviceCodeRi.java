package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * AuthDeviceCodeRi
 *
 * 获取用于登录的二维码信息入参
 *
 * @author CNXNC
 * @since 20261207
 */
@Data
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
}
