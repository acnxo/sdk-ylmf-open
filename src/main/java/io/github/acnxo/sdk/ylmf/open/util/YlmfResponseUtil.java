package io.github.acnxo.sdk.ylmf.open.util;

import io.github.acnxo.sdk.ylmf.open.model.YlmfResponse;
import com.acanx.util.StringUtil;
import com.acanx.util.http.HResponse;

/**
 * YlmfResponseUtil
 *
 * @author CNXNC
 * @since 20260716
 */
public class YlmfResponseUtil {

    public static boolean isOK(HResponse resp, YlmfResponse<?> response) {
        return isOKResponse(resp) && isOKResponseBody(response);
    }

    /**
     *   响应体检查
     * @param response
     * @return
     */
    public static boolean isOKResponseBody(YlmfResponse<?> response) {
        return response.getState() && response.getCode() <= 1;
    }

    /**
     *   响应状态码 + 响应体 检查
     *
     * @param response
     * @return
     */
    public static boolean isOKResponse(HResponse response) {
        return response.getStatusCode() == 200 && StringUtil.isNotBlank(response.getBody());
    }
}