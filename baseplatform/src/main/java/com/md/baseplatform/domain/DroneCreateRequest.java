package com.md.baseplatform.domain;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * 创建无人机请求。
 */
@Schema(description = "创建无人机请求体")
public class DroneCreateRequest {

    @Schema(description = "型号名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "DJI-Mavic-3")
    @NotBlank(message = "型号不能为空")
    @Size(max = 100, message = "型号长度不能超过100")
    private String modelName;

    @Schema(description = "序列号", requiredMode = Schema.RequiredMode.REQUIRED, example = "SN-20260527-A1B2")
    @NotBlank(message = "序列号不能为空")
    @Size(max = 64, message = "序列号长度不能超过64")
    private String serialNumber;

    @Schema(description = "厂商", example = "DJI")
    @Size(max = 100)
    private String manufacturer;

    @Schema(description = "重量(kg)", example = "0.92")
    private BigDecimal weightKg;

    @Schema(description = "最大飞行时间(分钟)", example = "46")
    private Integer maxFlightMinutes;

    @Schema(description = "最大航程(km)", example = "15.0")
    private BigDecimal maxRangeKm;

    @Schema(description = "相机类型", example = "4K Hasselblad")
    @Size(max = 100)
    private String cameraType;

    @Schema(description = "状态", example = "ACTIVE")
    @Size(max = 32)
    private String status;

    @Schema(description = "备注")
    @Size(max = 500)
    private String remark;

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
}
