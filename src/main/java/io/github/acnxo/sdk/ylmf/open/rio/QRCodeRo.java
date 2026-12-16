package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * QRCodeRo
 *
 * @author CNXNC
 * @since 20261127
 */
public class QRCodeRo {
    /**
     * 设备码UID
     */
    private String uid;

    /**
     * 二维码URL
     */
    private String qrCode;

    /**
     * 时间戳
     */
    private String time;

    /**
     * 签名
     */
    private String sign;

    public QRCodeRo() {
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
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
        return "QRCodeRo(uid=" + uid
                + ", qrCode=" + qrCode
                + ", time=" + time
                + ", sign=" + sign
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QRCodeRo)) {
            return false;
        }
        QRCodeRo other = (QRCodeRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.uid, other.uid)
                && Objects.equals(this.qrCode, other.qrCode)
                && Objects.equals(this.time, other.time)
                && Objects.equals(this.sign, other.sign);
    }

    protected boolean canEqual(Object other) {
        return other instanceof QRCodeRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.uid,
                this.qrCode,
                this.time,
                this.sign);
    }
}
