package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * DeviceCodeToTokenRi
 *
 * 通过设备码（二维码授权）获取 Token 入参
 *
 * @author CNXNC
 * @since 20261207
 */
@Data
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
}
