package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetQRCodeStatusRi
 *
 * 轮询获取二维码扫描状态入参
 *
 * @author CNXNC
 * @since 20261207
 */
public class GetQRCodeStatusRi {

    /** 二维码唯一标识 */
    private String uid;

    /** 请求时间戳（秒） */
    private String time;

    /** 签名 */
    private String sign;

    public GetQRCodeStatusRi() {
    }

    public GetQRCodeStatusRi(String uid, String time, String sign) {
        this.uid = uid;
        this.time = time;
        this.sign = sign;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    @Override
    public String toString() {
        return "GetQRCodeStatusRi(uid=" + uid
                + ", time=" + time
                + ", sign=" + sign
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetQRCodeStatusRi)) {
            return false;
        }
        GetQRCodeStatusRi other = (GetQRCodeStatusRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.uid, other.uid)
                && Objects.equals(this.time, other.time)
                && Objects.equals(this.sign, other.sign);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetQRCodeStatusRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.uid,
                this.time,
                this.sign);
    }
}
