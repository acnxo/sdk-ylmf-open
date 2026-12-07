package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * CopyFilesRi
 *
 * 批量复制文件入参；fileId 为所复制的文件(夹)ID，多个以英文逗号隔开
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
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
}
