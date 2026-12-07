package io.github.acnxo.sdk.ylmf.open.util;

import com.acanx.util.StringUtil;
import com.acanx.util.http.HResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * HResponseUtil
 *
 * @author CNXNC
 * @since 20251226
 */
public class HResponseUtil {
    private static final Logger logger = LoggerFactory.getLogger(YlmfHttpClient.class);




    public static boolean isValidResponse(HResponse response) {
        return response.getStatusCode() == 200 && StringUtil.isNotBlank(response.getBody());
    }


    /**
     *   响应状态码 + 响应体 检查
     *
     * @param response
     * @return
     */
    public static boolean isBaseOK(HResponse response) {
        return response.getStatusCode() == 200 && StringUtil.isNotBlank(response.getBody());
    }


    public static boolean isSuccessStatus(HResponse response) {
        logger.info("HResponseUtil#isSuccessStatus():  StatusCode {}", response.getStatusCode());
        return response.getStatusCode() == 200 || response.getStatusCode() == 202 || response.getStatusCode() == 204 || response.getStatusCode() == 205 || response.getStatusCode() == 206;
    }


}
