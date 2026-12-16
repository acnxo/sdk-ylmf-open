package io.github.acnxo.sdk.ylmf.open.common;

import io.github.acnxo.sdk.ylmf.open.dto.CallbackMeta;
import io.github.acnxo.sdk.ylmf.open.model.CallbackRequest;
import io.github.acnxo.sdk.ylmf.open.model.CallbackVar;
import io.github.acnxo.sdk.ylmf.open.model.Callback;
import io.github.acnxo.sdk.ylmf.open.util.SerializationUtil;
import com.acanx.util.json.JSONUtil;

import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * CallbackResolver
 *
 * <p>115 回调参数处理与整合（单一职责）：回调逻辑双向集中——</p>
 * <ul>
 *   <li>解析：{@link #from} 将 115 下发的 JSON 字符串解析为 {@link CallbackMeta}；</li>
 *   <li>整合：{@link #mergeVar} 合并回调变量（object/bucket/size/sha1），
 *       {@link #buildCallbackHeader}/{@link #buildCallbackVarHeader} 组装
 *       {@code x-oss-callback} / {@code x-oss-callback-var} 两个上传头（JSON → Base64）。</li>
 * </ul>
 *
 * <p>与原 SDK 侧逐字节一致（TC-L1-04）。历史沿革：原 {@code OssCallbackUtil}
 * （{@code OSSAliBaseRestService} 拆分产物）与本类职责重叠，归并至此（2026-08-28，
 * 自 func-fgs 内联版同步）。</p>
 *
 * @author CNXNC
 * @since 20260823
 */
public class CallbackResolver {

    /**
     * 解析 115 下发的回调参数 JSON 字符串为 {@link CallbackMeta}。
     *
     * @param cb   Callback对象
     * @return  CallbackMeta
     */
    public static CallbackMeta from(Callback cb) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        String callBack = cb.getCallback();
        String callbackVar = cb.getCallbackVar();
        CallbackMeta meta = new CallbackMeta();
        CallbackRequest cbr = JSONUtil.parseObject(callBack, CallbackRequest.class);
        CallbackVar cbv = JSONUtil.parseObject(callbackVar, CallbackVar.class);
        meta.setCallback(cbr);
        meta.setCallbackVar(cbv);
        return meta;
    }

    /**
     * 整合合并后的 callback_var（TECH-PLAN-001 P1-T05）：以 115 回调变量为准合并
     * object/bucket/size/sha1，保证 {@code x-oss-callback-var} Base64 值逐字节一致（TC-L1-04）。
     *
     * @param bucket   存储桶
     * @param cbVar    115 下发的回调变量（pickCode/userId/behaviorType/source/target/taskUid）
     * @param object   对象 key
     * @param sha1     文件 SHA-1
     * @param fileSize 文件大小
     * @return 合并后的 CallbackVar（JSONType orders 固定字段顺序）
     */
    public static CallbackVar mergeVar(String bucket, CallbackVar cbVar, String object, String sha1, Long fileSize) {
        CallbackVar cbv = new CallbackVar();
        cbv.setObject(object);
        cbv.setBucket(bucket);
        cbv.setSize(fileSize.toString());
        cbv.setSha1(sha1);
        cbv.setPickCode(cbVar.getPickCode());
        cbv.setUserId(cbVar.getUserId());
        cbv.setBehaviorType(cbVar.getBehaviorType());
        cbv.setSource(cbVar.getSource());
        cbv.setTarget(cbVar.getTarget());
        cbv.setTaskUid(cbVar.getTaskUid());
        return cbv;
    }

    /**
     * 组装 {@code x-oss-callback} 头值：115 回调配置序列化后 Base64 编码。
     *
     * @param callback 115 回调配置
     * @return Base64 头值
     */
    public static String buildCallbackHeader(CallbackRequest callback) {
        return Base64.getEncoder().encodeToString(
                JSONUtil.toJSONString(callback).getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 组装 {@code x-oss-callback-var} 头值：合并后的回调变量序列化后 Base64 编码。
     *
     * @param mergedVar {@link #mergeVar} 的返回值
     * @return Base64 头值
     */
    public static String buildCallbackVarHeader(CallbackVar mergedVar) {
        return Base64.getEncoder().encodeToString(
                SerializationUtil.toJSONString(mergedVar).getBytes(StandardCharsets.UTF_8));
    }
}
