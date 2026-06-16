package com.md.baseplatform.exception;

/**
 * 业务异常类。
 * <p>
 * 用于封装业务逻辑中的异常情况，包含业务状态码和错误消息。
 * 由全局异常处理器 {@link GlobalExceptionHandler} 统一处理。
 * </p>
 */
public class BusinessException extends RuntimeException {

    /**
     * 业务状态码：404 表示资源不存在，500 表示操作失败等
     */
    private final int code;

    /**
     * 构造业务异常。
     *
     * @param code    业务状态码
     * @param message 错误消息
     */
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 获取业务状态码。
     *
     * @return 状态码
     */
    public int getCode() {
        return code;
    }
}
