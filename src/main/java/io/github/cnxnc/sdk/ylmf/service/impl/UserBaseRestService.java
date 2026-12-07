package io.github.cnxnc.sdk.ylmf.service.impl;

import com.acanx.c.HTTPConst;
import io.github.cnxnc.sdk.ylmf.c.YlmfEndpoint;
import io.github.cnxnc.sdk.ylmf.model.ProApiResponse;
import io.github.cnxnc.sdk.ylmf.rio.GetUserInfoRi;
import io.github.cnxnc.sdk.ylmf.rio.GetUserInfoRo;
import io.github.cnxnc.sdk.ylmf.util.SerializationUtil;
import io.github.cnxnc.sdk.ylmf.util.YlmfHttpClient;
import tools.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * UserBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public class UserBaseRestService {
    private static final Logger logger = LoggerFactory.getLogger(UserBaseRestService.class);

    /**
     * 获取用户空间和vip信息
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UserBaseRestService.getUserInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ot1litggzxa1czww">用户信息</a></p>
     *
     * @param input 入参
     * @return 用户空间和vip信息
     */
    public ProApiResponse<GetUserInfoRo> getUserInfo(GetUserInfoRi input) {
        TypeReference<ProApiResponse<GetUserInfoRo>> typeRef = new TypeReference<ProApiResponse<GetUserInfoRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> params = new HashMap<>();
        String body = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_OPEN_USER_INFO, params, headers, null);
        return SerializationUtil.deserialize(body, typeRef.getType());
    }

}
