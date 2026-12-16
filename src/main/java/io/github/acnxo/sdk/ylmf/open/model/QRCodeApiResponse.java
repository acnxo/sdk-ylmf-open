package io.github.acnxo.sdk.ylmf.open.model;

/**
 * PassportApiResponse  <a href="https://www.yuque.com/115yun/open/shtpzfhewv5nag11">轮询二维码状态</a>
 *
 * @author CNXNC
 * @since 20260822
 */
public class QRCodeApiResponse<T> {


    /**
     *         0.二维码无效，结束轮询；
     *         1.继续轮询；
     */
    private Integer state;

    private Integer code;

    private String message;

    private T data;


    public QRCodeApiResponse() {
    }

    public QRCodeApiResponse(T data) {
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
