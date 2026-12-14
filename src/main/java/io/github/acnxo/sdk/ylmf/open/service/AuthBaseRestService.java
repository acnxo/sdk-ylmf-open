package io.github.acnxo.sdk.ylmf.open.service;

import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.QRCodeApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.YlmfToken;
import io.github.acnxo.sdk.ylmf.open.rio.AuthCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.AuthDeviceCodeRi;
import io.github.acnxo.sdk.ylmf.open.rio.DeviceCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetQRCodeStatusRi;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeRo;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeStatusRo;
import io.github.acnxo.sdk.ylmf.open.rio.RefreshTokenRi;

/**
 * AuthBaseRestService   认证相关基础接口（刷新 token）
 *
 * <p>实现类：{@link io.github.acnxo.sdk.ylmf.open.service.impl.AuthBaseRestServiceImpl}</p>
 * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open">115OpenAPI</a></p>
 *
 * @author CNXNC
 * @since 20260821
 */
public interface AuthBaseRestService {

    /**
     * 获取用于登录的二维码信息
     *
     * @param input 入参（client_id、code_challenge）
     * @return 二维码信息
     */
    PassportApiResponse<QRCodeRo> authDeviceCode(AuthDeviceCodeRi input);

    /**
     * 生成 PKCE 的 code_challenge
     *
     * @param codeVerifier 随机生成的 code_verifier 字符串
     * @return 符合 PKCE 规范的 code_challenge
     */
    String generateCodeChallenge(String codeVerifier);

    /**
     * 轮询 获取二维码扫描状态
     *
     * @param input 入参（uid、time、sign）
     * @return 二维码扫描状态
     */
    QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(GetQRCodeStatusRi input);

    /**
     * 通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * @param input 入参（uid、code_verifier）
     * @return Token 信息
     */
    PassportApiResponse<YlmfToken> deviceCodeToToken(DeviceCodeToTokenRi input);

    /**
     * 授权码换取 Token（账号密码/手机验证码登录回调使用）
     *
     * @param input 入参（client_id、client_secret、code、grant_type、redirect_uri）
     * @return Token 信息
     */
    PassportApiResponse<YlmfToken> authCodeToToken(AuthCodeToTokenRi input);



    /**
     * 刷新token
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/AuthBaseRestService.refreshToken.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/opnx8yezo4at2be6">刷新 access_token</a></p>
     *
     * @param refreshTokenRi 旧的刷新令牌入参
     * @return 新的 token
     */
    PassportApiResponse<YlmfToken> refreshToken(RefreshTokenRi refreshTokenRi);


}
