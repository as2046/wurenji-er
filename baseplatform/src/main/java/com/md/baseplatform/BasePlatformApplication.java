package com.md.baseplatform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 无人机信息管理平台启动类。
 * <p>
 * 基于 Spring Boot 2.7 构建的企业级无人机信息管理系统，提供完整的 CRUD 功能
 * 和 AI 辅助属性生成能力。系统采用四层架构设计，支持多数据库切换（SQLite/MySQL/SQL Server）。
 * </p>
 * <p>功能特性：</p>
 * <ul>
 *     <li>无人机信息的增删改查</li>
 *     <li>分页查询与关键字搜索</li>
 *     <li>AI 辅助属性推荐生成</li>
 *     <li>RESTful API 接口规范</li>
 *     <li>Swagger API 文档自动生成</li>
 * </ul>
 */
@SpringBootApplication
@MapperScan("com.md.baseplatform.repository.mapper")
public class BasePlatformApplication {

    /**
     * 应用程序入口方法。
     * <p>启动时自动创建数据存储目录，确保 SQLite 数据库文件有存储位置。</p>
     *
     * @param args 命令行启动参数
     * @throws IOException 创建数据目录失败时抛出
     */
    public static void main(String[] args) throws IOException {
        // 确保数据目录存在，用于存放 SQLite 数据库文件
        Files.createDirectories(Paths.get("data"));
        // 启动 Spring Boot 应用
        SpringApplication.run(BasePlatformApplication.class, args);
    }
}
