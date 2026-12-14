package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * AddFolderRi
 *
 * 新建文件夹入参
 *
 * @author CNXNC
 * @since 20260822
 */
public class AddFolderRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 新建文件夹所在的父目录ID (根目录的ID为 0) */
    private String pid;

    /** 新建文件夹名称，限制 255 个字符 */
    private String fileName;

    public AddFolderRi() {
    }

    public AddFolderRi(String accessToken, String pid, String fileName) {
        this.accessToken = accessToken;
        this.pid = pid;
        this.fileName = fileName;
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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String toString() {
        return "AddFolderRi(accessToken=" + accessToken
                + ", pid=" + pid
                + ", fileName=" + fileName
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AddFolderRi)) {
            return false;
        }
        AddFolderRi other = (AddFolderRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.pid, other.pid)
                && Objects.equals(this.fileName, other.fileName);
    }

    protected boolean canEqual(Object other) {
        return other instanceof AddFolderRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.pid,
                this.fileName);
    }
}
