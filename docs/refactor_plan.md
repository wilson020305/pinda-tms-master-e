# 后端重构计划与现状分析

## 1. 现状概览与问题诊断

经过对 `pd-oms`, `pd-user`, `pd-aggregation`, `pd-resource`, `pd-base` 等核心模块的深度扫描，发现当前后端代码存在架构混乱、功能缺失、Mock数据残留及业务逻辑薄弱等严重问题。

### 1.1 架构层面的问题
*   **微服务边界模糊（伪微服务）**：
    *   `pd-aggregation` 本应作为聚合层（BFF）或网关，通过 Feign Client 调用下游服务。但现状是它直接引入了 `pd-service-oms-domain` 等业务实现包，并配置了 `mybatis-plus` 直接连接数据库。这实际上将其变成了一个巨大的**单体应用**，违背了微服务解耦原则。
*   **功能重叠与模型冲突**：
    *   **司机/车辆管理**：`pd-base` 和 `pd-resource` 两个模块同时存在司机（Driver）和车辆（Truck）的管理逻辑。
        *   `pd-base`: 使用 `PdTruckDriver` 实体。
        *   `pd-resource`: 使用 `Driver` 实体。
    *   这种冗余导致数据源不一致，且维护困难。

### 1.2 功能缺失与 Mock 数据
*   **运输与调度模块瘫痪**：
    *   `pd-aggregation` 中的 `TransportController` 注释掉了对 `IVehicleService`, `IDriverService` 的引用（因依赖缺失）。
    *   目前的 `getDispatchList`, `getAvailableDrivers` 等接口完全返回**硬编码的 JSON Mock 数据**，导致前端无法展示真实数据，调度功能不可用。
*   **客户管理简陋**：
    *   `CustomerController` 没有独立的客户表，仅复用 `User` 表。
    *   **硬编码逻辑**：通过 `username.contains("customer")` 来判断用户是否为客户，缺乏基于角色（Role）的标准化判断。
    *   接口返回格式不统一（手动构建 `Map` vs 统一 `Result` 对象）。


### 1.5 微服务生态与业务完整性
*   **分布式事务 (Seata)**：
    *   系统已集成 Seata，但部分服务默认关闭。在重构核心业务流程（如订单-运单-库存）时，需确保 `@GlobalTransactional` 正确开启，避免数据不一致。
*   **消息队列 (MQ)**：
    *   使用了 Kafka (轨迹) 和 RabbitMQ (调度)，但配置分散。需统一检查 MQ 的生产者/消费者配置，确保消息不丢失。
*   **计费服务**：
    *   `pd-billing` 独立存在，但聚合层算费逻辑分散在 `pd-aggregation` 的 `PriceCalculationServiceImpl` 中，可能导致规则不一致。
*   **司机端/APP端 (`pd-web-driver`)**：
    *   目前 `pd-web-driver` 依赖了 `pd-service-base-api`，但实际应调用 `pd-service-resource-api`（车辆/司机管理）。存在调用老旧接口的风险。

---

## 2. 重构计划（分阶段落地）

### 第一阶段：功能修复与真实化（High Priority）
**目标**：消除 Mock 数据，打通核心业务流程，确保演示与联调无误。

#### 2.1 修复运输/调度模块 (`pd-aggregation` & `pd-dispatch`)
1.  **恢复依赖**：在 `pd-aggregation/pom.xml` 中恢复对 `pd-service-resource-domain` 和 `pd-service-resource-api` 的依赖。
2.  **移除 Mock**：
    *   取消 `TransportController` 中 Service 注入的注释。
    *   重写 `getDispatchList`, `createDispatch` 等方法，调用真实的 Service 接口。
    *   对接 `pd-dispatch` 的智能调度任务结果。
3.  **连通调度服务**：
    *   确认 `pd-dispatch` 服务正常启动并注册到 Nacos。
    *   在 `pd-aggregation` 中通过 Feign Client 调用 `pd-dispatch` 的 `ScheduleJobController` 或相关接口。

#### 2.2 统一资源管理（去重）
1.  **确立单一事实来源**：指定 `pd-resource` 为车辆、司机、车队的唯一管理模块。
2.  **废弃冗余代码**：标记 `pd-base` 中的 `DriverController`, `FleetController` 为 `@Deprecated`，并引导前端调用 `pd-resource` 的接口。
3.  **数据迁移**（如需）：确保数据库表结构以 `pd-resource` 需要的 `pd_auth_resource` 库表为准。
4.  **修正司机端调用**：修改 `pd-web-driver` 的 `pom.xml` 和 Feign Client，将其指向 `pd-resource` 而非 `pd-base`。

#### 2.3 优化客户管理 (`pd-user`)
1.  **规范化查询**：修改 `CustomerController`，通过 `pd_auth_user_role` 表关联查询“普通用户”角色的用户，替代 `username` 字符串匹配。
2.  **统一响应格式**：将手动构建的 `Map` 返回值重构为项目统一的 `R<T>` 或 `PageResponse<T>` 对象。

#### 2.4 安全加固 (`pd-authority`)
1.  **启用验证码**：恢复 `LoginController` 中的验证码校验逻辑。
2.  **移除危险接口**：删除或禁用 `LoginController` 中的 `tokenTx` (GET) 接口。

---

### 第二阶段：架构规范化（Medium Priority）
**目标**：回归微服务架构，降低耦合。

#### 3.1 聚合层解耦与BFF重构
1.  **移除 DB 连接**：将 `pd-aggregation` 中的 `mybatis-plus` 和 `druid` 依赖移除。
2.  **Feign 调用**：将所有直接的 Service 调用（如 `orderService.save()`）改为通过 Feign Client 调用下游微服务（`pd-oms`, `pd-user` 等）。
3.  **合并管理端逻辑**：评估 `pd-web-manager` 与 `pd-aggregation` 的功能重叠，逐步废弃 `pd-web-manager` 中的 Mock 服务，统一指向后端微服务。

#### 3.2 领域模型完善
1.  **订单状态机**：引入状态模式或使用状态机框架，管理 `Order` 的状态流转（创建->调度->运输->签收->归档）。
2.  **客户扩展表**：新增 `pd_customer_info` 表，存储企业客户的专属信息（税号、地址簿、合同期等），与 `pd_auth_user` 一对一关联。
3.  **计费规则统一**：将分散的算费逻辑收归至 `pd-billing` 服务，`pd-aggregation` 仅负责调用。

---

## 3. 详细任务清单 (To-Do List)

### 3.1 依赖与配置修复
- [ ] **pd-aggregation**: 引入 `pd-service-resource-domain` 依赖。
- [ ] **pd-aggregation**: 检查 `application.yml`，确保能连接到 `pd_resource` 对应的数据库。
- [ ] **pd-authority**: 恢复验证码校验，移除 GET 登录接口。
- [ ] **pd-web-driver**: 移除 `pd-service-base-api` 依赖，引入 `pd-service-resource-api`。

### 3.2 代码重构
- [ ] **TransportController**:
    - [ ] 注入 `IVehicleService`, `IDriverService`, `ITaskService`。
    - [ ] 重构 `getAvailableDrivers`：调用 `driverService.findAvailable()`。
    - [ ] 重构 `createDispatch`：实现运单与司机的真实绑定。
- [ ] **CustomerController**:
    - [ ] 重构 `findCustomerPage`：使用 MyBatis-Plus 的联表查询或子查询，根据 Role ID 筛选用户。
    - [ ] 规范化返回值。
- [ ] **OrderServiceImpl**:
    - [ ] 增加 `validateOrder` 逻辑，校验收发货地址有效性。
- [ ] **pd-web-manager**:
    - [ ] 移除 `MockOrderService`，对接 `pd-oms` Feign Client。
- [ ] **pd-web-driver**:
    - [ ] 修改 `CarController` 中的 Feign Client，使其调用 `pd-resource` 提供的接口。

### 3.3 清理工作
- [ ] **pd-base**: 废弃重复的 Controller。
- [ ] **Global**: 全局搜索 "mock", "TODO", "待实现" 关键字，逐一处理。
- [ ] **Global**: 检查 Seata 配置，确保关键事务开启。

