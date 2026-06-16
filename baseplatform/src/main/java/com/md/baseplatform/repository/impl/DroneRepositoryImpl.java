package com.md.baseplatform.repository.impl;

import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.repository.DroneRepository;
import com.md.baseplatform.repository.mapper.DroneMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 无人机仓储实现类。
 * <p>
 * 委托 MyBatis Mapper 执行数据库操作，作为 Repository 接口的具体实现。
 * 负责分页参数转换（页码 -> 偏移量）和操作结果转换（影响行数 -> 布尔值）。
 * </p>
 */
@Repository
public class DroneRepositoryImpl implements DroneRepository {

    /**
     * MyBatis Mapper 接口，定义具体的 SQL 操作
     */
    private final DroneMapper droneMapper;

    /**
     * 构造仓储实现。
     *
     * @param droneMapper MyBatis Mapper 实例
     */
    public DroneRepositoryImpl(DroneMapper droneMapper) {
        this.droneMapper = droneMapper;
    }

    /**
     * 根据主键查询无人机。
     *
     * @param id 无人机主键
     * @return 无人机实体，不存在时返回 null
     */
    @Override
    public Drone findById(Long id) {
        return droneMapper.findById(id);
    }

    /**
     * 分页条件查询无人机列表。
     * <p>自动将页码转换为偏移量：offset = (pageNum - 1) * pageSize</p>
     *
     * @param keyword  搜索关键字
     * @param pageNum  页码（从 1 开始）
     * @param pageSize 每页条数
     * @return 无人机列表
     */
    @Override
    public List<Drone> findPage(String keyword, int pageNum, int pageSize) {
        // 计算偏移量，确保非负
        int offset = Math.max(pageNum - 1, 0) * pageSize;
        return droneMapper.findPage(keyword, offset, pageSize);
    }

    /**
     * 统计符合条件的记录总数。
     *
     * @param keyword 搜索关键字
     * @return 总记录数
     */
    @Override
    public long count(String keyword) {
        return droneMapper.count(keyword);
    }

    /**
     * 保存新的无人机记录。
     *
     * @param drone 无人机实体
     */
    @Override
    public void save(Drone drone) {
        droneMapper.insert(drone);
    }

    /**
     * 更新无人机记录。
     *
     * @param drone 无人机实体
     * @return 是否更新成功
     */
    @Override
    public boolean update(Drone drone) {
        return droneMapper.update(drone) > 0;
    }

    /**
     * 根据主键删除无人机记录。
     *
     * @param id 无人机主键
     * @return 是否删除成功
     */
    @Override
    public boolean deleteById(Long id) {
        return droneMapper.deleteById(id) > 0;
    }
}
