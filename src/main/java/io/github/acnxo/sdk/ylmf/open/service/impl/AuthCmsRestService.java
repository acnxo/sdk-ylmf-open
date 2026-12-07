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
     *  获取用于登录的二维码信息   获取用于登录的二维码信息
     *
     * @return
     */
    public static PassportApiResponse<QRCodeRo> authDeviceCode(String clientId, String codeVerifier, String codeChallenge) {
        Map<String, String> formData = new HashMap<>();
        formData.put("client_id", clientId);
        formData.put("code_challenge", codeChallenge);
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
     * @param uid
     * @param time
     * @param sign
     * @return
     */
    public static QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(String uid, String time, String sign) {
        // 设置请求体参数
        Map<String, String> params = new HashMap<>();
        params.put("uid", uid);
        params.put("time", time);
        params.put("sign", sign);
        TypeReference<QRCodeApiResponse<QRCodeStatusRo>> typeRef = new TypeReference<QRCodeApiResponse<QRCodeStatusRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_GET_QRCODE_STATUS, params, headers, null);
        return SerializationUtil.deserializeQRCodeApiResponse(responseBody, typeRef.getType());
    }


    /**
     *  通过设备码获取 Token 参数   通过扫描二维码后授权后登录的场景
     *
     * @param uid
     * @param codeVerifier
     * @return
     */
    public static PassportApiResponse<YlmfToken> deviceCodeToToken(String uid, String codeVerifier) {
        // 设置请求体参数
        Map<String, String> formData = new HashMap<>();
        formData.put("uid", uid);
        formData.put("code_verifier", codeVerifier);
        String requestFormBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining(Const.STR_AND));
        TypeReference<PassportApiResponse<QRCodeRo>> typeRef = new TypeReference<PassportApiResponse<QRCodeRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_DEVICE_CODE_TO_TOKEN, null, headers, requestFormBody);
        PassportApiResponse<YlmfToken> response = SerializationUtil.deserializePassportApiResponse(responseBody, typeRef.getType());
        return response;
    }


    /**
     *  授权码换取Token（账号密码登录回调使用）
     * @param clientId
     * @param clientSecret
     * @param code
     * @param grantType
     * @param redirectUri
     * @return
     */
    public static PassportApiResponse<YlmfToken> authCodeToToken(String clientId, String clientSecret, String code, String grantType, String redirectUri) {
        // 构建请求体
        Map<String, String> formData = new HashMap<>();
        formData.put("client_id", clientId);
        formData.put("client_secret", clientSecret);
        formData.put("code", code);
        formData.put("grant_type", grantType);
        formData.put("redirect_uri", redirectUri);

        String requestFormBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining(Const.STR_AND));
        TypeReference<PassportApiResponse<QRCodeRo>> typeRef = new TypeReference<PassportApiResponse<QRCodeRo>>() {};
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
