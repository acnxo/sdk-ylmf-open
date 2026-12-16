package io.github.acnxo.sdk.ylmf.open.util;

import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;

/**
 * ProApiResponseUtil
 *
 * @author CNXNC
 * @since 20260716
 */
public class ProApiResponseUtil {

    private ProApiResponseUtil() {
    }

//    public static boolean isOK(HResponse resp, ProApiResponse<?> response) {
//        return HResponseUtil.isBaseOK(resp) && isOKResponseBody(response);
//    }

    /**
     *   响应体检查
     * @param response
     * @return
     */
    public static boolean isOKResponseBody(ProApiResponse<?> response) {
        return response.getState() && response.getCode() <= 1;
    }

//    /**
//     *   响应状态码 + 响应体 检查
//     *
//     * @param response
//     * @return
//     */
//    @Deprecated
//    public static boolean isOKHResponse(HResponse response) {
//        return response.getStatusCode() == 200 && StringUtil.isNotBlank(response.getBody());
//    }


    /**
     *   响应体检查
     * @param response
     * @return
     */
    public static boolean isOKProApiResponse(ProApiResponse<?> response) {
        return response.getState() && response.getCode() <= 1;
    }




    public static boolean isSuccessResponse(ProApiResponse<?> ylmfRestResponse) {
        return null != ylmfRestResponse && Boolean.TRUE.equals(ylmfRestResponse.getState()) && "成功".equals(ylmfRestResponse.getMessage());
    }



}
