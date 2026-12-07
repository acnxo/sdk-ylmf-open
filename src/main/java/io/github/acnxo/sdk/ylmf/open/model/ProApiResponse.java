package io.github.acnxo.sdk.ylmf.open.model;

/**
 * ProApiResponse
 *
 * @author CNXNC
 * @since 20251029
 */
public class ProApiResponse<T> {

    private Boolean state;

    private Integer code;

    private String message;

    private T data;


    public ProApiResponse() {
    }

    public ProApiResponse(T data) {
        this.data = data;
    }

    /**
     * 成功响应工厂（上传链路约定：state=true / code=0）。
     *
     * @param data    响应数据
     * @param message 成功描述（如 "OK" / "秒传成功"）
     * @return 成功响应
     */
    public static <T> ProApiResponse<T> success(T data, String message) {
        ProApiResponse<T> resp = new ProApiResponse<>(data);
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




}
