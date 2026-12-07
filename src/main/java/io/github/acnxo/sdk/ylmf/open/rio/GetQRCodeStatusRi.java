package io.github.acnxo.sdk.ylmf.open.rio;

import lombok.Data;

/**
 * GetQRCodeStatusRi
 *
 * 轮询获取二维码扫描状态入参
 *
 * @author CNXNC
 * @since 20261207
 */
@Data
public class GetQRCodeStatusRi {

    /** 二维码唯一标识 */
    private String uid;

    /** 请求时间戳（秒） */
    private String time;

    /** 签名 */
    private String sign;

    public GetQRCodeStatusRi() {
    }

    public GetQRCodeStatusRi(String uid, String time, String sign) {
        this.uid = uid;
        this.time = time;
        this.sign = sign;
    }
}
