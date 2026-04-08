# 系统不完善点审计报告（初版）

## 概览

- 本报告基于代码逐项审阅与交叉核对，覆盖后端业务实现、前端数据与交互、前后端契约一致性、权限与路由控制、测试与交付文档。
- 结论：系统存在大量模拟数据、接口未实现或未联调、权限与角色模型不一致、路由/菜单仍处于临时阶段，需集中修复以达成可交付状态。

## 后端不完善点

### 1. 订单核心接口仍使用模拟数据或空实现

- 订单详情返回硬编码示例数据，未从数据库加载真实记录。  
  证据：[OrderServiceImpl.java:L85-L117](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java#L85-L117)
- 更新订单状态、取消订单、删除订单均为“返回 true”的空实现，未进行数据库操作。  
  证据：[OrderServiceImpl.java:L141-L191](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java#L141-L191)
- 根据客户ID与订单号的查询均返回模拟对象或列表。  
  证据：[OrderServiceImpl.java:L148-L177](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java#L148-L177)

### 2. 订单统计与用户关联存在临时逻辑

- 用户订单接口使用 `current_user` 占位，未接入真实身份来源。  
  证据：[OrderController.java:L138-L147](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderController.java#L138-L147)
- 全局统计接口明确标注“待实现”。  
  证据：[OrderController.java:L266-L279](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderController.java#L266-L279)
- 订单状态统计返回固定模拟数据。  
  证据：[OrderStatusController.java:L179-L207](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderStatusController.java#L179-L207)

### 3. Oms 模块未扫描 Mapper 与配置，存在启动即失败风险

- 仅扫描 controller/service/health，未包含 mapper/config/utils 等包，导致 Mapper 可能无法注入。  
  证据：[OmsApplication.java:L6-L14](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/OmsApplication.java#L6-L14)

### 4. 客户模块后端为简化实现，具备明显不可交付特征

- 客户查询直接在内存中过滤用户表，无数据库分页/索引策略。  
  证据：[CustomerController.java:L36-L83](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-user/src/main/java/com/itheima/pinda/controller/CustomerController.java#L36-L83)
- 新增客户默认密码写死为 `123456`，缺少安全策略。  
  证据：[CustomerController.java:L117-L123](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-user/src/main/java/com/itheima/pinda/controller/CustomerController.java#L117-L123)

### 5. 仪表台后端数据仍大量固定值

- 仅统计订单数量为真实数据，趋势/分布/任务均为固定数组。  
  证据：[DashboardController.java:L100-L120](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/DashboardController.java#L100-L120)
- OrderMapper 未注入时会退回默认统计，表明缺少完整链路校验。  
  证据：[DashboardController.java:L41-L96](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/DashboardController.java#L41-L96)

## 前端不完善点

### 1. 客户管理存在大量模拟数据与假操作

- 失败后退回模拟列表并生成虚构客户数据。  
  证据：[CustomerList.vue:L130-L195](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue#L130-L195)
- 删除、导出均为“模拟操作”，未对接后端。  
  证据：[CustomerList.vue:L233-L239](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue#L233-L239), [CustomerList.vue:L317-L335](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue#L317-L335)

### 2. 订单批量操作仍为前端模拟

- 批量分配与批量删除均为 setTimeout/本地数组操作，未调用后端接口。  
  证据：[order/index.vue:L2553-L2634](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2553-L2634)

### 3. 仪表台默认展示固定数据

- 当接口异常或无效时，直接使用硬编码统计与分布数据。  
  证据：[dashboard/index.vue:L334-L423](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/dashboard/index.vue#L334-L423)

### 4. 系统管理页面存在默认数据回退

- 用户/角色管理在 API 失败时使用硬编码示例数据，且角色码为旧体系。  
  证据：[UserManagement.vue:L130-L173](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/system/UserManagement.vue#L130-L173), [RoleManagement.vue:L140-L185](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/system/RoleManagement.vue#L140-L185)

### 5. 菜单路由仍依赖临时数据

- store 中明确标注“临时路由数据，用于开发阶段显示菜单”。  
  证据：[account.js:L7-L60](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/store/modules/account.js#L7-L60)

## 前后端联调与契约不一致

### 1. 订单接口路径与能力不对齐

- 前端请求存在 `/order/{id}` 更新接口，但后端无对应 `PUT /order/{id}` 实现。  
  证据：[api/order.js:L30-L36](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L30-L36), [OrderController.java:L156-L226](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderController.java#L156-L226)
- 前端存在 `/order/export` 导出接口，但后端未实现。  
  证据：[api/order.js:L71-L78](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L71-L78), [OrderController.java:L230-L313](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderController.java#L230-L313)

### 2. 客户接口依赖网关路径，仓库内未发现配置

- 前端调用 `/gate/user/customer/page` 等网关路径。  
  证据：[Customer.js:L6-L13](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Customer.js#L6-L13)
- 后端实际提供 `/customer/page`，未见网关映射配置，导致联调需额外网关支持。  
  证据：[CustomerController.java:L18-L33](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-user/src/main/java/com/itheima/pinda/controller/CustomerController.java#L18-L33)

### 3. 角色模型不一致

- 前端角色回退仍使用 ADMIN/DISPATCHER/CUSTOMER，后端已切换 business_user/business_admin/system_admin。  
  证据：[RoleManagement.vue:L156-L183](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/system/RoleManagement.vue#L156-L183)

## 权限与安全性问题

### 1. 订单操作权限未与后端强制联动

- 订单批量操作为前端模拟，后端没有权限校验与持久化链路。  
  证据：[order/index.vue:L2553-L2634](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2553-L2634)

### 2. 客户默认密码弱且未强制修改

- 后端新增客户默认密码固定为 123456，未体现密码策略与重置流程。  
  证据：[CustomerController.java:L117-L123](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-user/src/main/java/com/itheima/pinda/controller/CustomerController.java#L117-L123)

## 测试与交付风险

- 前端大量业务模块依赖模拟数据或回退逻辑，尚未能以真实数据验证。  
  证据：[CustomerList.vue:L130-L195](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue#L130-L195), [dashboard/index.vue:L334-L423](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/dashboard/index.vue#L334-L423)
- 后端订单服务关键逻辑未完成，无法通过接口联调验证完整流程。  
  证据：[OrderServiceImpl.java:L85-L191](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java#L85-L191)

## 结论与优先级建议

1. **P0：补齐订单核心链路**  
   完成订单查询/详情/状态更新/取消/删除的数据库实现，并修复前端与后端接口对齐。
2. **P0：联通客户管理真实数据**  
   统一客户 API 路由与网关配置，移除前端模拟数据与假操作。
3. **P1：仪表台数据真实化**  
   将趋势/分布/任务统计改为后端真实计算，移除前端默认数据兜底。
4. **P1：角色与权限体系统一**  
   清除旧角色码回退数据，确保前后端角色编码一致。
5. **P2：补齐系统管理与安全策略**  
   客户默认密码策略、权限校验、日志审计、导出等能力完善。
