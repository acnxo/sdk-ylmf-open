package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * GetFileInfoRi
 *
 * 获取文件(夹)详情入参；fileId 与 path 需必传一个
 *
 * @author CNXNC
 * @since 20260822
 */
public class GetFileInfoRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 文件(夹)ID。和 path 需必传一个 */
    private String fileId;

    /** 文件路径；分隔符支持 / > 两种符号，最前面需分隔符开头。和 file_id 需必传一个 */
    private String path;

    public GetFileInfoRi() {
    }

    public GetFileInfoRi(String accessToken, String fileId, String path) {
        this.accessToken = accessToken;
        this.fileId = fileId;
        this.path = path;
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

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public String toString() {
        return "GetFileInfoRi(accessToken=" + accessToken
                + ", fileId=" + fileId
                + ", path=" + path
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GetFileInfoRi)) {
            return false;
        }
        GetFileInfoRi other = (GetFileInfoRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.fileId, other.fileId)
                && Objects.equals(this.path, other.path);
    }

    protected boolean canEqual(Object other) {
        return other instanceof GetFileInfoRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.fileId,
                this.path);
    }
}
