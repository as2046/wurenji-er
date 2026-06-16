package com.md.baseplatform.service.impl;

import com.md.baseplatform.domain.GeneratedDroneAttributes;
import com.md.baseplatform.service.DroneAttributeGenerator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 基于规则的无人机属性生成器实现。
 * <p>
 * 使用预定义的规则和随机算法生成无人机推荐属性，模拟 AI 推荐效果。
 * 生成的属性包括：厂商、型号名称、序列号、重量、续航时间、最大航程、相机类型等。
 * </p>
 * <p>设计意图：便于后续替换为真实的外部 AI 服务，保持接口契约不变。</p>
 */
@Service
public class RuleBasedDroneAttributeGenerator implements DroneAttributeGenerator {

    /**
     * 可选厂商列表（无人机行业主流品牌）
     */
    private static final String[] MANUFACTURERS = {"DJI", "Autel", "Parrot", "Skydio", "Yuneec"};

    /**
     * 可选相机类型列表
     */
    private static final String[] CAMERAS = {"4K Hasselblad", "8K Wide", "Thermal Dual", "RGB + LiDAR"};

    /**
     * 型号前缀列表（常见无人机系列命名）
     */
    private static final String[] PREFIXES = {"Mavic", "Air", "Mini", "Matrice", "Evo"};

    /**
     * 生成无人机推荐属性。
     * <p>使用随机算法生成符合行业规范的无人机属性：</p>
     * <ul>
     *     <li>厂商：从预定义列表中随机选择</li>
     *     <li>型号名称：厂商+系列前缀+数字后缀</li>
     *     <li>序列号：SN-日期-随机字符</li>
     *     <li>重量：0.25-8.5 kg</li>
     *     <li>续航时间：18-55 分钟</li>
     *     <li>最大航程：5-30 km</li>
     *     <li>相机类型：从预定义列表中随机选择</li>
     *     <li>状态：默认 ACTIVE</li>
     * </ul>
     *
     * @return 生成的推荐属性对象
     */
    @Override
    public GeneratedDroneAttributes generate() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        // 随机选择厂商和型号前缀
        String manufacturer = MANUFACTURERS[random.nextInt(MANUFACTURERS.length)];
        String prefix = PREFIXES[random.nextInt(PREFIXES.length)];
        // 生成数字后缀
        int suffix = random.nextInt(1000, 9999);
        // 生成序列号（日期+随机字符）
        String datePart = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String token = UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        // 构建属性对象
        GeneratedDroneAttributes attrs = new GeneratedDroneAttributes();
        attrs.setManufacturer(manufacturer);
        attrs.setModelName(manufacturer + "-" + prefix + "-" + suffix);
        attrs.setSerialNumber("SN-" + datePart + "-" + token);
        // 重量范围：0.25-8.5 kg，保留2位小数
        attrs.setWeightKg(BigDecimal.valueOf(random.nextDouble(0.25, 8.5)).setScale(2, RoundingMode.HALF_UP));
        // 续航时间：18-55 分钟
        attrs.setMaxFlightMinutes(random.nextInt(18, 55));
        // 最大航程：5-30 km，保留1位小数
        attrs.setMaxRangeKm(BigDecimal.valueOf(random.nextDouble(5, 30)).setScale(1, RoundingMode.HALF_UP));
        // 随机选择相机类型
        attrs.setCameraType(CAMERAS[random.nextInt(CAMERAS.length)]);
        attrs.setStatus("ACTIVE");
        return attrs;
    }
}
