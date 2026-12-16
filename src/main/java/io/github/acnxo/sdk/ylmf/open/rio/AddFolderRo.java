package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * AddFolderRo
 *
 * 新建文件夹 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
public class AddFolderRo {

    /** 新建的文件夹名称 */
    @JsonProperty("file_name")
    private String fileName;

    /** 新建的文件夹ID */
    @JsonProperty("file_id")
    private String fileId;

    public AddFolderRo() {
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    @Override
    public String toString() {
        return "AddFolderRo(fileName=" + fileName
                + ", fileId=" + fileId
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AddFolderRo)) {
            return false;
        }
        AddFolderRo other = (AddFolderRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.fileId, other.fileId);
    }

    protected boolean canEqual(Object other) {
        return other instanceof AddFolderRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.fileName,
                this.fileId);
    }
}
