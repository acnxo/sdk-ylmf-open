package io.github.acnxo.sdk.ylmf.open.service;

import io.github.acnxo.sdk.ylmf.open.model.ProApiDirectoryResponse;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.UFileItem;
import io.github.acnxo.sdk.ylmf.open.rio.AddFolderRi;
import io.github.acnxo.sdk.ylmf.open.rio.AddFolderRo;
import io.github.acnxo.sdk.ylmf.open.rio.CopyFilesRi;
import io.github.acnxo.sdk.ylmf.open.rio.DeleteFilesRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetDirectoryFilePageRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetFileDownloadUrlRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetFileDownloadUrlRo;
import io.github.acnxo.sdk.ylmf.open.rio.GetFileInfoRi;
import io.github.acnxo.sdk.ylmf.open.rio.GetFileInfoRo;
import io.github.acnxo.sdk.ylmf.open.rio.MoveFilesRi;
import io.github.acnxo.sdk.ylmf.open.rio.SearchFileRi;
import io.github.acnxo.sdk.ylmf.open.rio.SearchFileRo;
import io.github.acnxo.sdk.ylmf.open.rio.UpdateFileRi;
import io.github.acnxo.sdk.ylmf.open.rio.UpdateFileRo;

import java.util.List;

/**
 * UFileBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public interface UFileBaseRestService {
    /**
     *   分页获取目录下的文件列表
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getDirectoryFilePage.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a></p>
     *
     * @param input  入参
     * @return  文件分页列表数据
     */
    @SuppressWarnings("unchecked")
    ProApiDirectoryResponse<List<UFileItem>> getDirFilePage(GetDirectoryFilePageRi input);

    /**
     *   分页获取目录下的文件列表
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getDirectoryFilePage.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a></p>
     *
     * @param input  入参
     * @return  文件分页列表数据
     */
    ProApiResponse<List<UFileItem>> getDirectoryFilePage(GetDirectoryFilePageRi input);









    /**
     * 移动文件到指定目录
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.moveFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/vc6fhi2mrkenmav2">文件移动</a></p>
     *
     * @param moveFilesRi 入参
     * @return 移动结果
     */
    ProApiResponse<Object> moveFiles(MoveFilesRi moveFilesRi);






    /**
     * 获取文件(夹)详情（GET）
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getFileInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/rl8zrhe2nag21dfw">获取文件(夹)详情</a></p>
     *
     * @param input 入参
     * @return 文件(夹)详情
     */
    ProApiResponse<GetFileInfoRo> getFileInfo(GetFileInfoRi input);

    /**
     * 获取文件(夹)详情（POST）
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.postFileInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/rl8zrhe2nag21dfw">获取文件(夹)详情</a></p>
     *
     * @param input 入参
     * @return 文件(夹)详情
     */
    ProApiResponse<GetFileInfoRo> postFileInfo(GetFileInfoRi input);

    /**
     * 根据文件名搜索文件(夹)
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.searchFile.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ft2yelxzopusus38">文件搜索</a></p>
     *
     * @param input 入参
     * @return 搜索结果
     */
    ProApiResponse<SearchFileRo> searchFile(SearchFileRi input);

    /**
     * 新建文件夹
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.addFolder.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/qur839kyx9cgxpxi">新建文件夹</a></p>
     *
     * @param input 入参
     * @return 新建结果
     */
    ProApiResponse<AddFolderRo> addFolder(AddFolderRi input);

    /**
     * 批量复制文件
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.copyFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/lvas49ar94n47bbk">文件复制</a></p>
     *
     * @param input 入参
     * @return 复制结果
     */
    ProApiResponse<List<Object>> copyFiles(CopyFilesRi input);

    /**
     * 根据文件提取码获取文件下载地址
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getFileDownloadUrl.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/um8whr91bxb5997o">获取文件下载地址</a></p>
     *
     * <p><b>反序列化模型修正（2026-08-29）</b>：响应 {@code data} 本身就是
     * {@code {file_id: {file_name, file_size, pick_code, sha1, url}}} 结构（以文件ID为 key），
     * 而非 {@code {data: {...}}}。直接反序列化到 {@code GetFileDownloadUrlRo}（其内部又有一层
     * data 字段）会导致 {@code data} 恒为 null——P1 大文件完整性验证（Multipart50MBVerifyTest）
     * 实测暴露。现按 {@code Map<String, DownUrlItem>} 反序列化后包装回 Ro，调用方契约不变。</p>
     *
     * @param input 入参
     * @return 文件下载地址
     */
    ProApiResponse<GetFileDownloadUrlRo> getFileDownloadUrl(GetFileDownloadUrlRi input);

    /**
     * 更新文件名或星标文件
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.updateFile.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/gyrpw5a0zc4sengm">文件(夹)更新</a></p>
     *
     * @param input 入参
     * @return 更新结果
     */
    ProApiResponse<UpdateFileRo> updateFile(UpdateFileRi input);

    /**
     * 批量删除文件(夹)
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.deleteFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kt04fu8vcchd2fnb">删除文件</a></p>
     *
     * @param input 入参
     * @return 删除结果
     */
    ProApiResponse<List<String>> deleteFiles(DeleteFilesRi input);





}
