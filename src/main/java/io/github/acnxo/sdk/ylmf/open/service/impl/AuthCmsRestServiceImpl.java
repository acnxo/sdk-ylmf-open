package io.github.acnxo.sdk.ylmf.open.service.impl;

import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.QRCodeApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.YlmfToken;
import io.github.acnxo.sdk.ylmf.open.rio.AuthCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.AuthDeviceCodeRi;
import io.github.acnxo.sdk.ylmf.open.rio.DeviceCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetQRCodeStatusRi;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeRo;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeStatusRo;
import io.github.acnxo.sdk.ylmf.open.service.AuthCmsRestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.NoSuchAlgorithmException;

/**
 * AuthCmsRestService    文档：<a href="https://www.yuque.com/115yun/open">115OpenAPI</a>
 *
 * @author CNXNC
 * @since 20261127
 */
@Deprecated
public class AuthCmsRestServiceImpl implements AuthCmsRestService {
    private static final Logger logger = LoggerFactory.getLogger(AuthCmsRestServiceImpl.class);


    /**
     *  获取用于登录的二维码信息
     *
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @param clientId client_id
     * @param codeVerifier PKCE 校验用的 code_verifier（当前接口不使用）
     * @param codeChallenge PKCE 校验用的 code_challenge
     * @return 二维码信息
     * @deprecated 请改用 {@link #authDeviceCode(AuthDeviceCodeRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public PassportApiResponse<QRCodeRo> authDeviceCode(String clientId, String codeVerifier, String codeChallenge) {
        return authDeviceCode(new AuthDeviceCodeRi(clientId, codeVerifier, codeChallenge));
    }

    /**
     *  获取用于登录的二维码信息
     *
     * @param input 入参（client_id、code_challenge）
     * @return 二维码信息
     */
    @Deprecated
    @Override
    public PassportApiResponse<QRCodeRo> authDeviceCode(AuthDeviceCodeRi input) {
        AuthBaseRestServiceImpl service = new AuthBaseRestServiceImpl();
        return service.authDeviceCode(input);
    }




    /**
     * 生成 PKCE 的 code_challenge
     * @param codeVerifier 随机生成的 code_verifier 字符串
     * @return 符合 PKCE 规范的 code_challenge
     * @throws NoSuchAlgorithmException 如果 SHA-256 算法不可用
     */
    @Deprecated
    @Override
    public String generateCodeChallenge(String codeVerifier) {
        AuthBaseRestServiceImpl service = new AuthBaseRestServiceImpl();
        return service.generateCodeChallenge(codeVerifier);
    }

    /**
     *  轮询 获取二维码扫描状态
     *
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @param uid 二维码唯一标识
     * @param time 请求时间戳（秒）
     * @param sign 签名
     * @return 二维码扫描状态
     * @deprecated 请改用 {@link #getQRCodeStatus(GetQRCodeStatusRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(String uid, String time, String sign) {
        return getQRCodeStatus(new GetQRCodeStatusRi(uid, time, sign));
    }

    /**
     *  轮询 获取二维码扫描状态
     *
     * @param input 入参（uid、time、sign）
     * @return 二维码扫描状态
     */
    @Deprecated
    @Override
    public QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(GetQRCodeStatusRi input) {
        AuthBaseRestServiceImpl service = new AuthBaseRestServiceImpl();
        return service.getQRCodeStatus(input);
    }


    /**
     *  通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @param uid 二维码唯一标识
     * @param codeVerifier PKCE 校验用的 code_verifier
     * @return Token 信息
     * @deprecated 请改用 {@link #deviceCodeToToken(DeviceCodeToTokenRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public PassportApiResponse<YlmfToken> deviceCodeToToken(String uid, String codeVerifier) {
        return deviceCodeToToken(new DeviceCodeToTokenRi(uid, codeVerifier));
    }

    /**
     *  通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * @param input 入参（uid、code_verifier）
     * @return Token 信息
     */
    @Deprecated
    @Override
    public PassportApiResponse<YlmfToken> deviceCodeToToken(DeviceCodeToTokenRi input) {
        AuthBaseRestServiceImpl service = new AuthBaseRestServiceImpl();
        return service.deviceCodeToToken(input);
    }


    /**
     *  授权码换取 Token（账号密码/手机验证码登录回调使用）
     *
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @param clientId client_id
     * @param clientSecret client_secret
     * @param code 授权码
     * @param grantType 授权类型
     * @param redirectUri 回调地址
     * @return Token 信息
     * @deprecated 请改用 {@link #authCodeToToken(AuthCodeToTokenRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public PassportApiResponse<YlmfToken> authCodeToToken(String clientId, String clientSecret, String code, String grantType, String redirectUri) {
        return authCodeToToken(new AuthCodeToTokenRi(clientId, clientSecret, code, grantType, redirectUri));
    }

    /**
     *  授权码换取 Token（账号密码/手机验证码登录回调使用）
     *
     * @param input 入参（client_id、client_secret、code、grant_type、redirect_uri）
     * @return Token 信息
     */
    @Deprecated
    @Override
    public PassportApiResponse<YlmfToken> authCodeToToken(AuthCodeToTokenRi input) {
        AuthBaseRestServiceImpl service = new AuthBaseRestServiceImpl();
        return service.authCodeToToken(input);
    }


}
