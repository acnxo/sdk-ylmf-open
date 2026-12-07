package io.github.cnxnc.sdk.ylmf.util;

import io.github.cnxnc.sdk.ylmf.model.ProApiDirectoryResponse;

/**
 * ProApiDirResponseUtil
 *
 * @author CNXNC
 * @since 20261127
 */
public class ProApiDirResponseUtil {

    /**
     *   响应体检查
     * @param response
     * @return
     */
    public static boolean isOK(ProApiDirectoryResponse<?> response) {
        return response.getState() && response.getCode() <= 1;
    }
}
