package io.github.acnxo.sdk.ylmf.open.service;

import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.GetOSSUploadSTSTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRi;
import io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRo;
import io.github.acnxo.sdk.ylmf.open.rio.ResumeUploadRi;

/**
 * UploadBaseRestService   上传相关基础接口
 *
 * <p>实现类：{@link io.github.acnxo.sdk.ylmf.open.service.impl.UploadBaseRestServiceImpl}</p>
 * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open">115OpenAPI</a></p>
 *
 * @author CNXNC
 * @since 20260821
 */
public interface UploadBaseRestService {

    /**
     * 获取上传文件到AliYunOSS的token参数
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UploadBaseRestService.getOSSUploadSTSToken.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kzacvzl0g7aiyyn4">获取上传凭证</a>（{@code Docs/OpenAPI/115Open/UploadGetToken.md}）</p>
     *
     * @param input token
     * @return token参数
     */
    ProApiResponse<OssUploadSTSTokenRo> getOSSUploadSTSToken(GetOSSUploadSTSTokenRi input);

    /**
     * 上传初始化
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UploadBaseRestService.postUploadInit.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ul4mrauo5i2uza0q">文件上传</a>（{@code Docs/OpenAPI/115Open/UploadInit.md}）</p>
     *
     * @param input 入参
     * @return 上传初始化结果
     */
    ProApiResponse<PostUploadInitRo> postUploadInit(PostUploadInitRi input);

    /**
     * 断点续传上传续传调度
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UploadBaseRestService.resumeUpload.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/tzvi9sbcg59msddz">断点续传</a>
     * （{@code Docs/OpenAPI/115Open/ResumeUpload.md}）</p>
     *
     * <p>上传中断后调用：携带 {@code /open/upload/init} 首次返回的 {@code pick_code}
     * （上传任务 key，必填）续传调度，返回与任务关联的 {@code bucket}/{@code object}/
     * {@code callback}。返回体结构与 init 一致（{@code UploadInitRi}），可复用
     * {@code Util.updateUploadParams} 组装上传上下文后继续直传。</p>
     *
     * @param input 入参（fileSize/fileId/pickCode 必填）
     * @return 续传调度结果（复用 UploadInitRi：pickCode/bucket/object/target/callback）
     */
    ProApiResponse<PostUploadInitRo> resumeUpload(ResumeUploadRi input);

}
