package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * DeleteFilesRi
 *
 * 批量删除文件(夹)入参；fileIds 为需要删除的文件(夹)ID，多个以英文逗号隔开
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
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
}
