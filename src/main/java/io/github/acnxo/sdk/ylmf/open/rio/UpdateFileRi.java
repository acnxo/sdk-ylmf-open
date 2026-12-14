package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * UpdateFileRi
 *
 * 更新文件名或星标文件入参
 *
 * @author CNXNC
 * @since 20260822
 */
public class UpdateFileRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 需要更改名字的文件(夹)ID */
    private String fileId;

    /** 新的文件(夹)名字(文件夹名称限制 255 字节) */
    private String fileName;

    /** 是否星标；1：星标；0：取消星标 */
    private String star;

    public UpdateFileRi() {
    }

    public UpdateFileRi(String accessToken, String fileId, String fileName, String star) {
        this.accessToken = accessToken;
        this.fileId = fileId;
        this.fileName = fileName;
        this.star = star;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStar() {
        return star;
    }

    public void setStar(String star) {
        this.star = star;
    }

    @Override
    public String toString() {
        return "UpdateFileRi(accessToken=" + accessToken
                + ", fileId=" + fileId
                + ", fileName=" + fileName
                + ", star=" + star
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateFileRi)) {
            return false;
        }
        UpdateFileRi other = (UpdateFileRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.star, other.star);
    }

    protected boolean canEqual(Object other) {
        return other instanceof UpdateFileRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.fileId,
                this.fileName,
                this.star);
    }
}
