//package io.github.acnxo.sdk.ylmf.open.util;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
///**
// * UploadUtil
// *
// * @author CNXNC
// * @since 20261213
// */
//@Deprecated
//public class UploadUtil {
//
//    private static final Logger logger = LoggerFactory.getLogger(UploadUtil.class);
//
//
//
//
//
////    // AliOssUtil.
////    public static @NonNull String getEndpoint(String ep) {
////        String endpoint = null;
////        if (ep.startsWith("http://")) {
////            endpoint = ep.substring(7);
////        } else if (ep.startsWith("https://")) {
////            endpoint = ep.substring(8);
////        }
////        // 设置接入点 支持阿里云OSS深圳节点内网端点传输
////        String enableInternalEndpointFlag = System.getenv("ENABLE_ENDPOINT_INTERNAL");
////        if (StringUtil.isNotBlank(enableInternalEndpointFlag) && "1".equals(enableInternalEndpointFlag)) {
////            if ("oss-cn-shenzhen.aliyuncs.com".equals(endpoint)) {
////                endpoint = "oss-cn-shenzhen-internal.aliyuncs.com";
////                logger.info("接入点从【oss-cn-shenzhen.aliyuncs.com】 替换为 【oss-cn-shenzhen-internal.aliyuncs.com】");
////            }
////        }
////        return endpoint;
////    }
//
////    // AliOssUtil.
////    /**
////     * region 推导：{@code oss-{region}.aliyuncs.com}（含 -internal）→ {@code {region}}
////     * （原 {@code OSSAliBaseRestService.getRegion} 逐字迁移）。
////     */
////    public static @NonNull String getRegion(String endpoint) {
////        String region = endpoint.replace("oss-", "")
////                .replace(".aliyuncs.com", "")
////                .replace("-internal", "");
////        return region;
////    }
//
//
////    public static boolean isMultipart(long fileSize) {
////        return MultipartSwitch.isEnabled() && fileSize >= MultipartSwitch.minSizeBytes();
////    }
//
////    /**
////     * 统一上传上下文 → 直传入参（{@link OssSingleDirectUploadServiceImpl#upload(OssUploadRestIn)} 消费）。
////     *
////     * <p>四个子对象按字段平移，null 子对象整体跳过（各子对象来源独立，允许缺省）：
////     * {@link UploadSessionContext} → 凭证与网络区（mode/endpoint/region/AK/SK/token/expiration），
////     * {@link OSSBucketContext} → 存储区（bucket/object/key），
////     * {@link PendingFileMeta} → 文件区，
////     * {@link CallbackMeta} → 115 回调区。</p>
////     *
////     * <p>{@code flagOverWrite} 在上下文中无对应字段（直传链路不覆盖同名对象），沿用默认 false。</p>
////     *
////     *
////     * @param session
////     * @param bucket
////     * @param file
////     * @param callback
////     * @return 直传入参
////     */
////    public static OssUploadRestIn convertOssUploadContextToUploadRestIn(UploadSessionContext session, OSSBucketContext bucket,
////                                                                        PendingFileMeta file, CallbackMeta callback) {
////
////        OssUploadRestIn in = new OssUploadRestIn();
////        if (session != null) {
////            logger.info("阿里云上传Endpoint:{}", session.getEndpoint());
////            in.setUploadMode(session.getUploadMode());
////            in.setEndpoint(session.getEndpoint());
////            in.setRegion(session.getRegion());
////            in.setAccessKeyId(session.getAccessKeyId());
////            in.setAccessKeySecret(session.getAccessKeySecret());
////            in.setSecurityToken(session.getSecurityToken());
////            in.setExpiration(session.getExpiration());
////        }
////        if (bucket != null) {
////            in.setBucket(bucket.getBucket());
////            in.setObject(bucket.getObject());
////            in.setKey(bucket.getKey());
////        }
////        if (file != null) {
////            in.setIdx(file.getIdx());
////            in.setFileName(file.getFileName());
////            in.setFilePath(file.getFilePath());
////            in.setFileId(file.getFileId());
////            in.setPreId(file.getPreId());
////            in.setFileSize(file.getFileSize());
////            in.setFileSha1(file.getFileSha1());
////            in.setFileSha1Prefix128K(file.getFileSha1Prefix128K());
////            in.setPickCode(file.getPickCode());
////            in.setFileType(file.getFileType());
////            in.setTopUpload(file.getTopUpload());
////            in.setSignKey(file.getSignKey());
////            in.setSignCheck(file.getSignCheck());
////            in.setSignVal(file.getSignVal());
////        }
////        if (callback != null) {
////            in.setCallback(callback.getCallback());
////            in.setCallbackVar(callback.getCallbackVar());
////        }
////        return in;
////    }
//}
