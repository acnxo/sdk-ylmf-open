package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.HTTPConst;
import com.acanx.c.MimeConst;
import com.acanx.util.StringUtil;
import com.acanx.util.URLUtil;
import io.github.acnxo.sdk.ylmf.open.c.YlmfEndpoint;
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
import io.github.acnxo.sdk.ylmf.open.service.UFileBaseRestService;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import io.github.acnxo.sdk.ylmf.open.util.YlmfHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * UFileBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public class UFileBaseRestServiceImpl implements UFileBaseRestService {
    private static final Logger logger = LoggerFactory.getLogger(UFileBaseRestServiceImpl.class);

    /**
     *   分页获取目录下的文件列表
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getDirectoryFilePage.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a></p>
     *
     * @param input  入参
     * @return  文件分页列表数据
     */
    @Override
    @SuppressWarnings("unchecked")
    public ProApiDirectoryResponse<List<UFileItem>> getDirFilePage(GetDirectoryFilePageRi input) {
        String json = getJson(input);
        TypeReference<ProApiDirectoryResponse<List<UFileItem>>> typeReference = new TypeReference<ProApiDirectoryResponse<List<UFileItem>>>() {};
        return (ProApiDirectoryResponse<List<UFileItem>>) (ProApiResponse<?>) SerializationUtil.deserialize(json, typeReference.getType());
    }

    /**
     *   分页获取目录下的文件列表
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getDirectoryFilePage.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kz9ft9a7s57ep868">获取文件列表</a></p>
     *
     * @param input  入参
     * @return  文件分页列表数据
     */
    @Override
    public ProApiResponse<List<UFileItem>> getDirectoryFilePage(GetDirectoryFilePageRi input) {
        String json = getJson(input);
        TypeReference<ProApiResponse<List<UFileItem>>> typeReference = new TypeReference<ProApiResponse<List<UFileItem>>>() {};
        return SerializationUtil.deserialize(json, typeReference.getType());
    }

    private static String getJson(GetDirectoryFilePageRi input) {
        Map<String, String> param = new HashMap<>();
        param.put("cid", input.getCid());
        param.put("type", input.getType());
        param.put("limit", input.getLimit());
        param.put("offset", input.getOffset());
        param.put("suffix", input.getSuffix());
        param.put("asc", input.getAsc());
        param.put("o", input.getO());
        param.put("stdir", input.getStdir());
        param.put("star", input.getStar());
        param.put("cur", input.getCur());
        param.put("show_dir", input.getShowDir());
        param.put("ts", String.valueOf(System.currentTimeMillis()));
        List<String> list = new ArrayList<>();
        for (Map.Entry<String, String> entry : param.entrySet()) {
            String value = entry.getValue();
            if (null == value || StringUtil.isBlank(value)) {
                list.add(entry.getKey());
            }
        }
        for (String key : list) {
            param.remove(key);
        }

        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        String json = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_OPEN_USER_FILE_FILES, param, headers, null);
        // SerializationUtil.jsonPrettyFormat(json);
        return json;
    }







    /**
     * 移动文件到指定目录
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.moveFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/vc6fhi2mrkenmav2">文件移动</a></p>
     *
     * @param moveFilesRi 入参
     * @return 移动结果
     */
    @Override
    public ProApiResponse<Object> moveFiles(MoveFilesRi moveFilesRi) {
        TypeReference<ProApiResponse<Object>> typeReference = new TypeReference<ProApiResponse<Object>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put("Authorization", "Bearer " + moveFilesRi.accessToken());
        Map<String, String> formData = new HashMap<>();
        String fileIdStr = String.join(",", moveFilesRi.fileIdList());
        System.out.println(fileIdStr);
        formData.put("to_cid", moveFilesRi.cid());
        formData.put("file_ids", fileIdStr);
        String formBody = formData.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining("&"));
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_USER_FILE_MOVE, null, headers, formBody), typeReference.getType());
    }






    /**
     * 获取文件(夹)详情（GET）
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.getFileInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/rl8zrhe2nag21dfw">获取文件(夹)详情</a></p>
     *
     * @param input 入参
     * @return 文件(夹)详情
     */
    @Override
    public ProApiResponse<GetFileInfoRo> getFileInfo(GetFileInfoRi input) {
        TypeReference<ProApiResponse<GetFileInfoRo>> typeReference = new TypeReference<ProApiResponse<GetFileInfoRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> param = new HashMap<>();
        param.put("file_id", input.getFileId());
        param.put("path", input.getPath());
        String json = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_OPEN_FOLDER_GET_INFO, filterBlank(param), headers, null);
        return SerializationUtil.deserialize(json, typeReference.getType());
    }

    /**
     * 获取文件(夹)详情（POST）
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.postFileInfo.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/rl8zrhe2nag21dfw">获取文件(夹)详情</a></p>
     *
     * @param input 入参
     * @return 文件(夹)详情
     */
    @Override
    public ProApiResponse<GetFileInfoRo> postFileInfo(GetFileInfoRi input) {
        TypeReference<ProApiResponse<GetFileInfoRo>> typeReference = new TypeReference<ProApiResponse<GetFileInfoRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> params = new HashMap<>();
        params.put("file_id", input.getFileId());
        Map<String, String> formData = new HashMap<>();
        formData.put("path", input.getPath());
        String formBody = toFormBody(formData);
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_FOLDER_GET_INFO, filterBlank(params), headers, StringUtil.isBlank(formBody) ? null : formBody), typeReference.getType());
    }

    /**
     * 根据文件名搜索文件(夹)
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.searchFile.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ft2yelxzopusus38">文件搜索</a></p>
     *
     * @param input 入参
     * @return 搜索结果
     */
    @Override
    public ProApiResponse<SearchFileRo> searchFile(SearchFileRi input) {
        TypeReference<ProApiResponse<SearchFileRo>> typeReference = new TypeReference<ProApiResponse<SearchFileRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> param = new HashMap<>();
        param.put("search_value", input.getSearchValue());
        param.put("limit", input.getLimit());
        param.put("offset", input.getOffset());
        param.put("file_label", input.getFileLabel());
        param.put("cid", input.getCid());
        param.put("gte_day", input.getGteDay());
        param.put("lte_day", input.getLteDay());
        param.put("fc", input.getFc());
        param.put("type", input.getType());
        param.put("suffix", input.getSuffix());
        String json = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_OPEN_UFILE_SEARCH, filterBlank(param), headers, null);
        return SerializationUtil.deserialize(json, typeReference.getType());
    }

    /**
     * 新建文件夹
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.addFolder.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/qur839kyx9cgxpxi">新建文件夹</a></p>
     *
     * @param input 入参
     * @return 新建结果
     */
    @Override
    public ProApiResponse<AddFolderRo> addFolder(AddFolderRi input) {
        TypeReference<ProApiResponse<AddFolderRo>> typeReference = new TypeReference<ProApiResponse<AddFolderRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> formData = new HashMap<>();
        formData.put("pid", input.getPid());
        formData.put("file_name", input.getFileName());
        String formBody = toFormBody(formData);
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_FOLDER_ADD, null, headers, formBody), typeReference.getType());
    }

    /**
     * 批量复制文件
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.copyFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/lvas49ar94n47bbk">文件复制</a></p>
     *
     * @param input 入参
     * @return 复制结果
     */
    @Override
    public ProApiResponse<List<Object>> copyFiles(CopyFilesRi input) {
        TypeReference<ProApiResponse<List<Object>>> typeReference = new TypeReference<ProApiResponse<List<Object>>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> formData = new HashMap<>();
        formData.put("pid", input.getPid());
        formData.put("file_id", input.getFileId());
        formData.put("nodupli", input.getNodupli());
        String formBody = toFormBody(formData);
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UFILE_COPY, null, headers, formBody), typeReference.getType());
    }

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
    @Override
    public ProApiResponse<GetFileDownloadUrlRo> getFileDownloadUrl(GetFileDownloadUrlRi input) {
        TypeReference<ProApiResponse<Map<String, GetFileDownloadUrlRo.DownUrlItem>>> typeReference =
                new TypeReference<ProApiResponse<Map<String, GetFileDownloadUrlRo.DownUrlItem>>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> formData = new HashMap<>();
        formData.put("pick_code", input.getPickCode());
        String formBody = toFormBody(formData);
        ProApiResponse<Map<String, GetFileDownloadUrlRo.DownUrlItem>> resp =
                SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UFILE_DOWN_URL, null, headers, formBody), typeReference.getType());
        // 包装回 Ro（data 为以文件ID为 key 的 Map），保持方法签名与调用方不变
        GetFileDownloadUrlRo ro = new GetFileDownloadUrlRo();
        ro.setData(resp.getData());
        ProApiResponse<GetFileDownloadUrlRo> out = new ProApiResponse<>(ro);
        out.setState(resp.getState());
        out.setCode(resp.getCode());
        out.setMessage(resp.getMessage());
        return out;
    }

    /**
     * 更新文件名或星标文件
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.updateFile.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/gyrpw5a0zc4sengm">文件(夹)更新</a></p>
     *
     * @param input 入参
     * @return 更新结果
     */
    @Override
    public ProApiResponse<UpdateFileRo> updateFile(UpdateFileRi input) {
        TypeReference<ProApiResponse<UpdateFileRo>> typeReference = new TypeReference<ProApiResponse<UpdateFileRo>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> formData = new HashMap<>();
        formData.put("file_id", input.getFileId());
        formData.put("file_name", input.getFileName());
        formData.put("star", input.getStar());
        String formBody = toFormBody(formData);
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UFILE_UPDATE, null, headers, formBody), typeReference.getType());
    }

    /**
     * 批量删除文件(夹)
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UFileBaseRestService.deleteFiles.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kt04fu8vcchd2fnb">删除文件</a></p>
     *
     * @param input 入参
     * @return 删除结果
     */
    @Override
    public ProApiResponse<List<String>> deleteFiles(DeleteFilesRi input) {
        TypeReference<ProApiResponse<List<String>>> typeReference = new TypeReference<ProApiResponse<List<String>>>() {};
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        headers.put(HTTPConst.AUTHORIZATION, "Bearer " + input.getAccessToken());
        Map<String, String> formData = new HashMap<>();
        formData.put("file_ids", input.getFileIds());
        formData.put("parent_id", input.getParentId());
        String formBody = toFormBody(formData);
        return SerializationUtil.deserialize(YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UFILE_DELETE, null, headers, formBody), typeReference.getType());
    }

    private Map<String, String> filterBlank(Map<String, String> param) {
        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, String> entry : param.entrySet()) {
            if (StringUtil.isNotBlank(entry.getValue())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    private String toFormBody(Map<String, String> formData) {
        return formData.entrySet().stream()
                .filter(e -> StringUtil.isNotBlank(e.getValue()))
                .map(e -> URLUtil.encodeParameter(e.getKey(), e.getValue()))
                .collect(Collectors.joining("&"));
    }



}
