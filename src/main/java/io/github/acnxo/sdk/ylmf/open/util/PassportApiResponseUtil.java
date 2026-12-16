package io.github.acnxo.sdk.ylmf.open.util;

import com.acanx.c.Const;
import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;

/**
 * YResponseUtil
 *
 * @author CNXNC
 * @since 20260822
 */
public class PassportApiResponseUtil {

    public static boolean isSuccessResponse(PassportApiResponse<?> ylmfRestResponse) {
        return null != ylmfRestResponse && Const.INT_0.equals(ylmfRestResponse.getState()) && "成功".equals(ylmfRestResponse.getMessage());
    }

    public static boolean isOK(PassportApiResponse<?> ylmfRestResponse) {
        return null != ylmfRestResponse && Const.INT_1.equals(ylmfRestResponse.getState()) && "成功".equals(ylmfRestResponse.getMessage());
    }


}
