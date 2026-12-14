package io.github.acnxo.sdk.ylmf.open.service.impl;

import com.acanx.c.Const;
import com.acanx.c.HTTPConst;
import com.acanx.c.MimeConst;
import com.acanx.constant.HTTPC;
import com.acanx.util.CollectionUtil;
import com.acanx.util.URLUtil;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.c.YlmfConst;
import io.github.acnxo.sdk.ylmf.open.c.YlmfEndpoint;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfClientException;
import io.github.acnxo.sdk.ylmf.open.exception.YlmfErrorCode;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.rio.GetOSSUploadSTSTokenRi;
import io.github.acnxo.sdk.ylmf.open.rio.OssUploadSTSTokenRo;
import io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRi;
import io.github.acnxo.sdk.ylmf.open.rio.PostUploadInitRo;
import io.github.acnxo.sdk.ylmf.open.rio.ResumeUploadRi;
import io.github.acnxo.sdk.ylmf.open.service.UploadBaseRestService;
import io.github.acnxo.sdk.ylmf.open.util.ProApiResponseUtil;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import io.github.acnxo.sdk.ylmf.open.util.YlmfHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * UploadBaseRestService
 *
 * @author CNXNC
 * @since 20260821
 */
public class UploadBaseRestServiceImpl implements UploadBaseRestService {
    private static final Logger logger = LoggerFactory.getLogger(UploadBaseRestServiceImpl.class);



    /**
     *   获取上传文件到AliYunOSS的token参数
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UploadBaseRestService.getOSSUploadSTSToken.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/kzacvzl0g7aiyyn4">获取上传凭证</a>（{@code Docs/OpenAPI/115Open/UploadGetToken.md}）</p>
     *
     * @param input  token
     * @return  token参数
     */
    @Override
    public ProApiResponse<OssUploadSTSTokenRo> getOSSUploadSTSToken(GetOSSUploadSTSTokenRi input) {
        TypeReference<ProApiResponse<List<OssUploadSTSTokenRo>>> typeRef = new TypeReference<>() {};
        TypeReference<ProApiResponse<OssUploadSTSTokenRo>> typeListRef = new TypeReference<>() {};
        String access_token = "Bearer " + input.getAccessToken();
        Map<String, String> params = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPConst.AUTHORIZATION, access_token);
        String body = YlmfHttpClient.requestYlmf(HTTPConst.GET, YlmfEndpoint.URL_OPEN_UPLOAD_GET_TOKEN, params, headers, null);
        if (null != body && body.indexOf("[") < body.indexOf("]")) {
            logger.info("存在数组");
            logger.info("BODY {}", body);
            ProApiResponse<List<OssUploadSTSTokenRo>> type =SerializationUtil.deserialize(body, typeRef.getType());
            return convertProApiResponseOssUploadSTSTokenRo(type);
        } else {
            return SerializationUtil.deserialize(body, typeListRef.getType());
        }
    }

    private static ProApiResponse<OssUploadSTSTokenRo> convertProApiResponseOssUploadSTSTokenRo(ProApiResponse<List<OssUploadSTSTokenRo>> type) {
        List<OssUploadSTSTokenRo> data = type.getData();
        logger.info(" OssUploadSTSTokenRo 数组长度 {}", data.size());
        ProApiResponse<OssUploadSTSTokenRo> res;
        if (CollectionUtil.isNotEmpty(data)) {
            res = new ProApiResponse<OssUploadSTSTokenRo>(data.get(Const.INT_0));
        } else {
            res = new ProApiResponse<OssUploadSTSTokenRo>(null);
        }
        res.setState(type.getState());
        res.setCode(type.getCode());
        res.setMessage(type.getMessage());
        return res;

    }


    /**
     * 上传初始化
     *
     * <p>本地方法文档：{@code Docs/SDK/OssYlmf/UploadBaseRestService.postUploadInit.md}</p>
     * <p>115Open 接口文档：<a href="https://www.yuque.com/115yun/open/ul4mrauo5i2uza0q">文件上传</a>（{@code Docs/OpenAPI/115Open/UploadInit.md}）</p>
     *
     * @param input 入参
     * @return 上传初始化结果
     */
    @Override
    public ProApiResponse<PostUploadInitRo> postUploadInit(PostUploadInitRi input) {
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPC.AUTHORIZATION, "Bearer " + input.getAccessToken());
        headers.put(HTTPC.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        Map<String, Object> body = new HashMap<>();
        body.put(YlmfConst.KEY_FILE_NAME, input.getUfm().getFileName());
        body.put(YlmfConst.KEY_FILE_SIZE, input.getUfm().getFileSize());
        body.put(YlmfConst.KEY_TARGET, "U_1_" + input.getDirectoryId());
        body.put(YlmfConst.KEY_FILE_ID, input.getUfm().getFileId());
        body.put(YlmfConst.KEY_PREID, input.getUfm().getPreId());
        body.put(YlmfConst.KEY_TOP_UPLOAD, ((null == input.getUfm().getTopUpload()) ? Const.INT_0 : input.getUfm().getTopUpload()));
        if (Const.INT_2.equals(input.getUfm().getIdx())) {
            // 二次请求该接口
            body.put(YlmfConst.KEY_PICK_CODE, input.getUfm().getPickCode());
            body.put(YlmfConst.KEY_SIGN_KEY, input.getUfm().getSignKey());
            body.put(YlmfConst.KEY_SIGN_VAL, input.getUfm().getSignVal().toUpperCase());
        }
        String formBody = body.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), (null == e.getValue() ? "" : e.getValue().toString())))
                .collect(Collectors.joining("&"));
        // 请求 https://proapi.115.com/open/upload/init 接口确认是否可以秒传
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UPLOAD_INIT, null, headers, formBody);
        logger.info("第{}次请求 /UploadInit接口  ", input.getUfm().getIdx());
        // logger.info("第{}次请求 /UploadInit接口  {}", input.getUfm().getIdx(), responseBody);

         SerializationUtil.jsonPrettyFormat(responseBody);

        ProApiResponse<PostUploadInitRo> uids = parseUploadInitResponse(responseBody);
        if (!ProApiResponseUtil.isOKProApiResponse(uids)) {
            logger.error("UploadInitCode: -1");
            logger.error("YLMF响应状态不正常  state:{} code:{} msg:{}", uids.getState(), uids.getCode(), uids.getMessage());
            logger.error("Response Body：{}", responseBody);
            // 40140125（token 过期）已登记于 YlmfErrorCode.ACCESS_TOKEN_EXPIRED，此处统一按 OpenAPI 调用失败处理
            throw new YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED,
                    "文件上传初始化请求后的响应数据与预期不符 " + responseBody);
        }
        return uids;
    }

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
    @Override
    public ProApiResponse<PostUploadInitRo> resumeUpload(ResumeUploadRi input) {
        Map<String, String> headers = new HashMap<>();
        headers.put(HTTPC.AUTHORIZATION, "Bearer " + input.getAccessToken());
        headers.put(HTTPC.CONTENT_TYPE, MimeConst.X_WWW_FORM_URLENCODED);
        Map<String, Object> body = new HashMap<>();
        body.put(YlmfConst.KEY_FILE_SIZE, input.getFileSize());
        body.put(YlmfConst.KEY_TARGET, "U_1_" + input.getDirectoryId());
        body.put(YlmfConst.KEY_FILE_ID, input.getFileId());
        body.put(YlmfConst.KEY_PICK_CODE, input.getPickCode());
        String formBody = body.entrySet().stream()
                .map(e -> URLUtil.encodeParameter(e.getKey(), (null == e.getValue() ? "" : e.getValue().toString())))
                .collect(Collectors.joining("&"));
        // 请求 https://proapi.115.com/open/upload/resume 接口续传调度
        String responseBody = YlmfHttpClient.requestYlmf(HTTPConst.POST, YlmfEndpoint.URL_OPEN_UPLOAD_RESUME, null, headers, formBody);
        logger.info("/UploadResume接口  pick_code={}", input.getPickCode());

        ProApiResponse<PostUploadInitRo> rids = parseUploadInitResponse(responseBody);
        if (!ProApiResponseUtil.isOKProApiResponse(rids)) {
            logger.error("UploadResumeCode: -1");
            logger.error("YLMF响应状态不正常  state:{} code:{} msg:{}", rids.getState(), rids.getCode(), rids.getMessage());
            logger.error("Response Body：{}", responseBody);
            throw new YlmfClientException(YlmfErrorCode.OPENAPI_CALL_FAILED,
                    "断点续传调度请求后的响应数据与预期不符 " + responseBody);
        }
        return rids;
    }

    /**
     * 解析 115Open 上传初始化/续传调度响应。
     *
     * <p>115Open 文档声明 {@code data} 类型为 {@code object[]}，实际常见返回单个对象，
     * 或被包装成单元素数组 {@code [ {...} ]}。故先以 {@code JsonNode} 宽松接收，再判断
     * {@code data} 是否为数组：是则取首元素解包为单个 {@link PostUploadInitRo}，否则直接转换；
     * 空数组（如 token 过期等错误场景）返回 null data，由调用方按 {@code state}/{@code code} 判断。</p>
     *
     * @param responseBody 接口响应体
     * @return 反序列化结果
     */
    private static ProApiResponse<PostUploadInitRo> parseUploadInitResponse(String responseBody) {
        ProApiResponse<JsonNode> raw = SerializationUtil.deserialize(
                responseBody, new TypeReference<ProApiResponse<JsonNode>>() {}.getType());
        JsonNode dataNode = (raw == null) ? null : raw.getData();
        PostUploadInitRo init = null;
        if (dataNode != null) {
            if (dataNode.isArray()) {
                if (!dataNode.isEmpty()) {
                    init = JSONUtil.deserialize(dataNode.get(0).toString(), PostUploadInitRo.class);
                }
            } else {
                init = JSONUtil.deserialize(dataNode.toString(), PostUploadInitRo.class);
            }
        }
        ProApiResponse<PostUploadInitRo> uids = new ProApiResponse<>(init);
        uids.setState(raw.getState());
        uids.setCode(raw.getCode());
        uids.setMessage(raw.getMessage());
        return uids;
    }


}
