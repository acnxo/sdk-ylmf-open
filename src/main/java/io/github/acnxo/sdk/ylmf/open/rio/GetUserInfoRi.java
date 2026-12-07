package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetUserInfoRi
 *
 * 获取用户空间和vip信息入参
 *
 * @author CNXNC
 * @since 20260822
 */
@Data
public class GetUserInfoRi {

    /** 115 开放平台 access_token */
    private String accessToken;

    public GetUserInfoRi() {
    }



    public GetUserInfoRi(String accessToken) {
        this.accessToken = accessToken;
    }
}
