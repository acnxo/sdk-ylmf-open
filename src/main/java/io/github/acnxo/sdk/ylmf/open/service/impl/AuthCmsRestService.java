package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.Const;
import com.acanx.c.HTTPConst;
import com.acanx.c.MimeConst;
import com.acanx.util.URLUtil;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.c.YlmfEndpoint;
import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.QRCodeApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.YlmfToken;
import io.github.acnxo.sdk.ylmf.open.rio.AuthCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.AuthDeviceCodeRi;
import io.github.acnxo.sdk.ylmf.open.rio.DeviceCodeToTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetQRCodeStatusRi;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeRo;
import io.github.acnxo.sdk.ylmf.open.rio.QRCodeStatusRo;
import io.github.acnxo.sdk.ylmf.open.util.PassportApiResponseUtil;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import io.github.acnxo.sdk.ylmf.open.util.YlmfHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AuthCmsRestService    文档：<a href="https://www.yuque.com/115yun/open">115OpenAPI</a>
 *
 * @author CNXNC
 * @since 20261127
 */
public class AuthCmsRestService {
    private static final Logger logger = LoggerFactory.getLogger(AuthCmsRestService.class);


    /**
     *  获取用于登录的二维码信息
     *
     * @param clientId client_id
     * @param codeVerifier PKCE 校验用的 code_verifier（当前接口不使用）
     * @param codeChallenge PKCE 校验用的 code_challenge
     * @return 二维码信息
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @deprecated 请改用 {@link #authDeviceCode(AuthDeviceCodeRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public static PassportApiResponse<QRCodeRo> authDeviceCode(String clientId, String codeVerifier, String codeChallenge) {
        return authDeviceCode(new AuthDeviceCodeRi(clientId, codeVerifier, codeChallenge));
    }

    /**
     *  获取用于登录的二维码信息
     *
     * @param input 入参（client_id、code_challenge）
     * @return 二维码信息
     */
    public static PassportApiResponse<QRCodeRo> authDeviceCode(AuthDeviceCodeRi input) {
        Map<String, String> formData = new HashMap<>();
        formData.put("client_id", input.getClientId());
        formData.put("code_challenge", input.getCodeChallenge());
        formData.put("code_challenge_method", "sha256");

        String requestFormBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining(Const.STR_AND));
        TypeReference<PassportApiResponse<QRCodeRo>> typeRef = new TypeReference<PassportApiResponse<QRCodeRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_AUTH_DEVICE_CODE, null, headers, requestFormBody);
        PassportApiResponse<QRCodeRo> response = SerializationUtil.deserializePassportApiResponse(responseBody, typeRef.getType());
        if (!PassportApiResponseUtil.isOK(response)) {
            QRCodeRo data = response.getData();
            logger.info(JSONUtil.toJSONStringForStorage(data));
        }
        return response;
    }




    /**
     * 生成 PKCE 的 code_challenge
     * @param codeVerifier 随机生成的 code_verifier 字符串
     * @return 符合 PKCE 规范的 code_challenge
     * @throws NoSuchAlgorithmException 如果 SHA-256 算法不可用
     */
    public static String generateCodeChallenge(String codeVerifier) {
        // 1. 对 code_verifier 进行 SHA-256 哈希
        MessageDigest digest = null;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] hashBytes = digest.digest(codeVerifier.getBytes(StandardCharsets.US_ASCII));
        // 2. Base64 编码哈希结果
        return Base64.getUrlEncoder().withoutPadding().encodeToString(hashBytes);
    }

    /**
     *  轮询 获取二维码扫描状态
     *
     * @param uid 二维码唯一标识
     * @param time 请求时间戳（秒）
     * @param sign 签名
     * @return 二维码扫描状态
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @deprecated 请改用 {@link #getQRCodeStatus(GetQRCodeStatusRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public static QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(String uid, String time, String sign) {
        return getQRCodeStatus(new GetQRCodeStatusRi(uid, time, sign));
    }

    /**
     *  轮询 获取二维码扫描状态
     *
     * @param input 入参（uid、time、sign）
     * @return 二维码扫描状态
     */
    public static QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(GetQRCodeStatusRi input) {
        // 设置请求体参数
        Map<String, String> params = new HashMap<>();
        params.put("uid", input.getUid());
        params.put("time", input.getTime());
        params.put("sign", input.getSign());
        TypeReference<QRCodeApiResponse<QRCodeStatusRo>> typeRef = new TypeReference<QRCodeApiResponse<QRCodeStatusRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_GET_QRCODE_STATUS, params, headers, null);
        return SerializationUtil.deserializeQRCodeApiResponse(responseBody, typeRef.getType());
    }


    /**
     *  通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * @param uid 二维码唯一标识
     * @param codeVerifier PKCE 校验用的 code_verifier
     * @return Token 信息
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @deprecated 请改用 {@link #deviceCodeToToken(DeviceCodeToTokenRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public static PassportApiResponse<YlmfToken> deviceCodeToToken(String uid, String codeVerifier) {
        return deviceCodeToToken(new DeviceCodeToTokenRi(uid, codeVerifier));
    }

    /**
     *  通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * @param input 入参（uid、code_verifier）
     * @return Token 信息
     */
    public static PassportApiResponse<YlmfToken> deviceCodeToToken(DeviceCodeToTokenRi input) {
        // 设置请求体参数
        Map<String, String> formData = new HashMap<>();
        formData.put("uid", input.getUid());
        formData.put("code_verifier", input.getCodeVerifier());
        String requestFormBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining(Const.STR_AND));
        TypeReference<PassportApiResponse<YlmfToken>> typeRef = new TypeReference<PassportApiResponse<YlmfToken>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_DEVICE_CODE_TO_TOKEN, null, headers, requestFormBody);
        PassportApiResponse<YlmfToken> response = SerializationUtil.deserializePassportApiResponse(responseBody, typeRef.getType());
        return response;
    }


    /**
     *  授权码换取 Token（账号密码登录回调使用）
     *
     * @param clientId client_id
     * @param clientSecret client_secret
     * @param code 授权码
     * @param grantType 授权类型
     * @param redirectUri 回调地址
     * @return Token 信息
     * <p>包装方法：内部委托到同名 Ri 入参方法，保留用于渐进式迁移，计划在后续版本移除。</p>
     *
     * @deprecated 请改用 {@link #authCodeToToken(AuthCodeToTokenRi)}，便于后续增减参数时不必改动方法签名
     */
    @Deprecated(since = "0.0.1", forRemoval = true)
    public static PassportApiResponse<YlmfToken> authCodeToToken(String clientId, String clientSecret, String code, String grantType, String redirectUri) {
        return authCodeToToken(new AuthCodeToTokenRi(clientId, clientSecret, code, grantType, redirectUri));
    }

    /**
     *  授权码换取 Token（账号密码登录回调使用）
     *
     * @param input 入参（client_id、client_secret、code、grant_type、redirect_uri）
     * @return Token 信息
     */
    public static PassportApiResponse<YlmfToken> authCodeToToken(AuthCodeToTokenRi input) {
        // 构建请求体
        Map<String, String> formData = new HashMap<>();
        formData.put("client_id", input.getClientId());
        formData.put("client_secret", input.getClientSecret());
        formData.put("code", input.getCode());
        formData.put("grant_type", input.getGrantType());
        formData.put("redirect_uri", input.getRedirectUri());

        String requestFormBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining(Const.STR_AND));
        TypeReference<PassportApiResponse<YlmfToken>> typeRef = new TypeReference<PassportApiResponse<YlmfToken>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_AUTH_CODE_TO_TOKEN, null, headers, requestFormBody);
        PassportApiResponse<YlmfToken> response = SerializationUtil.deserializePassportApiResponse(responseBody, typeRef.getType());
        if (!PassportApiResponseUtil.isOK(response)) {
            YlmfToken data = response.getData();
            System.out.println(JSONUtil.toJSONStringForStorage(data));
        }
        return response;
    }



}
