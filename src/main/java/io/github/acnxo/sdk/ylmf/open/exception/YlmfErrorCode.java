package io.github.acnxo.sdk.ylmf.open.exception;

/**
 * YlmfErrorCode
 *
 * <p>客户端统一错误码登记表（唯一登记处）。抛出方不自行拼码，一律引用本枚举，
 * 由 {@link YlmfClientException} 做统一的异常信息输出。</p>
 *
 * <p>115 OpenAPI 的业务错误码（如 900003 等）经 {@code ProApiResponse.code} 随响应体
 * 透传给调用方，不属于客户端异常码，不在此登记。</p>
 *
 * @author CNXNC
 * @since 20260828
 */
public enum YlmfErrorCode {

    /** 系统异常（未分类兜底，如参数非法、内部断言失败） */
    SYSTEM_ERROR(1011, "系统异常"),

    /** OSS 服务端拒绝（4xx/5xx，携带 OSS 错误响应 XML 的 Code/Message） */
    OSS_SERVICE_ERROR(1201, "OSS 服务端拒绝"),

    /** OSS 直传网络异常（连接失败、超时、IO 中断） */
    OSS_NETWORK_ERROR(1202, "OSS 直传网络异常"),

    /** 115 OpenAPI 调用失败（HTTP 层异常，或响应非预期/业务 code 非 0） */
    OPENAPI_CALL_FAILED(30002, "115 OpenAPI 调用失败"),

    /** 115 access_token 过期或无效（上游返回 code=40140125） */
    ACCESS_TOKEN_EXPIRED(40140125, "115 access_token 过期或无效"),

    /** 115 access_token 过期或无效（上游返回 code=40140126） */
    ACCESS_TOKEN_VERIFY_FAILED(40140126, "115 access_token 校验失败"),
    ;

    private final int code;
    private final String description;

    YlmfErrorCode(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
