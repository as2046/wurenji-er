package com.md.baseplatform.service;

import com.md.baseplatform.domain.GeneratedDroneAttributes;

/**
 * 无人机属性生成器接口。
 * <p>
 * 定义无人机推荐属性的生成契约，当前实现为基于规则的模拟 AI 生成，
 * 后续可替换为真实的外部 AI 服务（如 OpenAI、阿里云通义千问等）。
 * </p>
 */
public interface DroneAttributeGenerator {

    /**
     * 生成无人机推荐属性。
     * <p>生成符合行业规范的无人机属性建议，包括型号、序列号、厂商、重量、续航等。</p>
     *
     * @return 生成的推荐属性对象
     */
    GeneratedDroneAttributes generate();
}
