package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetFileInfoRi
 *
 * 获取文件(夹)详情入参；fileId 与 path 需必传一个
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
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
}
