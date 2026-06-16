package com.md.baseplatform.repository.mapper;

import com.md.baseplatform.domain.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 无人机 MyBatis Mapper 接口。
 * <p>
 * 定义无人机数据的 SQL 操作，SQL 语句定义在 resources/mapper/DroneMapper.xml 中。
 * 使用 @Mapper 注解标识，由 MyBatis 自动扫描并生成实现。
 * </p>
 */
@Mapper
public interface DroneMapper {

    /**
     * 根据主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体，不存在时返回 null
     */
    Drone findById(@Param("id") Long id);

    /**
     * 分页条件查询无人机列表。
     * <p>支持按型号名称或序列号模糊匹配。</p>
     *
     * @param keyword  搜索关键字（模糊匹配格式），null 表示不限制
     * @param offset   查询偏移量（从 0 开始）
     * @param pageSize 每页条数
     * @return 无人机列表
     */
    List<Drone> findPage(@Param("keyword") String keyword,
                         @Param("offset") int offset,
                         @Param("pageSize") int pageSize);

    /**
     * 统计符合条件的记录总数。
     *
     * @param keyword 搜索关键字，null 表示不限制
     * @return 总记录数
     */
    long count(@Param("keyword") String keyword);

    /**
     * 插入新的无人机记录。
     * <p>执行 INSERT 语句，支持自动生成主键。</p>
     *
     * @param drone 无人机实体
     * @return 影响行数
     */
    int insert(Drone drone);

    /**
     * 更新无人机记录。
     * <p>根据主键更新所有字段。</p>
     *
     * @param drone 无人机实体（含主键）
     * @return 影响行数
     */
    int update(Drone drone);

    /**
     * 根据主键删除无人机记录。
     *
     * @param id 无人机主键
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);
}
