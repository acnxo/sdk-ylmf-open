package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * AddFolderRi
 *
 * 新建文件夹入参
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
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
}
