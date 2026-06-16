package com.md.baseplatform.config;

import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

/**
 * MyBatis 多数据库方言配置。
 */
@Configuration
public class MybatisConfig {

    /**
     * 根据 JDBC 驱动识别数据库类型，供 Mapper XML 中 databaseId 分支使用。
     *
     * @return 数据库 ID 提供器
     */
    @Bean
    public DatabaseIdProvider databaseIdProvider() {
        VendorDatabaseIdProvider provider = new VendorDatabaseIdProvider();
        Properties properties = new Properties();
        properties.setProperty("SQLite", "sqlite");
        properties.setProperty("MySQL", "mysql");
        properties.setProperty("Microsoft SQL Server", "sqlserver");
        provider.setProperties(properties);
        return provider;
    }
}
