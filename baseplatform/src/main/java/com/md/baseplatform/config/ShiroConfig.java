package com.md.baseplatform.config;

import org.apache.shiro.realm.Realm;
import org.apache.shiro.realm.SimpleAccountRealm;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Shiro 安全框架配置类。
 * <p>
 * 参考 RuoYi 框架的安全配置设计，当前为开发环境配置，所有接口均允许匿名访问。
 * 生产环境可扩展为完整的认证授权体系。
 * </p>
 */
@Configuration
public class ShiroConfig {

    /**
     * 创建占位 Realm。
     * <p>满足 Shiro 自动配置的最小要求，当前所有接口均为匿名访问，不实际进行登录验证。</p>
     *
     * @return Realm 实例
     */
    @Bean
    public Realm realm() {
        SimpleAccountRealm realm = new SimpleAccountRealm();
        // 添加测试账户（开发环境使用）
        realm.addAccount("admin", "admin");
        return realm;
    }

    /**
     * 配置 Shiro 过滤链规则。
     * <p>开发环境配置：所有接口均允许匿名访问，便于开发联调。</p>
     *
     * @return 过滤链定义
     */
    @Bean
    public ShiroFilterChainDefinition shiroFilterChainDefinition() {
        DefaultShiroFilterChainDefinition chain = new DefaultShiroFilterChainDefinition();
        // API 接口匿名访问
        chain.addPathDefinition("/api/**", "anon");
        // Swagger UI 匿名访问
        chain.addPathDefinition("/swagger-ui/**", "anon");
        chain.addPathDefinition("/v3/api-docs/**", "anon");
        // 默认规则：其余路径均匿名访问
        chain.addPathDefinition("/**", "anon");
        return chain;
    }
}
