package io.github.acnxo.sdk.ylmf.open.model;

/**
 * PassportApiResponse
 *
 * @author CNXNC
 * @since 20260822
 */
public class PassportApiResponse<T> {


    /**
     * 0.失败；1.成功
     */
    private Integer state;

    private Integer code;

    private String message;

    private T data;


    public PassportApiResponse() {
    }

    public PassportApiResponse(T data) {
        this.data = data;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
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

    public boolean isOK() {
        return  (null != this) && this.state == 1;
    }
}
