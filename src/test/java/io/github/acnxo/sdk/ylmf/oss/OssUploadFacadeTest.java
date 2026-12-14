package io.github.acnxo.sdk.ylmf.oss;

import io.github.acnxo.sdk.ylmf.open.context.OSSBucketContext;
import io.github.acnxo.sdk.ylmf.open.context.UploadSessionContext;
import io.github.acnxo.sdk.ylmf.open.dto.PendingFileMeta;
import io.github.acnxo.sdk.ylmf.open.mapper.YlmfObjectMapper;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.UploadLocalFileRo;
import io.github.acnxo.sdk.ylmf.oss.model.OssUploadRestIn;
import io.github.acnxo.sdk.ylmf.oss.service.OssUploadService;
import io.github.acnxo.sdk.ylmf.oss.service.impl.OssMultipartUploadServiceImpl;
import io.github.acnxo.sdk.ylmf.oss.service.impl.OssSingleDirectUploadServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * OssUploadFacade 上传分发逻辑测试。
 *
 * <p>核心回归：分片开关默认关闭时，上传必须走现有 HTTP 直传路径，分片路径不被触发
 * （不影响现有代码执行，回退机制 L1/L2 的前提）。</p>
 */
class OssUploadFacadeTest {

    /**
     * 默认开关关闭：分片路径不被触发，走现有直传。
     *
     * <p>用匿名子类覆写两个实现的 upload() 拦截调用——fake 直传记录调用并返回结果，
     * fake 分片被调用即断言失败。测试不发起任何真实网络请求。</p>
     */
    @Test
    void defaultSwitchDisablesMultipartAndRoutesToHttp() {
        AtomicBoolean httpCalled = new AtomicBoolean(false);
        OssUploadService fakeHttp = new OssSingleDirectUploadServiceImpl(null) {
            @Override
            public ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn ctx) {
                httpCalled.set(true);
                return ProApiResponse.success(new UploadLocalFileRo(), "OK");
            }
        };
        OssUploadService fakeMultipart = new OssMultipartUploadServiceImpl() {
            @Override
            public ProApiResponse<UploadLocalFileRo> upload(OssUploadRestIn ctx) {
                fail("分片路径不应被调用（开关默认关闭）");
                return null;
            }
        };

        OssUploadFacade facade = new OssUploadFacade(fakeHttp, fakeMultipart);
        ProApiResponse<UploadLocalFileRo> result = facade.upload(minimalContext());

        assertTrue(httpCalled.get(), "应走 HTTP 直传路径");
        assertNotNull(result, "直传结果正常返回");
    }

    /**
     * 最小上传上下文：session 与 file 非空（facade.upload 分发判断读取 fileSize，
     * ensureFreshCredential 读 session.expiration）；fake 实现不消费其余字段。
     */
    private static OssUploadRestIn minimalContext() {
        UploadSessionContext session = new UploadSessionContext();
        PendingFileMeta file = new PendingFileMeta();
        file.setFileSize(1L);
        file.setFilePath("fake");
        return YlmfObjectMapper.convertOssUploadContextToUploadRestIn(session, new OSSBucketContext(), file, null);
    }
}
