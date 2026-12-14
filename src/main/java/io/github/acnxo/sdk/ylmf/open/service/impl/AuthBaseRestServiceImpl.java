package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.Const;
import com.acanx.c.HTTPConst;
import com.acanx.c.MimeConst;
import com.acanx.util.StringUtil;
import com.acanx.util.URLUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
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
import io.github.acnxo.sdk.ylmf.open.rio.RefreshTokenRi;
import io.github.acnxo.sdk.ylmf.open.service.AuthBaseRestService;
import io.github.acnxo.sdk.ylmf.open.util.PassportApiResponseUtil;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import io.github.acnxo.sdk.ylmf.open.util.YlmfHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AuthBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public class AuthBaseRestServiceImpl implements AuthBaseRestService {
    private static final Logger logger = LoggerFactory.getLogger(AuthBaseRestServiceImpl.class);
    private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

    /**
     * 获取用于登录的二维码信息
     *
     * @param input 入参（client_id、code_challenge）
     * @return 二维码信息
     */
    @Override
    public PassportApiResponse<QRCodeRo> authDeviceCode(AuthDeviceCodeRi input) {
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
     *
     * @param codeVerifier 随机生成的 code_verifier 字符串
     * @return 符合 PKCE 规范的 code_challenge
     */
    @Override
    public String generateCodeChallenge(String codeVerifier) {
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
     * 轮询 获取二维码扫描状态
     *
     * @param input 入参（uid、time、sign）
     * @return 二维码扫描状态
     */
    @Override
    public QRCodeApiResponse<QRCodeStatusRo> getQRCodeStatus(GetQRCodeStatusRi input) {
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
     * 通过设备码获取 Token 参数（扫描二维码授权后登录的场景）
     *
     * @param input 入参（uid、code_verifier）
     * @return Token 信息
     */
    @Override
    public PassportApiResponse<YlmfToken> deviceCodeToToken(DeviceCodeToTokenRi input) {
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
     * 授权码换取 Token（账号密码/手机验证码登录回调使用）
     *
     * @param input 入参（client_id、client_secret、code、grant_type、redirect_uri）
     * @return Token 信息
     */
    @Override
    public PassportApiResponse<YlmfToken> authCodeToToken(AuthCodeToTokenRi input) {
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





    /**
     *    刷新token
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/AuthBaseRestService.refreshToken.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/opnx8yezo4at2be6">刷新 access_token</a></p>
     *
     * @param refreshTokenRi  旧的
     * @return  新的 token
     */
    @Override
    public PassportApiResponse<YlmfToken> refreshToken(RefreshTokenRi refreshTokenRi) {
        TypeReference<PassportApiResponse<YlmfToken>> typeRef = new TypeReference<PassportApiResponse<YlmfToken>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        String requestBody = "refresh_token=" + refreshTokenRi.oldRefreshToken();
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_REFRESH_TOKEN, null, headers, requestBody);
        PassportApiResponse<YlmfToken> response = SerializationUtil.deserializePassportApiResponse(responseBody, typeRef.getType());
        if (response.getState() == 1) {
            YlmfToken data = response.getData();
            String accessToken = data.getAccessToken();
            String refreshToken = data.getRefreshToken();
            Long expiresInSecond = data.getExpiresIn();
            System.out.println(accessToken);
            System.out.println(refreshToken);
            System.out.println(expiresInSecond);
        }
        return response;
    }





    /**
     *
     * @param oldRefreshToken  之前的刷新令牌
     * @return  新的
     */
    @Deprecated
    public static YlmfToken refreshToken(String oldRefreshToken) {
        Map<String, String> headers = new HashMap<>();
        headers.put("content-type", "application/x-www-form-urlencoded");
        String bodyText = "refresh_token=" + oldRefreshToken;
        HRequest request = HRequest.builder()
                .httpVersion(HttpClient.Version.HTTP_2)
                .method(HTTPConst.POST).url(YlmfEndpoint.URL_OPEN_REFRESH_TOKEN)
                .headers(headers)
                .body(bodyText)
                .connectTimeout(10000)
                .build();
        // 3. 发送请求并获取响应
        HResponse response = BaseHTTP.getHttpResponse(request);
        // 4. 输出结果
        logger.debug("Response StatusCode: {}", response.getStatusCode());
        if (response.getStatusCode() == 200 && StringUtil.isNotBlank(response.getBody())) {
            JsonNode jsonNode = JSON_MAPPER.readTree(response.getBody());
            String content = JSON_MAPPER.writeValueAsString(jsonNode);
            logger.debug(content);
            JsonNode stateNode = jsonNode.get("state");
            if (stateNode != null && stateNode.asInt() == 1) {
                JsonNode data = jsonNode.get("data");
                String accessToken = data.get("access_token").asText();
                String refreshToken = data.get("refresh_token").asText();
                Long expiresInSecond = data.get("expires_in").asLong();
                System.out.println(accessToken);
                System.out.println(refreshToken);
                System.out.println(expiresInSecond);
                return new YlmfToken(accessToken, refreshToken, expiresInSecond);
            }
        }
        logger.error("Response Body:{}", response.getBody());
        return null;
    }
}
