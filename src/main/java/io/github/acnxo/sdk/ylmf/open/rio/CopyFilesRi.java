package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * CopyFilesRi
 *
 * 批量复制文件入参；fileId 为所复制的文件(夹)ID，多个以英文逗号隔开
 *
 * @author CNXNC
 * @since 20260822
 */
public class CopyFilesRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 目标目录，即所需移动到的目录 */
    private String pid;

    /** 所复制的文件和目录ID，多个以英文逗号隔开 */
    private String fileId;

    /** 复制的文件在目标目录是否允许重复，默认 0；0：可以；1：不可以 */
    private String nodupli;

    public CopyFilesRi() {
    }

    public CopyFilesRi(String accessToken, String pid, String fileId, String nodupli) {
        this.accessToken = accessToken;
        this.pid = pid;
        this.fileId = fileId;
        this.nodupli = nodupli;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getNodupli() {
        return nodupli;
    }

    public void setNodupli(String nodupli) {
        this.nodupli = nodupli;
    }

    @Override
    public String toString() {
        return "CopyFilesRi(accessToken=" + accessToken
                + ", pid=" + pid
                + ", fileId=" + fileId
                + ", nodupli=" + nodupli
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CopyFilesRi)) {
            return false;
        }
        CopyFilesRi other = (CopyFilesRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.pid, other.pid)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.nodupli, other.nodupli);
    }

    protected boolean canEqual(Object other) {
        return other instanceof CopyFilesRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.pid,
                this.fileId,
                this.nodupli);
    }
}
