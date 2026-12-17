package io.github.acnxo.sdk.ylmf.oss.model;

import java.util.Map;

/**
 * AliOSSResponse
 *
 * @author CNXNC
 * @since 20261208
 */
public class AliOssApiResponse<T> {
    private Integer _statusCode;
    private Map<String, String> _header;
//    private Map<String, String> _headers;

    private Boolean state;

    private Integer code;

    private String message;

    private T data;


    public AliOssApiResponse() {
    }

    public AliOssApiResponse(T data) {
        this.data = data;
    }

    /**
     * 成功响应工厂（上传链路约定：state=true / code=0）。
     *
     * @param data    响应数据
     * @param message 成功描述（如 "OK" / "秒传成功"）
     * @return 成功响应
     */
    public static <T> AliOssApiResponse<T> success(T data, String message) {
        AliOssApiResponse<T> resp = new AliOssApiResponse<>(data);
        resp.setState(Boolean.TRUE);
        resp.setCode(0);
        resp.setMessage(message);
        return resp;
    }



    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Integer getStatusCode() {
        return _statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this._statusCode = statusCode;
    }

    public void setHeader(Map<String, String> _headers) {
        this._header = _headers;
    }


    public Map<String, String> getHeader() {
        return _header;
    }

    public  static  boolean  isOK(AliOssApiResponse<?> resp){
        return (null != resp && null != resp.getData());
    }

}
