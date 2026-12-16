package io.github.acnxo.sdk.ylmf.open.rio;

import java.util.Objects;

/**
 * DeleteFilesRi
 *
 * 批量删除文件(夹)入参；fileIds 为需要删除的文件(夹)ID，多个以英文逗号隔开
 *
 * @author CNXNC
 * @since 20260822
 */
public class DeleteFilesRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 需要删除的文件(夹)ID，多个以英文逗号隔开 */
    private String fileIds;

    /** 删除的文件(夹)ID所在的父目录ID */
    private String parentId;

    public DeleteFilesRi() {
    }

    public DeleteFilesRi(String accessToken, String fileIds, String parentId) {
        this.accessToken = accessToken;
        this.fileIds = fileIds;
        this.parentId = parentId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getFileIds() {
        return fileIds;
    }

    public void setFileIds(String fileIds) {
        this.fileIds = fileIds;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    @Override
    public String toString() {
        return "DeleteFilesRi(accessToken=" + accessToken
                + ", fileIds=" + fileIds
                + ", parentId=" + parentId
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DeleteFilesRi)) {
            return false;
        }
        DeleteFilesRi other = (DeleteFilesRi) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.fileIds, other.fileIds)
                && Objects.equals(this.parentId, other.parentId);
    }

    protected boolean canEqual(Object other) {
        return other instanceof DeleteFilesRi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.accessToken,
                this.fileIds,
                this.parentId);
    }
}
