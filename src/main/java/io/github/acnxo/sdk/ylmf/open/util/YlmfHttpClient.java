package io.github.acnxo.sdk.ylmf.open.util;

import io.github.acnxo.sdk.ylmf.open.exception.YlmfClientException;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfErrorCode;
import com.acanx.util.StringUtil;
import com.acanx.util.http.BaseHTTP;
import com.acanx.util.http.HRequest;
import com.acanx.util.http.HResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.http.HttpClient;
import java.util.Map;

/**
 * CommonApiClient
 *
 * @author CNXNC
 * @since 20260816
 */
public class YlmfHttpClient {
    private static final Logger logger = LoggerFactory.getLogger(YlmfHttpClient.class);


    public static String requestYlmf(String method, String url, Map<String, String> params, Map<String, String> headers, String body) {
        HRequest request = HRequest.builder()
                .httpVersion(HttpClient.Version.HTTP_2)
                .url(url)
                .params(params)
                .method(method)
                .headers(headers)
                .body(body)
                .connectTimeout(350000)
                .readTimeout(35000)
                .build();
        String bodyPrint = (StringUtil.isEmpty(body)) ? "Empty" : ((body.length() > 512)? body.substring(0, 512): body);
        String logMsg = String.format("%-8s %-6s %s %s %s", request.getHttpVersion(), method, url, bodyPrint.length(), bodyPrint);
        logger.debug(logMsg);
        try (HResponse response = BaseHTTP.getHttpResponse(request)) {
            int length = (StringUtil.isEmpty(response.getBody()) ? 0 : response.getBody().length());
            String logMsg2 = String.format("%-8s %-6s %s %s %s", request.getHttpVersion(), "RESP", url, response.getStatusCode(), length);
            logger.debug(logMsg2);
            String responseBodyString = response.getBody();
            if (!HResponseUtil.isSuccessStatus(response)) {
                int code = response.getStatusCode();
                logger.error("接口调用失败 {} StatusCode {}", url, code);
                logger.error("Response Body: {}", response.getBody());
                throw new YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED,
                        "call api failed with status code: " + code + ", detail: " + responseBodyString);
            } if (StringUtil.isBlank(response.getBody())) {
                int code = response.getStatusCode();
                logger.error("接口调用失败 {} StatusCode {} 响应体为空", url, code);
                throw new YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED,
                        "StatusCode " + code + ", 返回响应体为空  detail: " + responseBodyString);
            }{
                // 调用成功
                logger.info("HTTP {} {} OK", method, url);
                logger.info("StatusCode: {}", response.getStatusCode());
                // System.out.println("Body: "+ response.getBody());
            }
            return responseBodyString;
        } catch (YlmfClientException e) {
            // 已映射业务异常（30002）直接上抛，避免被下方兜底重复包装
            throw e;
        } catch (Exception e) {
            logger.error("API 调用失败", e);
            throw new YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED, "API调用失败", e);
        }
    }

}
