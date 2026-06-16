package com.md.baseplatform.service.impl;

import com.md.baseplatform.common.PageResult;
import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.domain.DroneCreateRequest;
import com.md.baseplatform.domain.DroneUpdateRequest;
import com.md.baseplatform.domain.GeneratedDroneAttributes;
import com.md.baseplatform.exception.BusinessException;
import com.md.baseplatform.repository.DroneRepository;
import com.md.baseplatform.service.DroneAttributeGenerator;
import com.md.baseplatform.service.IDroneService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 无人机业务逻辑实现类。
 * <p>
 * 负责无人机数据的增删改查业务处理，包含参数校验、业务规则验证和事务管理。
 * 依赖仓储层进行数据持久化，依赖属性生成器生成推荐属性。
 * </p>
 */
@Service
public class DroneServiceImpl implements IDroneService {

    /**
     * 无人机数据仓储接口，委托 MyBatis 进行数据库操作
     */
    private final DroneRepository droneRepository;

    /**
     * 属性生成器，用于生成 AI 推荐属性（可替换为外部 AI 服务）
     */
    private final DroneAttributeGenerator attributeGenerator;

    /**
     * 构造业务服务实现。
     *
     * @param droneRepository    无人机仓储接口
     * @param attributeGenerator 属性生成器接口
     */
    public DroneServiceImpl(DroneRepository droneRepository,
                            DroneAttributeGenerator attributeGenerator) {
        this.droneRepository = droneRepository;
        this.attributeGenerator = attributeGenerator;
    }

    /**
     * 分页查询无人机列表。
     * <p>自动进行分页参数安全校验：页码最小值为1，页大小范围为1-100。</p>
     *
     * @param keyword  搜索关键字，将被转换为模糊查询格式
     * @param pageNum  页码，从 1 开始
     * @param pageSize 每页条数
     * @return 分页结果对象
     */
    @Override
    public PageResult<Drone> list(String keyword, int pageNum, int pageSize) {
        // 安全校验：页码最小为1
        int safePageNum = Math.max(pageNum, 1);
        // 安全校验：页大小范围 1-100
        int safePageSize = Math.min(Math.max(pageSize, 1), 100);
        // 规范化关键字，转换为模糊查询格式
        String likeKeyword = normalizeKeyword(keyword);
        // 查询当前页数据
        List<Drone> rows = droneRepository.findPage(likeKeyword, safePageNum, safePageSize);
        // 查询总记录数
        long total = droneRepository.count(likeKeyword);
        return new PageResult<>(rows, total);
    }

    /**
     * 规范化搜索关键字。
     * <p>将关键字转换为模糊查询格式，为空时返回 null（表示不进行模糊匹配）。</p>
     *
     * @param keyword 原始关键字
     * @return 模糊查询格式的关键字，或 null
     */
    private String normalizeKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return null;
        }
        return "%" + keyword.trim() + "%";
    }

    /**
     * 根据主键查询无人机详情。
     * <p>若记录不存在，抛出业务异常。</p>
     *
     * @param id 无人机主键
     * @return 无人机实体
     * @throws BusinessException 记录不存在时抛出，错误码 404
     */
    @Override
    public Drone getById(Long id) {
        Drone drone = droneRepository.findById(id);
        if (drone == null) {
            throw new BusinessException(404, "无人机不存在");
        }
        return drone;
    }

    /**
     * 创建新的无人机记录。
     * <p>使用事务管理确保数据完整性，自动设置创建时间和更新时间。</p>
     *
     * @param request 创建请求对象
     * @return 持久化后的无人机实体（包含自动生成的主键）
     */
    @Override
    @Transactional
    public Drone create(DroneCreateRequest request) {
        LocalDateTime now = LocalDateTime.now();
        Drone drone = new Drone();
        // 应用创建请求数据到实体
        applyCreate(drone, request, now);
        // 保存到数据库
        droneRepository.save(drone);
        return drone;
    }

    /**
     * 更新无人机信息。
     * <p>使用事务管理确保数据完整性，自动更新修改时间。</p>
     *
     * @param id      无人机主键
     * @param request 更新请求对象
     * @return 更新后的无人机实体
     * @throws BusinessException 记录不存在时抛出 404，更新失败时抛出 500
     */
    @Override
    @Transactional
    public Drone update(Long id, DroneUpdateRequest request) {
        // 先查询确保记录存在
        Drone existing = getById(id);
        // 更新属性值
        existing.setModelName(request.getModelName());
        existing.setSerialNumber(request.getSerialNumber());
        existing.setManufacturer(request.getManufacturer());
        existing.setWeightKg(request.getWeightKg());
        existing.setMaxFlightMinutes(request.getMaxFlightMinutes());
        existing.setMaxRangeKm(request.getMaxRangeKm());
        existing.setCameraType(request.getCameraType());
        // 状态允许为空（保持原值）
        existing.setStatus(request.getStatus() != null ? request.getStatus() : existing.getStatus());
        existing.setRemark(request.getRemark());
        existing.setUpdatedAt(LocalDateTime.now());
        // 执行更新操作
        if (!droneRepository.update(existing)) {
            throw new BusinessException(500, "更新失败");
        }
        return existing;
    }

    /**
     * 删除无人机记录。
     * <p>使用事务管理确保数据完整性。</p>
     *
     * @param id 无人机主键
     * @throws BusinessException 记录不存在时抛出 404，删除失败时抛出 500
     */
    @Override
    @Transactional
    public void delete(Long id) {
        // 先查询确保记录存在
        getById(id);
        // 执行删除操作
        if (!droneRepository.deleteById(id)) {
            throw new BusinessException(500, "删除失败");
        }
    }

    /**
     * 生成无人机推荐属性。
     * <p>委托属性生成器生成推荐属性，便于后续替换为真实 AI 服务。</p>
     *
     * @return 生成的推荐属性对象
     */
    @Override
    public GeneratedDroneAttributes generateAttributes() {
        return attributeGenerator.generate();
    }

    /**
     * 将创建请求数据应用到实体对象。
     * <p>自动设置创建时间和更新时间，状态默认值为 ACTIVE。</p>
     *
     * @param drone   目标实体对象
     * @param request 创建请求对象
     * @param now     当前时间
     */
    private void applyCreate(Drone drone, DroneCreateRequest request, LocalDateTime now) {
        drone.setModelName(request.getModelName());
        drone.setSerialNumber(request.getSerialNumber());
        drone.setManufacturer(request.getManufacturer());
        drone.setWeightKg(request.getWeightKg());
        drone.setMaxFlightMinutes(request.getMaxFlightMinutes());
        drone.setMaxRangeKm(request.getMaxRangeKm());
        drone.setCameraType(request.getCameraType());
        // 状态默认值为 ACTIVE
        drone.setStatus(request.getStatus() != null ? request.getStatus() : "ACTIVE");
        drone.setRemark(request.getRemark());
        drone.setCreatedAt(now);
        drone.setUpdatedAt(now);
    }
}
