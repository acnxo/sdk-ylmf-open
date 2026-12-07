package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * UpdateFileRi
 *
 * 更新文件名或星标文件入参
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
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
}
