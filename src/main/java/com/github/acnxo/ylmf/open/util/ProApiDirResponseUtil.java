package com.github.acnxo.ylmf.open.util;

import com.github.acnxo.ylmf.open.model.ProApiDirectoryResponse;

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
