# 修复方案与联调计划（按优先级落地）

## P0 已落地修复

### 订单核心链路（后端真实化）

- 订单详情、订单列表、订单编号查询改为数据库查询  
  证据：[OrderServiceImpl.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java)
- 更新状态/取消/删除订单改为数据库更新  
  证据：[OrderServiceImpl.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java)
- 新增订单更新接口 `PUT /order/{id}`  
  证据：[OrderController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/controller/OrderController.java)
- 订单快递单号字段映射补齐  
  证据：[OrderMapper.xml](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/resources/mapper/OrderMapper.xml)
- Oms 模块增加 Mapper 扫描，保证数据库访问稳定  
  证据：[OmsApplication.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/OmsApplication.java)

## P0 联调计划（立即执行）

### 订单链路联调

- 前端调用 `POST /order/page`：验证分页筛选与角色数据视野  
  入口：[order.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)
- 前端调用 `GET /order/{id}`：验证详情数据一致性  
  入口：[order.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)
- 前端调用 `PUT /order/{id}/status`：验证状态更新与快递单号  
  入口：[order.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)
- 前端调用 `PUT /order/{id}`：验证订单更新  
  入口：[order.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)
- 前端调用 `DELETE /order/{id}`：验证软删除  
  入口：[order.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)

## P1 已落地修复

### 客户管理真实化

- 前端接口路由与后端服务路径统一  
  入口：[Customer.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Customer.js)
- 前端移除模拟数据回退与模拟删除  
  入口：[CustomerList.vue](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue)

### 仪表台数据真实化

- 后端趋势/分布/任务统计改为真实订单数据计算  
  入口：[DashboardController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/DashboardController.java)
- 前端兜底数据改为零值/空数组  
  入口：[dashboard/index.vue](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/dashboard/index.vue)

## P2 部分已落地

### 角色与权限一致性

- 清理前端旧角色回退数据  
  入口：[RoleManagement.vue](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/system/RoleManagement.vue), [UserManagement.vue](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/system/UserManagement.vue)
- 权限码与后端统一的 `system:*:manage` 体系落到后端接口层  
  入口：[permissions.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/config/permissions.js), [PermissionInterceptor.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-authority/pd-apps/pd-auth/pd-auth-server/src/main/java/com/itheima/pinda/authority/interceptor/PermissionInterceptor.java)
- system:dict:manage / system:param:manage / system:data:fix 已落地到聚合服务接口  
  入口：[DictionaryController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/DictionaryController.java), [SystemParamController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/SystemParamController.java), [DataFixController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-aggregation/src/main/java/com/itheima/pinda/controller/DataFixController.java)
- 系统参数与数据维护任务设计说明  
  入口：[system_param_data_fix.md](file:///d:/pinda-tms-master-e/pinda-tms-master-e/docs/system_param_data_fix.md)

### 安全与合规

- 客户默认密码改为随机生成并返回临时密码  
  入口：[CustomerController.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-user/src/main/java/com/itheima/pinda/controller/CustomerController.java)
- 订单删除/取消/状态变更增加服务端存在性与删除态校验  
  入口：[OrderServiceImpl.java](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-oms/src/main/java/com/itheima/pinda/service/impl/OrderServiceImpl.java)

## 联调环境配置清单

- 前端 baseURL：`VUE_APP_BASE_API` 指向网关或聚合服务  
  入口：[request.js](file:///d:/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/utils/request.js)
- 服务端启动顺序建议：pd-user → pd-oms → pd-aggregation → pd-gateway  
- 订单库表 `pd_order` 需包含 `express_no` 字段  
  入口：[pinda_tms.sql](file:///d:/pinda-tms-master-e/pinda-tms-master-e/database/pinda_tms.sql#L620-L671)
