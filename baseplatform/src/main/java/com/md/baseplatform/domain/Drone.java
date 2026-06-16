package com.md.baseplatform.domain;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 无人机实体类。
 * <p>
 * 表示无人机的核心数据模型，映射数据库表 `drones`。
 * 包含无人机的基本信息、技术参数和状态管理字段。
 * </p>
 */
@Schema(description = "无人机信息")
public class Drone {

    /**
     * 主键 ID，数据库自动生成
     */
    @Schema(description = "主键", example = "1")
    private Long id;

    /**
     * 型号名称，如 DJI-Mavic-3
     */
    @Schema(description = "型号名称", example = "DJI-Mavic-3")
    private String modelName;

    /**
     * 序列号，唯一标识一台无人机
     */
    @Schema(description = "序列号", example = "SN-20260527-A1B2")
    private String serialNumber;

    /**
     * 厂商名称
     */
    @Schema(description = "厂商", example = "DJI")
    private String manufacturer;

    /**
     * 重量（单位：千克）
     */
    @Schema(description = "重量(kg)", example = "0.92")
    private BigDecimal weightKg;

    /**
     * 最大飞行时间（单位：分钟）
     */
    @Schema(description = "最大飞行时间(分钟)", example = "46")
    private Integer maxFlightMinutes;

    /**
     * 最大航程（单位：公里）
     */
    @Schema(description = "最大航程(km)", example = "15.0")
    private BigDecimal maxRangeKm;

    /**
     * 相机类型描述
     */
    @Schema(description = "相机类型", example = "4K Hasselblad")
    private String cameraType;

    /**
     * 状态：ACTIVE（使用中）/ MAINTENANCE（维护中）/ RETIRED（已退役）
     */
    @Schema(description = "状态：ACTIVE/MAINTENANCE/RETIRED", example = "ACTIVE")
    private String status;

    /**
     * 备注信息
     */
    @Schema(description = "备注")
    private String remark;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public Integer getMaxFlightMinutes() {
        return maxFlightMinutes;
    }

    public void setMaxFlightMinutes(Integer maxFlightMinutes) {
        this.maxFlightMinutes = maxFlightMinutes;
    }

    public BigDecimal getMaxRangeKm() {
        return maxRangeKm;
    }

    public void setMaxRangeKm(BigDecimal maxRangeKm) {
        this.maxRangeKm = maxRangeKm;
    }

    public String getCameraType() {
        return cameraType;
    }

    public void setCameraType(String cameraType) {
        this.cameraType = cameraType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
