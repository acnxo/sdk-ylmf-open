package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * QRCodeRo
 *
 * @author CNXNC
 * @since 20261127
 */
@Data
public class QRCodeRo {

//    /**
//     * code_verifier (PKCE)
//     */
//    private String codeVerifier;
//
//    /**
//     * code_challenge (PKCE)
//     */
//    private String codeChallenge;
//
//    /**
//     * 客户端ID
//     */
//    private String clientId;

    /**
     * code_challenge_method
     */
//    @Builder.Default
//    private String codeChallengeMethod = "sha256";

    /**
     * 设备码UID
     */
    private String uid;

    /**
     * 二维码URL
     */
    private String qrCode;

    /**
     * 时间戳
     */
    private String time;

    /**
     * 签名
     */
    private String sign;
}
