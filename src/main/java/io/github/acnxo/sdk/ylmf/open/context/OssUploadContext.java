package io.github.acnxo.sdk.ylmf.open.context;

import io.github.acnxo.sdk.ylmf.open.dto.CallbackMeta;
import io.github.acnxo.sdk.ylmf.open.dto.PendingFileMeta;

/**
 * OssUploadContext
 *
 * <p>统一入参契约（TECH-PLAN-001 P1-T02）：SDK 与 HTTP 双实现共享的<b>同一份</b>上传上下文，
 * 复用既有传输对象，两侧实现从同一上下文组装各自请求，保证 L1/L6 一致性可测。</p>
 *
 * @author CNXNC
 * @since 20260823
 * @deprecated 上传上下文契约将随 OSS 上传通道重构一并调整，当前保留用于平滑过渡，
 *             后续版本删除；新增调用请勿再依赖本类。
 */
@Deprecated(since = "0.0.6", forRemoval = true)
public class OssUploadContext {

    /** STS 会话凭证（endpoint/region/AK/SK/token/expiration） */
    private final UploadSessionContext session;

    /** OSS 存储桶级上下文（bucket/object/key） */
    private final OSSBucketContext bucket;

    /** 待上传文件元数据（本地路径/大小/SHA-1） */
    private final PendingFileMeta file;

    /** 115 回调元数据（callback / callback_var） */
    private final CallbackMeta callback;

    public OssUploadContext(UploadSessionContext session, OSSBucketContext bucket,
                            PendingFileMeta file, CallbackMeta callback) {
        this.session = session;
        this.bucket = bucket;
        this.file = file;
        this.callback = callback;
    }

    public UploadSessionContext getSession() {
        return session;
    }

    public OSSBucketContext getBucket() {
        return bucket;
    }

    public PendingFileMeta getFile() {
        return file;
    }

    public CallbackMeta getCallback() {
        return callback;
    }

    @Override
    public String toString() {
        return "OssUploadContext{" +
                "bucket=" + (bucket == null ? null : bucket.getBucket()) +
                ", object=" + (bucket == null ? null : bucket.getObject()) +
                ", file=" + (file == null ? null : file.getFilePath()) +
                '}';
    }
}
