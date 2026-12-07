package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.HTTPConst;
import com.acanx.c.MimeConst;
import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import io.github.acnxo.sdk.ylmf.open.c.YlmfEndpoint;
import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.YlmfToken;
import io.github.acnxo.sdk.ylmf.open.rio.RefreshTokenRi;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import io.github.acnxo.sdk.ylmf.open.util.YlmfHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Map;

/**
 * AuthBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public class AuthBaseRestService {
    private static final Logger logger = LoggerFactory.getLogger(AuthBaseRestService.class);

    private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

    /**
     *    刷新token
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/AuthBaseRestService.refreshToken.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/opnx8yezo4at2be6">刷新 access_token</a></p>
     *
     * @param refreshTokenRi  旧的
     * @return  新的 token
     */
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
