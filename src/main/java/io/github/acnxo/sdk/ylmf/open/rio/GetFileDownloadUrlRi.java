package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetFileDownloadUrlRi
 *
 * 根据文件提取码取文件下载地址入参
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class GetFileDownloadUrlRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    /** 文件提取码 */
    private String pickCode;

    public GetFileDownloadUrlRi() {
    }

    public GetFileDownloadUrlRi(String accessToken, String pickCode) {
        this.accessToken = accessToken;
        this.pickCode = pickCode;
    }
}
