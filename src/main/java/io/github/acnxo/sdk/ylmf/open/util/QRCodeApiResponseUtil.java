package io.github.acnxo.sdk.ylmf.open.util;

import com.acanx.c.Const;
import io.github.acnxo.sdk.ylmf.open.model.QRCodeApiResponse;

/**
 * QRCodeApiResponseUtil
 *
 * @author CNXNC
 * @since 20261127
 */
public class QRCodeApiResponseUtil {

    public static boolean isOK(QRCodeApiResponse<?> ylmfRestResponse) {
        return null != ylmfRestResponse && (Const.INT_1.equals(ylmfRestResponse.getState())  || Const.INT_2.equals(ylmfRestResponse.getState()));
    }


}
