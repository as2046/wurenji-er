package com.md.baseplatform.exception;

import com.md.baseplatform.common.AjaxResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 全局异常处理器。
 * <p>
 * 使用 @RestControllerAdvice 注解，统一处理控制器层抛出的异常，
 * 将异常转换为标准的 AjaxResult 响应格式，确保前端能够统一处理错误。
 * </p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常。
     * <p>将业务异常转换为带有业务状态码的错误响应。</p>
     *
     * @param ex 业务异常
     * @return 错误响应，HTTP 状态码为 400
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AjaxResult handleBusiness(BusinessException ex) {
        return AjaxResult.error(ex.getCode(), ex.getMessage());
    }

    /**
     * 处理参数校验异常。
     * <p>将 Spring Validation 校验失败的错误信息收集并返回给前端。</p>
     *
     * @param ex 校验异常
     * @return 错误响应，HTTP 状态码为 400
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AjaxResult handleValidation(MethodArgumentNotValidException ex) {
        // 收集所有字段校验错误信息，用分号分隔
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        return AjaxResult.error(400, message);
    }

    /**
     * 处理 JSON 反序列化失败（例如数字字段传了空字符串）。
     *
     * @param ex 消息不可读异常
     * @return 错误响应
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AjaxResult handleMessageNotReadable(HttpMessageNotReadableException ex) {
        return AjaxResult.error(400, "请求数据格式错误：数字字段请留空或填写有效数值");
    }
}
