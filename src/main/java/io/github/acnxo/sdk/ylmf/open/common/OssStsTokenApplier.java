package io.github.acnxo.sdk.ylmf.open.common;

import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;
import io.github.acnxo.sdk.ylmf.oss.util.AliOssUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * OssStsTokenApplier
 *
 * <p>STS 临时凭证应用器（单一职责）：将 115 {@code /open/upload/get_token} 响应
 * （{@link OssUploadSTSTokenRo}）规整后写入 {@link UploadSessionContext}——
 * endpoint 去协议前缀（含内网端点切换）、region 推导、AK/SK/token/过期时间落位。
 * {@code NetDiskClient} 初始化与 {@code OssUploadFacade} 凭证刷新共用同一转换逻辑。</p>
 *
 * <p>历史沿革：原 {@code OSSAliBaseRestService} 的静态纯逻辑（getEndpoint/getRegion）
 * 按单一职责拆分归位至此（2026-08-28）。</p>
 *
 * @author CNXNC
 * @since 20260828
 */
public final class OssStsTokenApplier {

    private static final Logger logger = LoggerFactory.getLogger(OssStsTokenApplier.class);

    private OssStsTokenApplier() {
    }

    /**
     * 将 STS 响应应用到会话上下文（endpoint 规整 + region 推导 + 凭证 6 字段写入）。
     *
     * @param dto     115 STS 响应 Data（不得为 null）
     * @param session 目标会话上下文（不得为 null）
     */
    public static void applyTo(OssUploadSTSTokenRo dto, OssUploadRestIn session) {
        String endpoint = AliOssUtil.getEndpoint(dto.getEndpoint());
        String region = AliOssUtil.getRegion(endpoint);
        session.setEndpoint(endpoint);
        session.setRegion(region);
        session.setAccessKeyId(dto.getAccessKeyId());
        session.setAccessKeySecret(dto.getAccessKeySecret());
        session.setSecurityToken(dto.getSecurityToken());
        session.setExpiration(dto.getExpiration());
    }

    /**
     * 将 STS 响应应用到会话上下文（endpoint 规整 + region 推导 + 凭证 6 字段写入）。
     *
     * @param dto     115 STS 响应 Data（不得为 null）
     * @param session 目标会话上下文（不得为 null）
     */
    public static void applyTo(OssUploadSTSTokenRo dto, UploadSessionContext session) {
        String endpoint = AliOssUtil.getEndpoint(dto.getEndpoint());
        String region = AliOssUtil.getRegion(endpoint);
        session.setEndpoint(endpoint);
        session.setRegion(region);
        session.setAccessKeyId(dto.getAccessKeyId());
        session.setAccessKeySecret(dto.getAccessKeySecret());
        session.setSecurityToken(dto.getSecurityToken());
        session.setExpiration(dto.getExpiration());
    }

}
