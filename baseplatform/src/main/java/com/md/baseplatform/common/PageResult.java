package com.md.baseplatform.common;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * 分页结果封装类。
 * <p>
 * 用于封装分页查询结果，包含当前页数据列表和符合条件的总记录数。
 * 泛型设计支持任意实体类型的分页。
 * </p>
 *
 * @param <T> 数据行类型
 */
@Schema(description = "分页列表结果")
public class PageResult<T> {

    /**
     * 当前页数据行列表
     */
    @Schema(description = "当前页数据行")
    private final List<T> rows;

    /**
     * 符合条件的总记录数（非当前页数量）
     */
    @Schema(description = "符合条件的总记录数", example = "100")
    private final long total;

    /**
     * 构造分页结果。
     *
     * @param rows  当前页数据列表
     * @param total 符合条件的总记录数
     */
    public PageResult(List<T> rows, long total) {
        this.rows = rows;
        this.total = total;
    }

    public List<T> getRows() {
        return rows;
    }

    public long getTotal() {
        return total;
    }
}
