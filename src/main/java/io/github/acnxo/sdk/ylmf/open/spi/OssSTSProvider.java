package io.github.acnxo.sdk.ylmf.open.spi;

import io.github.acnxo.sdk.ylmf.open.model.STSCredentials;
import io.github.acnxo.sdk.ylmf.open.model.STSTokenRequest;

import java.util.Map;

/**
 * OssSTSProvider
 *
 * <p>OSS 临时凭证的提供方 SPI：由调用方实现并注入，用于从自有 STS 服务换取
 * 阿里云对象存储的 AK/SK 与 SecurityToken。</p>
 *
 * @author CNXNC
 * @since 20261213
 */
public interface OssSTSProvider {

    /** 可选的初始化方法，用于接收配置。 */
    default void init(Map<String, String> config) {
        // 默认空实现，实现类可按需覆盖
    }
    /**
     * 核心方法：获取 阿里云对象存储的 STS 临时凭证。
     * @param request 封装了本次申请所需的参数
     * @return 包含 AK、SK、SecurityToken 和过期时间的凭证对象
     */
    STSCredentials getToken(STSTokenRequest request) throws RuntimeException;



}
