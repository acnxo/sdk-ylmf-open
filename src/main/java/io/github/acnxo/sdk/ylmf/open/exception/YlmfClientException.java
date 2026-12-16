package io.github.acnxo.sdk.ylmf.open.exception;

/**
 * YlmfClientException
 *
 * <p>客户端统一业务异常：携带登记于 {@link YlmfErrorCode} 的错误码，提供统一的
 * 异常信息输出 {@code [code:%d|message:%s]}（与既有 30002 输出口径一致）。</p>
 *
 * <p>抛出方式：不自行拼接错误码字符串，一律 {@code throw new YlmfClientException(code, ...)}；
 * 捕获方式：按异常类型（而非消息前缀）区分错误，如</p>
 * <pre>{@code
 * try {
 *     // ...
 * } catch (YlmfClientException e) {
 *     switch (e.getErrorCode()) {
 *         case ACCESS_TOKEN_EXPIRED: // 触发 token 刷新
 *             // ...
 *     }
 * }
 * }</pre>
 *
 * @author CNXNC
 * @since 20260828
 */
public class YlmfClientException extends RuntimeException {

    private final YlmfErrorCode errorCode;

    /** 使用错误码登记描述作为异常信息 */
    public YlmfClientException(YlmfErrorCode errorCode) {
        super(errorCode.getDescription());
        this.errorCode = errorCode;
    }

    /** 自定义异常信息（不含错误码，错误码由统一输出补充） */
    public YlmfClientException(YlmfErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public YlmfClientException(YlmfErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public YlmfErrorCode getErrorCode() {
        return errorCode;
    }

    /**
     * 统一的异常信息输出：{@code [code:%d|message:%s]}
     */
    public String unifiedMessage() {
        return String.format("[code:%d|message:%s]", errorCode.getCode(), getMessage());
    }

    @Override
    public String toString() {
        // 统一输出口径（cause 链仍可在堆栈中完整看到）
        return unifiedMessage();
    }
}
