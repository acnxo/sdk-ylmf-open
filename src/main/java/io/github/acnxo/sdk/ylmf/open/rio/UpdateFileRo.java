package io.github.acnxo.sdk.ylmf.open.rio;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * UpdateFileRo
 *
 * 更新文件名或星标文件 响应数据
 *
 * @author CNXNC
 * @since 20260822
 */
public class UpdateFileRo {

    /** 新的文件(夹)名字 */
    @JsonProperty("file_name")
    private String fileName;

    /** 文件星标状态 */
    private String star;

    public UpdateFileRo() {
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
        return "UpdateFileRo(fileName=" + fileName
                + ", star=" + star
                + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateFileRo)) {
            return false;
        }
        UpdateFileRo other = (UpdateFileRo) o;
        if (!other.canEqual(this)) {
            return false;
        }
        return Objects.equals(this.fileName, other.fileName)
                && Objects.equals(this.star, other.star);
    }

    protected boolean canEqual(Object other) {
        return other instanceof UpdateFileRo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.fileName,
                this.star);
    }
}
