package com.md.baseplatform.domain;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * AI 生成的无人机推荐属性。
 */
@Schema(description = "AI 生成的无人机推荐属性")
public class GeneratedDroneAttributes {

    @Schema(description = "推荐型号", example = "DJI-Mavic-3-4821")
    private String modelName;

    @Schema(description = "推荐序列号", example = "SN-20260527-A1B2C3")
    private String serialNumber;

    @Schema(description = "推荐厂商", example = "DJI")
    private String manufacturer;

    @Schema(description = "推荐重量(kg)", example = "0.92")
    private BigDecimal weightKg;

    @Schema(description = "推荐续航(分钟)", example = "46")
    private Integer maxFlightMinutes;

    @Schema(description = "推荐航程(km)", example = "15.0")
    private BigDecimal maxRangeKm;

    @Schema(description = "推荐相机", example = "4K Hasselblad")
    private String cameraType;

    @Schema(description = "推荐状态", example = "ACTIVE")
    private String status;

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
}
