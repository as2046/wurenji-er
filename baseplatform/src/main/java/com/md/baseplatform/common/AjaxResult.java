package com.md.baseplatform.common;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.HashMap;
import java.util.Map;

/**
 * 统一 API 响应包装类。
 * <p>
 * 参考 RuoYi 框架的 AjaxResult 设计，采用不可变对象模式，确保线程安全。
 * 包含三个核心字段：状态码、提示信息和业务数据。
 * </p>
 */
@Schema(description = "统一响应包装")
public final class AjaxResult {

    /**
     * 业务状态码：200 表示成功，其他值表示失败或业务异常
     */
    @Schema(description = "业务状态码，200 表示成功", example = "200")
    private final int code;

    /**
     * 提示信息，用于前端展示或日志记录
     */
    @Schema(description = "提示信息", example = "success")
    private final String msg;

    /**
     * 业务数据载荷，可为 null（如删除操作）
     */
    @Schema(description = "业务数据载荷")
    private final Object data;

    /**
     * 私有构造函数，强制通过静态工厂方法创建实例
     *
     * @param code 状态码
     * @param msg  提示信息
     * @param data 业务数据
     */
    private AjaxResult(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /**
     * 创建成功响应（带数据）。
     *
     * @param data 业务数据
     * @return AjaxResult 实例
     */
    public static AjaxResult success(Object data) {
        return new AjaxResult(200, "success", data);
    }

    /**
     * 创建成功响应（无数据）。
     *
     * @return AjaxResult 实例
     */
    public static AjaxResult success() {
        return success(null);
    }

    /**
     * 创建失败响应。
     *
     * @param code 业务状态码（非 200）
     * @param msg  错误提示信息
     * @return AjaxResult 实例
     */
    public static AjaxResult error(int code, String msg) {
        return new AjaxResult(code, msg, null);
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public Object getData() {
        return data;
    }

    /**
     * 转为 Map，便于序列化。
     *
     * @return 字段 Map
     */
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("code", code);
        map.put("msg", msg);
        map.put("data", data);
        return map;
    }
}
