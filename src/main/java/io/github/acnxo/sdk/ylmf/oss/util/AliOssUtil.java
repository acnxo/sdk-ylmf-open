package io.github.acnxo.sdk.ylmf.oss.util;

import com.acanx.util.StringUtil;
import io.github.acnxo.sdk.ylmf.open.common.OssStsTokenApplier;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * AliOssUtil
 *
 * @author CNXNC
 * @since 20261213
 */
public class AliOssUtil {
    private static final Logger logger = LoggerFactory.getLogger(AliOssUtil.class);

    /**
     * endpoint 规整：去 http(s):// 前缀，支持环境变量 {@code ENABLE_ENDPOINT_INTERNAL}=1
     * 时切换阿里云 OSS 深圳节点内网端点（原 {@code OSSAliBaseRestService.getEndpoint} 逐字迁移）。
     */
    public static @NonNull String getEndpoint(String ep) {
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
    public static @NonNull String getRegion(String endpoint) {
        String region = endpoint.replace("oss-", "")
                .replace(".aliyuncs.com", "")
                .replace("-internal", "");
        return region;
    }


}
