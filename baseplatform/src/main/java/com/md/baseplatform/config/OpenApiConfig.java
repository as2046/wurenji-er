package com.md.baseplatform.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI (Swagger) 文档全局配置类。
 * <p>
 * 配置 API 文档的基本信息，包括标题、版本、描述、联系方式和许可证信息。
 * 启用后可通过 http://localhost:8080/swagger-ui.html 访问 API 文档。
 * </p>
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "无人机信息管理平台 API",
                version = "1.0.0",
                description = "无人机 CRUD、属性生成等接口（参考 RuoYi 统一响应结构）",
                contact = @Contact(name = "baseplatform"),
                license = @License(name = "Apache 2.0")
        )
)
public class OpenApiConfig {
}
