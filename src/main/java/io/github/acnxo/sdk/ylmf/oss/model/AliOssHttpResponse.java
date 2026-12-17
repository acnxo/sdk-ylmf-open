package io.github.acnxo.sdk.ylmf.oss.model;

import java.util.List;
import java.util.Map;

/**
 * AliOSSHttpResponse
 *
 * @author CNXNC
 * @since 20261208
 */
public class AliOssHttpResponse {

    private Integer statusCode;
    private  Map<String, String> header;
    private  Map<String, List<String>> headers;

    private String body;

    public static AliOssHttpResponse of(Integer statusCode, Map<String, String> header, String body) {
        AliOssHttpResponse response = new AliOssHttpResponse(statusCode, null, body);
        response.setHeader(header);
//        this.statusCode = statusCode;
//        this.header = header;
//        this.body = body;
        return response;
    }

    public AliOssHttpResponse(Integer statusCode, Map<String, List<String>> headers, String body) {
        this.statusCode = statusCode;
        this.headers = headers;
        this.body = body;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }

    public static boolean isError(AliOssHttpResponse response) {
        return response.statusCode >= 300;
    }

    public static boolean isSuccess(AliOssHttpResponse response) {
        return (response.statusCode >= 200 &&  response.statusCode < 300);
    }

    public static boolean hasData(AliOssHttpResponse response) {
        String responseBody = response.getBody();
        return (responseBody != null && !responseBody.isEmpty());
    }

    public Map<String, String> getHeader() {
        return header;
    }

    public void setHeader(Map<String, String> header) {
        this.header = header;
    }
}
