package io.github.acnxo.sdk.ylmf.open.spi;

import io.github.acnxo.sdk.ylmf.open.model.YlmfToken;
import io.github.acnxo.sdk.ylmf.open.model.YlmfTokenRequest;

import java.util.Map;

/**
 * YlmfTokenProvider
 *
 * @author CNXNC
 * @since 20261210
 */
public interface OpenTokenProvider {
    /** 可选的初始化方法，用于接收配置。 */
    default void init(Map<String, String> config) {
        // 默认空实现，实现类可按需覆盖
    }

    /**
     * 核心方法：获取 115 访问令牌 。
     * @param request 封装了本次申请所需的参数
     * @return 包含 AK、SK、SecurityToken 和过期时间的凭证对象
     */
    YlmfToken getToken(YlmfTokenRequest request) throws RuntimeException;



}
