package io.github.acnxo.sdk.ylmf.open.model;

/**
 * YlmfResponse
 *
 * @author CNXNC
 * @since 20251029
 */
public class YlmfResponse<T> {

    private Boolean state;

    private Integer code;

    private String message;

    private T data;


    public YlmfResponse() {
    }

    public YlmfResponse(T data) {
        this.data = data;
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