package io.github.acnxo.sdk.ylmf.open.context;

import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import com.acanx.util.StringUtil;
import org.jspecify.annotations.NonNull;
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
     * @param session 目标会话上下文（不得为 null）
     * @param dto     115 STS 响应 Data（不得为 null）
     */
    public static void applyTo(UploadSessionContext session, OssUploadSTSTokenRo dto) {
        String endpoint = getEndpoint(dto.getEndpoint());
        String region = getRegion(endpoint);
        session.setEndpoint(endpoint);
        session.setRegion(region);
        session.setAccessKeyId(dto.getAccessKeyId());
        session.setAccessKeySecret(dto.getAccessKeySecret());
        session.setSecurityToken(dto.getSecurityToken());
        session.setExpiration(dto.getExpiration());
    }

    /**
     * endpoint 规整：去 http(s):// 前缀，支持环境变量 {@code ENABLE_ENDPOINT_INTERNAL}=1
     * 时切换阿里云 OSS 深圳节点内网端点（原 {@code OSSAliBaseRestService.getEndpoint} 逐字迁移）。
     */
    private static @NonNull String getEndpoint(String ep) {
        String endpoint = null;
        if (ep.startsWith("http://")) {
            endpoint = ep.substring(7);
        } else if (ep.startsWith("https://")) {
            endpoint = ep.substring(8);
        }
        // 设置接入点 支持阿里云OSS深圳节点内网端点传输
        String enableInternalEndpointFlag = System.getenv("ENABLE_ENDPOINT_INTERNAL");
        if (StringUtil.isNotBlank(enableInternalEndpointFlag) && "1".equals(enableInternalEndpointFlag)) {
            if ("oss-cn-shenzhen.aliyuncs.com".equals(endpoint)) {
                endpoint = "oss-cn-shenzhen-internal.aliyuncs.com";
                logger.info("接入点从【oss-cn-shenzhen.aliyuncs.com】 替换为 【oss-cn-shenzhen-internal.aliyuncs.com】");
            }
        }
        return endpoint;
    }

    /**
     * region 推导：{@code oss-{region}.aliyuncs.com}（含 -internal）→ {@code {region}}
     * （原 {@code OSSAliBaseRestService.getRegion} 逐字迁移）。
     */
    private static @NonNull String getRegion(String endpoint) {
        String region = endpoint.replace("oss-", "")
                .replace(".aliyuncs.com", "")
                .replace("-internal", "");
        return region;
    }
}
