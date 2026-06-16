package com.md.baseplatform.config;

import com.md.baseplatform.interceptor.RequestLoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类。
 * <p>
 * 注册自定义拦截器，扩展 Spring MVC 的请求处理能力。
 * 当前注册了请求日志拦截器，用于记录所有 HTTP 请求信息。
 * </p>
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 注册拦截器。
     * <p>将请求日志拦截器应用到所有请求路径。</p>
     *
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RequestLoggingInterceptor())
                .addPathPatterns("/**");
    }
}
