package io.github.acnxo.sdk.ylmf.open.service;

import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.GetUserInfoRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetUserInfoRo;

/**
 * UserBaseRestService   用户相关基础接口
 *
 * <p>实现类：{@link io.github.acnxo.sdk.ylmf.open.service.impl.UserBaseRestServiceImpl}</p>
 * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open">115OpenAPI</a></p>
 *
 * @author CNXNC
 * @since 20260821
 */
public interface UserBaseRestService {

    /**
     * 获取用户空间和vip信息
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UserBaseRestService.getUserInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ot1litggzxa1czww">用户信息</a></p>
     *
     * @param input 入参
     * @return 用户空间和vip信息
     */
    ProApiResponse<GetUserInfoRo> getUserInfo(GetUserInfoRi input);

}
