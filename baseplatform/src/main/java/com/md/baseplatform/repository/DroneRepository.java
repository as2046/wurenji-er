package com.md.baseplatform.repository;

import com.md.baseplatform.domain.Drone;

import java.util.List;

/**
 * 无人机数据访问接口。
 * <p>
 * 定义无人机数据的持久化操作契约，由具体实现类委托 MyBatis Mapper 执行数据库操作。
 * 采用 Repository 模式，隔离业务层与数据访问层，便于单元测试和数据库切换。
 * </p>
 */
public interface DroneRepository {

    /**
     * 根据主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体，不存在时返回 null
     */
    Drone findById(Long id);

    /**
     * 分页条件查询无人机列表。
     * <p>支持按型号名称或序列号进行模糊搜索。</p>
     *
     * @param keyword  搜索关键字（模糊匹配格式，如 "%keyword%"），null 表示不限制
     * @param pageNum  页码，从 1 开始
     * @param pageSize 每页条数
     * @return 无人机列表
     */
    List<Drone> findPage(String keyword, int pageNum, int pageSize);

    /**
     * 统计符合条件的记录总数。
     *
     * @param keyword 搜索关键字，null 表示不限制
     * @return 总记录数
     */
    long count(String keyword);

    /**
     * 保存新的无人机记录。
     * <p>执行 INSERT 操作，主键由数据库自动生成。</p>
     *
     * @param drone 无人机实体（不含主键）
     */
    void save(Drone drone);

    /**
     * 更新无人机记录。
     * <p>执行 UPDATE 操作，根据主键更新所有字段。</p>
     *
     * @param drone 无人机实体（含主键）
     * @return 是否更新成功（影响行数 > 0）
     */
    boolean update(Drone drone);

    /**
     * 根据主键删除无人机记录。
     *
     * @param id 无人机主键
     * @return 是否删除成功（影响行数 > 0）
     */
    boolean deleteById(Long id);
}
