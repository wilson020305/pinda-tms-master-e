# 角色权限体系优化方案与实施计划

## 1. 背景与目标

当前系统角色划分存在模糊地带，特别是“客户”角色的定位不够清晰，缺乏独立的“普通用户”角色。为了提升系统运作效率、明确职能分工并增强数据安全性，需对现有角色体系进行重构。

**主要目标：**
1.  **明确客户角色**：新增“普通用户”角色，专门服务于外部客户，聚焦下单与查询。
2.  **精细化内部管控**：将内部业务人员划分为“普通业务用户”（执行层）和“业务管理员”（管控层）。
3.  **强化系统运维**：明确“系统管理员”职责，专注于基础设施与安全配置。
4.  **数据驱动转型**：通过权限隔离，确保关键业务数据（如运价、报表）的安全与准确性。

## 2. 角色定义与职责划分

| 角色名称 | 角色编码 (`code`) | 用户类型 | 核心职责描述 | 关键业务场景 |
| :--- | :--- | :--- | :--- | :--- |
| **普通用户** | `customer_user` | 外部客户 | 下单、查询、跟踪 | 1. 在线下单<br>2. 订单状态查询<br>3. 货物轨迹跟踪<br>4. 电子回单查看 |
| **普通业务用户** | `business_user` | 内部员工<br>(运营/客服) | 日常执行、基础录入 | 1. 订单录入与修编<br>2. 车辆与司机指派（调度）<br>3. 发车与回单登记<br>4. 基础费用录入 |
| **业务管理员** | `business_admin` | 内部管理<br>(主管/经理) | 核心管控、决策仲裁 | 1. 客户档案终审<br>2. 运价与货物模板维护<br>3. 复杂调度决策与异常仲裁<br>4. 运营报表统计分析 |
| **系统管理员** | `system_admin` | IT运维 | 系统运维、安全审计 | 1. 用户与角色管理<br>2. 数据字典与参数配置<br>3. 操作日志监控<br>4. 基础数据订正 |

## 3. 权限细分矩阵 (Permission Matrix)

### 3.1 普通用户 (`customer_user`)
*   **订单管理**: `order:create` (创建), `order:view` (查看/详情)
*   **运输管理**: `transport:tracking:view` (轨迹跟踪)
*   **运单管理**: `waybill:view` (查看), `waybill:print` (打印面单)
*   **计费管理**: `billing:reconciliation:view` (对账查看)

### 3.2 普通业务用户 (`business_user`)
*   **订单管理**: `order:add` (录入), `order:update` (修编), `order:view` (查看)
*   **运输管理**: `transport:dispatch:view` (调度作业), `transport:tracking:view` (跟踪), `order:dispatch:confirm` (调度确认)
*   **回单管理**: `order:receipt:register` (回单登记)
*   **计费管理**: `order:freight:input` (费用录入), `billing:calculation:view` (费用计算), `billing:payable:view` (应付查看)
*   **客户管理**: `customer:view` (查看), `customer:create` (录入), `customer:update` (编辑), `customer:review:submit` (提交审核)

### 3.3 业务管理员 (`business_admin`)
*   **包含所有 `business_user` 权限** (可选，或作为上级角色)
*   **客户管理**: `customer:review:approve` (审核通过/终审)
*   **价格管理**: `pricing:rate:manage` (运价维护), `pricing:cargo:template:manage` (模板维护)
*   **运输管理**: `transport:exception:handle` (异常处理/仲裁)
*   **报表管理**: `report:view` (报表查看), `report:export` (报表导出)
*   **计费管理**: `billing:payable:approval` (付款审批)

### 3.4 系统管理员 (`system_admin`)
*   **系统管理**: `system:user:manage` (用户), `system:role:manage` (角色), `system:permission:manage` (权限)
*   **配置管理**: `system:dict:manage` (字典), `system:param:manage` (参数)
*   **监控审计**: `system:log:view` (日志)
*   **数据维护**: `system:data:fix` (数据订正)

## 4. 修改实施计划

### 4.1 后端修改 (Backend)
1.  **数据库脚本 (`docs/fix_roles.sql`)**:
    *   更新 `pd_auth_role` 表，确保 4 个角色的定义存在且准确。
    *   清理旧的 `pd_auth_role_authority` 关联数据。
    *   重新插入 `pd_auth_resource` (确保所有细分权限点存在)。
    *   执行授权操作，将资源绑定到对应角色。
2.  **代码枚举 (`pd-oms`)**:
    *   检查 `com.itheima.pinda.enums.UserRoleEnum`，确保枚举值与数据库 `code` 一致。

### 4.2 前端修改 (Frontend - `pd-admin-ui`)
1.  **权限配置 (`src/config/permissions.js`)**:
    *   更新 `ROLE_PERMISSIONS` 对象，明确 4 个角色的权限列表。
    *   确保权限字符串与后端数据库中的 `code` 一致。
2.  **路由配置 (`src/router/index.js`)**:
    *   检查所有路由的 `meta.roles` 配置。
    *   将 `customer_user` 加入到订单列表、详情、轨迹等路由的允许角色中。
    *   将 `business_admin` 独有的页面（如报表、运价配置）仅开放给该角色。
    *   确保 `system_admin` 拥有系统管理页面的独占访问权。

## 5. 验证计划

1.  **普通用户视角**: 登录 `customer_user` 账号，验证只能看到订单创建/列表、轨迹，无法看到调度、报表、系统设置。
2.  **业务人员视角**: 登录 `business_user` 账号，验证可以录入订单、进行调度，但无法修改运价或查看报表。
3.  **管理员视角**: 登录 `business_admin` 账号，验证可以审核客户、查看报表、处理异常。
4.  **系统管理员视角**: 登录 `system_admin` 账号，验证可以管理用户和参数，但业务操作（如调度）是否被限制（可选，通常系统管理员拥有最高权限或仅运维权限，根据需求定）。
