package com.md.baseplatform.service;

import com.md.baseplatform.common.PageResult;
import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.domain.DroneCreateRequest;
import com.md.baseplatform.domain.DroneUpdateRequest;
import com.md.baseplatform.domain.GeneratedDroneAttributes;

/**
 * 无人机业务服务接口。
 * <p>
 * 定义无人机数据的业务操作契约，包含 CRUD 操作和属性生成功能。
 * 所有方法均由 Spring 事务管理，确保数据一致性。
 * </p>
 */
public interface IDroneService {

    /**
     * 分页查询无人机列表。
     * <p>支持按型号名称或序列号模糊搜索，分页参数自动进行安全校验。</p>
     *
     * @param keyword  搜索关键字，匹配型号或序列号
     * @param pageNum  页码，从 1 开始
     * @param pageSize 每页条数，范围 1-100
     * @return 分页结果对象
     */
    PageResult<Drone> list(String keyword, int pageNum, int pageSize);

    /**
     * 根据主键查询无人机详情。
     *
     * @param id 无人机主键
     * @return 无人机实体
     * @throws com.md.baseplatform.exception.BusinessException 记录不存在时抛出
     */
    Drone getById(Long id);

    /**
     * 创建新的无人机记录。
     * <p>自动设置创建时间和更新时间，状态默认值为 ACTIVE。</p>
     *
     * @param request 创建请求对象
     * @return 持久化后的无人机实体（包含自动生成的主键）
     */
    Drone create(DroneCreateRequest request);

    /**
     * 更新无人机信息。
     * <p>自动更新修改时间。</p>
     *
     * @param id      无人机主键
     * @param request 更新请求对象
     * @return 更新后的无人机实体
     * @throws com.md.baseplatform.exception.BusinessException 记录不存在或更新失败时抛出
     */
    Drone update(Long id, DroneUpdateRequest request);

    /**
     * 删除无人机记录。
     *
     * @param id 无人机主键
     * @throws com.md.baseplatform.exception.BusinessException 记录不存在或删除失败时抛出
     */
    void delete(Long id);

    /**
     * 生成无人机推荐属性。
     * <p>调用属性生成器生成推荐的无人机属性，便于用户快速创建记录。</p>
     *
     * @return 生成的推荐属性对象
     */
    GeneratedDroneAttributes generateAttributes();
}
