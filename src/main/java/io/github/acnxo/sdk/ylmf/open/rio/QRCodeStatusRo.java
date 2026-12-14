package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * QRCodeStatusRo
 *
 * @author CNXNC
 * @since 20261127
 */
public class QRCodeStatusRo {

    private String msg;

    private String status;

    private String version;

    public QRCodeStatusRo() {
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "QRCodeStatusRo(msg=" + msg
                + ", status=" + status
                + ", version=" + version
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QRCodeStatusRo)) {
            return false;
        }
        QRCodeStatusRo other = (QRCodeStatusRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.msg, other.msg)
                && Objects.equals(this.status, other.status)
                && Objects.equals(this.version, other.version);
    }

    protected boolean canEqual(Object other) {
        return other instanceof QRCodeStatusRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.msg,
                this.status,
                this.version);
    }
}
