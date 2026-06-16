# 无人机信息管理 技术设计文档

> **关联需求**：[drone-management-spec.md](../01-product-specs/drone-management-spec.md)  
> **文档状态**：已确认  
> **创建时间**：2026-05-27  
> **最后更新**：2026-05-27  
> **负责人**：@dev

---

## 概述

在 `baseplatform` 子项目中，基于 Spring Boot 2.7.x、MyBatis、Druid、Shiro 实现无人机 CRUD；接口与实现分属不同包（`service` / `service.impl`、`repository` / `repository.impl`）；请求日志由独立 `interceptor` 包中的拦截器完成。属性生成由 `DroneAttributeGenerator` 提供可替换实现，后续可接入真实 AI API。

---

## 架构设计

### 组件关系图

```mermaid
graph TD
    Vue["Vue3 + Bootstrap 页面"] --> DroneController
    DroneController --> IDroneService
    IDroneService --> DroneServiceImpl
    DroneServiceImpl --> DroneRepository
    DroneServiceImpl --> DroneAttributeGenerator
    DroneRepository --> DroneRepositoryImpl
    DroneRepositoryImpl --> DroneMapper
    DroneMapper --> DB[("SQLite / MySQL / SQL Server")]
    RequestLoggingInterceptor --> DroneController
```

### 数据流向

1. 浏览器或 API 客户端请求 `DroneController`
2. Controller 校验 DTO，调用 `IDroneService`
3. Service 调用 `DroneRepository`（实现类委托 MyBatis `DroneMapper`）
4. 返回 `AjaxResult` 统一响应（参考 RuoYi）

---

## 接口定义

**基础路径**：`/api/drones`

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/drones` | 分页列表（keyword, pageNum, pageSize） |
| GET | `/api/drones/{id}` | 详情 |
| POST | `/api/drones` | 创建 |
| PUT | `/api/drones/{id}` | 更新 |
| DELETE | `/api/drones/{id}` | 删除 |
| GET | `/api/drones/generate-attributes` | AI 生成推荐属性 |

---

## 数据模型

### 实体 `Drone`（表 `uav_drone`）

| 字段名 | Java 类型 | 说明 |
|--------|-----------|------|
| id | Long | 主键 |
| modelName | String | 型号名称 |
| serialNumber | String | 序列号 |
| manufacturer | String | 厂商 |
| weightKg | BigDecimal | 重量 kg |
| maxFlightMinutes | Integer | 最大飞行时间（分钟） |
| maxRangeKm | BigDecimal | 最大航程 km |
| cameraType | String | 相机类型 |
| status | String | 状态：ACTIVE/MAINTENANCE/RETIRED |
| remark | String | 备注 |
| createdAt | LocalDateTime | 创建时间 |
| updatedAt | LocalDateTime | 更新时间 |

---

## 技术选型

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 2.7.18 | 应用框架（req1 指定 2.2.x，采用 2.7 LTS） |
| Apache Shiro | 1.7.1 | 安全框架骨架 |
| MyBatis | 3.5.13 | ORM |
| Druid | 1.2.20 | 连接池 |
| Hibernate Validator | 6.2.5 | 参数校验 |
| Vue | 3.x CDN | 前端 |
| Bootstrap | 3.3.7 | UI |

### 多数据库切换

`application.yml` 默认 `spring.profiles.active=sqlite`，另有 `application-mysql.yml`、`application-sqlserver.yml`，通过 Druid + JDBC URL 切换。

---

## 包结构

```
com.md.baseplatform
├── config
├── common
├── exception
├── interceptor          ← req1 独立拦截器包
├── controller
├── service              ← 接口
├── service.impl         ← 实现
├── domain
├── repository           ← 接口
└── repository.impl      ← 实现（委托 Mapper）
```

---

## 测试策略

| 测试类型 | 测试类 | 覆盖场景 |
|----------|--------|----------|
| Service 单元测试 | `DroneServiceImplTest` | CRUD、生成属性 |
| Controller 切片测试 | `DroneControllerTest` | 状态码、校验 |

---

## 变更记录

| 版本 | 日期 | 变更内容 | 变更人 |
|------|------|----------|--------|
| v1.0 | 2026-05-27 | 初始版本 | @dev |
