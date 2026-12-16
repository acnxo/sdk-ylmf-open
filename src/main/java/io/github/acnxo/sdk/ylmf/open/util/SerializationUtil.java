package io.github.acnxo.sdk.ylmf.open.util;

import com.acanx.util.StringUtil;
import com.acanx.util.json.JSONConfig;
import com.acanx.util.json.JSONUtil;
import io.github.acnxo.sdk.ylmf.open.model.PassportApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.ProApiResponse;
import io.github.acnxo.sdk.ylmf.open.model.QRCodeApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.lang.reflect.Type;

/**
 * SerializationUtil
 *
 * @author CNXNC
 * @since 20260822
 */
public class SerializationUtil {
    private static final Logger logger = LoggerFactory.getLogger(SerializationUtil.class);

    /**
     * Jackson 3 JsonMapper，启用缩进美化的序列化输出
     */
    private static final JsonMapper PRETTY_JSON_MAPPER = JsonMapper.builder()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .build();

    /**
     * Jackson 3 JsonMapper，紧凑序列化（无美化），尊重 {@code @JsonProperty} / {@code @JsonPropertyOrder} 注解
     */
    private static final JsonMapper COMPACT_JSON_MAPPER = JsonMapper.builder().build();


    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> ProApiResponse<T> deserialize(String json, Type type) {
        return deserialize(json, type, SerializationUtil.getJSONConfig());
    }

    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> PassportApiResponse<T> deserializePassportApiResponse(String json, Type type) {
        return deserializePassportApiResponse(json, type, SerializationUtil.getJSONConfig());
    }

    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> QRCodeApiResponse<T> deserializeQRCodeApiResponse(String json, Type type) {
        return deserializeQRCodeApiResponse(json, type, SerializationUtil.getJSONConfig());
    }

    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> PassportApiResponse<T> deserializePassportApiResponse(String json, Type type, JSONConfig jsonConfig) {
        if (StringUtil.isBlank(json)) {
            logger.info("请求YLMFPassportApi接口后响应对象Body为空  ");
        }
        try {
            PassportApiResponse<T> ylmfRestResponse = JSONUtil.deserialize(json, type, jsonConfig);
            if (null != ylmfRestResponse) {
                logger.info("PassportApiResponse响应体反序列化成功 ");
            }
            if (PassportApiResponseUtil.isSuccessResponse(ylmfRestResponse)){
                T data = ylmfRestResponse.getData();
                if (null != data){
                    logger.info("接口业务data字段成功响应 ");
                }
            } {
                assert ylmfRestResponse != null;
                logger.info("服务端接口响应业务错误码  {}  {}", ylmfRestResponse.getCode(), ylmfRestResponse.getMessage());
            }
            System.out.println("--------------------------------------------");
            return ylmfRestResponse;
        } catch (Exception e) {
            throw new RuntimeException("JSON字符串反序列化时失败抛出异常 ", e);
        }
    }



    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> QRCodeApiResponse<T> deserializeQRCodeApiResponse(String json, Type type, JSONConfig jsonConfig) {
        if (StringUtil.isBlank(json)) {
            logger.info("请求YLMFPassportApi接口后响应对象Body为空  ");
        }
        try {
            QRCodeApiResponse<T> ylmfRestResponse = JSONUtil.deserialize(json, type, jsonConfig);
            if (null != ylmfRestResponse) {
                logger.info("PassportApiResponse响应体反序列化成功 ");
            }
            if (QRCodeApiResponseUtil.isOK(ylmfRestResponse)){
                T data = ylmfRestResponse.getData();
                if (null != data){
                    logger.info("接口业务data字段成功响应 ");
                }
            } {
                assert ylmfRestResponse != null;
                logger.info("服务端接口响应业务错误码  {}  {}", ylmfRestResponse.getCode(), ylmfRestResponse.getMessage());
            }
            System.out.println("--------------------------------------------");
            return ylmfRestResponse;
        } catch (Exception e) {
            throw new RuntimeException("JSON字符串反序列化时失败抛出异常 ", e);
        }
    }


    /**
     *    反序列化
     *
     *
     * @param json
     * @param type
     * @return

     */
    public static <T> ProApiResponse<T> deserialize(String json, Type type, JSONConfig jsonConfig) {
        if (StringUtil.isBlank(json)) {
            logger.info("请求YLMFProApi接口后响应对象Body为空  ");
        }
        try {
            ProApiResponse<T> ylmfRestResponse = JSONUtil.deserialize(json, type, jsonConfig);
            if (null != ylmfRestResponse) {
                logger.info("ProApiResponse响应体反序列化成功 ");
            }
            if (ProApiResponseUtil.isSuccessResponse(ylmfRestResponse)){
                T data = ylmfRestResponse.getData();
                if (null != data){
                    logger.info("接口业务data字段成功响应 ");
                }
            } {
                assert ylmfRestResponse != null;
                logger.info("服务端接口响应业务错误码  {}  {}", ylmfRestResponse.getCode(), ylmfRestResponse.getMessage());
            }
            logger.info("-------------------------------------------------------------------------------");
            return ylmfRestResponse;
        } catch (Exception e) {
            throw new RuntimeException("JSON字符串反序列化时失败抛出异常 ", e);
        }
    }

    public static JSONConfig getJSONConfig() {
        return JSONConfig.builder().build();
    }

    /**
     * 使用 Jackson 3 对对象进行紧凑 JSON 序列化（无缩进美化）
     *
     * <p>契约：字段名与顺序由 {@code @JsonProperty} / {@code @JsonPropertyOrder} 注解决定；
     * null 字段显式输出。当前用于 {@code x-oss-callback-var} 载荷序列化——SDK 与 HTTP
     * 双通道必须共用本方法，保证 Base64 编码前的字节一致（TC-L1-04）。</p>
     *
     * @param value 待序列化对象
     * @return 紧凑 JSON 字符串
     */
    public static String toJSONString(Object value) {
        return COMPACT_JSON_MAPPER.writeValueAsString(value);
    }



    /**
     * 使用 Jackson 3 对 JSON 字符串进行格式化美化，打印并返回格式化结果
     *
     * <p>契约：2 空格缩进、" : " 键值分隔符、行分隔符跟随平台（Windows \r\n / Linux \n，
     * Jackson 3 DefaultIndenter SYSTEM_LINEFEED）；接受任意合法 JSON（对象/数组/标量）；
     * 空/空白输入返回字面量 "null"（MissingNode 语义）；非法 JSON 抛
     * {@code StreamReadException}、null 入参抛 {@code IllegalArgumentException}（均非受检）。</p>
     *
     * @param responseBody JSON 字符串
     * @return 格式化美化后的 JSON 字符串
     */
    public static String jsonPrettyFormat(String responseBody) {
        JsonNode rootNode = PRETTY_JSON_MAPPER.readTree(responseBody);
        String json = PRETTY_JSON_MAPPER.writeValueAsString(rootNode);
        System.out.println(json);
        return json;
    }

}
