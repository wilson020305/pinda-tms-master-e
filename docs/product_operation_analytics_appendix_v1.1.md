# 品达 TMS 增长数据与埋点附件（全量模块覆盖版）

- 版本：v1.1
- 最后更新时间：2026-01-23
- 适用端：管理后台（pd-admin-ui），可扩展到司机端/快递员端/客户端

## A. 覆盖范围（以现有路由为准）

本附件以管理后台路由为“全量覆盖边界”，并补齐每个模块的：**关键交互点 → 事件字典 → 属性字段 → 指标口径 → 看板字段**。

路由来源：[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js)

**业务模块（增长/交付/留存核心）**
- 工作台：`/dashboard`（[dashboard/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/dashboard/index.vue)）
- 订单管理：`/order/list`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue)）
- 客户管理：`/customer/list`（[Customer.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Customer.js)）
- 运输管理：调度 `/transport/dispatch`、在途 `/transport/tracking`、围栏 `/transport/geofence`（[transport/Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue)，[transport/Tracking.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Tracking.vue)，[transport/Geofence.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Geofence.vue)）
- 计费管理：费用计算 `/billing/calculation`、对账 `/billing/reconciliation`、应付 `/billing/payable`、付款审批 `/billing/payable-approval`（[billing/Calculation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Calculation.vue)，[billing/Reconciliation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Reconciliation.vue)，[billing/PayableList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableList.vue)，[billing/PayableApprovalList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableApprovalList.vue)）
- 报表管理：绩效 `/report/performance`、自定义报表 `/report/custom`（[report.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/report.js)）
- 运单管理：`/waybill/list`、打印 `/waybill/print/:id`（[waybill/Index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/waybill/Index.vue)，[waybill.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/waybill.js)）
- 合作伙伴：`/partner/list`（[Partner.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Partner.js)）
- 货物主数据：`/cargo/list`、分类 `/cargo/category`（[Cargo.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Cargo.js)）

**系统模块（交付复制化与安全合规关键）**
- 系统管理：`/system/user`、`/system/role`、`/system/permission`
- 权限管理：`/auth/*`（角色/权限/用户角色分配）
- 登录：`/login`

## B. 埋点总原则（适配 B2B 增长）

### B1. 命名与层级

- 统一前缀：`tms_`
- 事件结构：`{domain}_{object}_{action}`  
  - domain：dashboard/order/customer/dispatch/tracking/geofence/billing/reconciliation/payable/report/waybill/partner/cargo/system/auth
  - object：page/list/form/detail/dialog
  - action：view/load/search/submit/result/export/status_change/approve/reject/print/error

### B2. 全局公共属性（每个事件都带）

| 字段 | 类型 | 示例 | 说明 |
|---|---|---|---|
| event_id | string | uuid | 事件唯一ID |
| event_time | string | 2026-01-23T10:20:00+08:00 | 事件时间 |
| user_id | string | U10001 | 用户ID |
| user_role | string | admin/dispatcher/finance/cs | 角色（用于分群） |
| org_id | string | 110101001 | 机构/网点ID |
| tenant_id | string | t1 | 多租户（若启用） |
| page_path | string | /order/list | 路由路径 |
| route_name | string | OrderList | 路由名 |
| session_id | string | s_xxx | 会话标识 |
| device_type | string | pc | pc / mobile / miniapp |
| app_version | string | admin-ui@x.y.z | 前端版本号 |
| success | boolean | true | 操作成功/失败 |
| latency_ms | number | 230 | API/动作耗时（可选） |
| error_code | string | 500/timeout | 错误码（可选） |
| error_msg | string | 网络异常 | 错误信息（可选） |

建议在统一请求封装层补齐 `latency_ms/success/error_code`：  
[request.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/utils/request.js)

## C. 事件优先级（全量覆盖中的增长优先）

- P0（必须）：影响转化/激活/续费的关键链路
  - 创建订单成功、分配/调度成功、运单查看/打印、对账导出、付款审批通过/拒绝、看板加载成功率
- P1（重要）：影响效率与留存
  - 搜索/筛选、批量操作、围栏创建、异常/错误态、报表查看/下载
- P2（补充）：治理与合规
  - 用户/角色/权限变更、登录失败、Token 过期、导出审批（若有）

## D. 模块级事件字典（全量覆盖）

> 下列每个模块均给出：接口映射（可选）+ 关键交互点 + 事件字典（建议最小集）。

### D1. 工作台（Dashboard）

接口：`GET /anno/dashboard/data`（[Dashboard.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Dashboard.js#L1-L34)）

关键交互点：页面进入、看板数据加载成功/失败、查看详情点击。

| 事件名 | 触发时机 | 关键属性（除公共属性外） | 预期指标 |
|---|---|---|---|
| tms_dashboard_page_view | 页面进入 | referrer_path | WAU/模块渗透 |
| tms_dashboard_data_load_result | 看板接口返回 | api=/anno/dashboard/data、payload_size | 稳定性/RT |
| tms_dashboard_click_detail | 点击“查看详情” | module=trend/distribution | 引导转化率 |

### D2. 订单管理（Order）

接口映射（已实现）：[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)
- `POST /order/page`、`POST /order/create`、`PUT /order/{id}/status`、`DELETE /order/{id}`、`GET /order/statistics`、`GET /order/export`

关键交互点：搜索（含高级搜索）、列表加载、创建订单、分配订单、删除、批量分配/批量删除、导出。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_order_page_view | 进入订单页 | default_filters | 模块渗透 |
| tms_order_list_load_result | 列表接口返回 | api=/order/page、page、size、total | 列表RT/失败率 |
| tms_order_search_submit | 点击搜索 | filters（orderNo/status/dateRange…） | 搜索使用率 |
| tms_order_advanced_toggle | 高级搜索开关 | state=open/close | 高级功能渗透 |
| tms_order_create_open | 打开创建弹窗 | entry=button | 创建漏斗起点 |
| tms_order_create_submit | 提交创建 | cargo_count、amount | 表单转化 |
| tms_order_create_result | 创建接口返回 | api=/order/create、order_id、order_no | 创建成功率（P0） |
| tms_order_assign_open | 打开分配弹窗 | order_id、current_status | 激活链路 |
| tms_order_status_change_result | 状态更新返回 | api=/order/{id}/status、from_status、to_status | 分配成功率（P0） |
| tms_order_delete_result | 删除接口返回 | api=/order/{id}、order_id | 误删风险 |
| tms_order_batch_assign_result | 批量分配结果 | selected_count | 大客效率 |
| tms_order_export_click | 点击导出 | export_scope=current_filters/all | 价值闭环信号（P0） |

### D3. 客户管理（Customer）

接口映射（已实现）：[Customer.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Customer.js)
- 列表：`GET /gate/user/customer/page`
- 新增：`POST /gate/user/customer`
- 导出：`GET /customer/export`（若网关未统一，需对齐）

关键交互点：列表查询、创建客户、编辑/删除、导出客户。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_customer_page_view | 进入客户页 | | 客户模块渗透 |
| tms_customer_list_load_result | 列表接口返回 | api=/gate/user/customer/page、total | 数据准备效率（激活） |
| tms_customer_create_submit | 新增提交 | has_phone、has_address | 数据质量 |
| tms_customer_create_result | 新增结果 | success、customer_id | 数据准备成功率 |
| tms_customer_export_click | 点击导出 | export_scope | 运营/销售资产 |

### D4. 调度管理（Dispatch）

接口映射（已实现）：[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js)
- `GET/POST /transport-api/dispatch`
- `GET /transport-api/available-orders|available-drivers|available-vehicles`

关键交互点：调度列表加载、打开分配车辆弹窗、加载可用资源、确认分配、编辑调度。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_dispatch_page_view | 进入调度页 | | 调度渗透 |
| tms_dispatch_list_load_result | 列表接口返回 | api=/transport-api/dispatch、records | 稳定性/RT |
| tms_dispatch_available_load_result | 可用资源返回 | api=/transport-api/available-*、counts | 资源池健康度 |
| tms_dispatch_create_submit | 点击确认分配 | order_id、driver_id、vehicle_id | 激活关键动作（P0） |
| tms_dispatch_create_result | 创建调度结果 | dispatch_id、success | 调度成功率（P0） |
| tms_dispatch_update_result | 更新调度结果 | dispatch_id、to_status | 运输推进率 |

### D5. 在途跟踪（Tracking）

当前页面多为前端演示数据（[transport/Tracking.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Tracking.vue)），建议后续对接轨迹服务后统一采集。

关键交互点：刷新、查看轨迹弹窗。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_tracking_page_view | 进入在途页 | | “用得深”信号 |
| tms_tracking_refresh_click | 点击刷新 | | 活跃 |
| tms_tracking_view_dialog_open | 打开轨迹弹窗 | order_no、route | 轨迹查看率（P0-留存） |

### D6. 地理围栏（Geofence）

接口映射（已实现）：[geofence.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/geofence.js)
- `POST /geofence-api/geofence`、`GET /geofence-api/geofence/page`

关键交互点：打开添加围栏弹窗、提交创建、查看详情、删除。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_geofence_page_view | 进入围栏页 | | 高阶能力渗透 |
| tms_geofence_create_open | 打开创建弹窗 | type=circle/polygon/rectangle | 引导率 |
| tms_geofence_create_submit | 提交创建 | type、has_center、radius | 表单质量 |
| tms_geofence_create_result | 创建结果 | api=/geofence-api/geofence、geofence_id | 成功率（P1） |
| tms_geofence_delete_result | 删除结果 | geofence_id | 风险审计 |

### D7. 运单管理（Waybill）

接口映射（已实现）：[waybill.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/waybill.js)
- `POST /transport-order-manager/page` 运单分页
- `GET /transport-order-manager/{id}` 运单详情

页面交互点（已实现）：搜索/重置、刷新、打印、详情跳转（[waybill/Index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/waybill/Index.vue)）

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_waybill_page_view | 进入运单页 | | 履约深度 |
| tms_waybill_list_load_result | 查询结果 | api=/transport-order-manager/page、total | 运单可用性 |
| tms_waybill_search_submit | 点击搜索 | filters（id/orderId/status…） | 运单查询效率 |
| tms_waybill_print_click | 点击打印 | waybill_id | 面单使用率（P0） |
| tms_waybill_detail_click | 点击详情 | waybill_id、to=/transport/dispatch | 运单→调度联动 |

### D8. 费用计算（Billing Calculation）

当前页面为模拟计算（[billing/Calculation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Calculation.vue)），建议后续对接费率/计费服务后统一采集。

关键交互点：填写起终点/重量体积/类型、点击计算、结果展示。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_billing_calc_page_view | 进入费用计算页 | | 价值闭环前置 |
| tms_billing_calc_submit | 点击计算 | origin_filled、dest_filled、weight、volume、cargo_type | 使用渗透 |
| tms_billing_calc_result | 计算完成 | total_price、success | 计费可信度 |

### D9. 对账管理（Reconciliation）

接口映射（已实现）：[reconciliation.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/reconciliation.js)
- `GET /reconciliation/list`、`POST /reconciliation/create`、`PUT /reconciliation/{id}/status`、`GET /reconciliation/export`

页面交互点：搜索、重置、列表加载（[billing/Reconciliation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Reconciliation.vue)）

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_reconciliation_page_view | 进入对账页 | | 财务闭环渗透 |
| tms_reconciliation_list_load_result | 列表返回 | api=/reconciliation/list、count | 对账效率 |
| tms_reconciliation_search_submit | 点击搜索 | status、date_range | 运营效率 |
| tms_reconciliation_export_click | 点击导出 | api=/reconciliation/export | 价值闭环（P0） |
| tms_reconciliation_status_change_result | 状态更新返回 | id、to_status、success | 异常闭环率 |

### D10. 应付账款（Payable）

接口映射（已实现）：[payable.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/payable.js)
- `GET /payable/records`、`POST /payable/approval`（发起审批）

页面交互点：筛选、勾选记录、发起审批（[billing/PayableList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableList.vue)）

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_payable_page_view | 进入应付页 | | 财务渗透 |
| tms_payable_list_load_result | 列表返回 | api=/payable/records、total | 稳定性 |
| tms_payable_select_change | 勾选变化 | selected_count | 审批转化 |
| tms_payable_approval_open | 打开发起审批弹窗 | selected_count | 审批漏斗起点 |
| tms_payable_approval_submit | 提交审批 | record_ids_count、expected_pay_date | 财务闭环（P0） |
| tms_payable_approval_result | 审批提交结果 | api=/payable/approval、success | 成功率（P0） |

### D11. 付款审批（Payable Approval）

接口映射：同 [payable.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/payable.js)
- `GET /payable/approvals`、`POST /payable/approval/{id}/approve`、`POST /payable/approval/{id}/reject`

页面交互点：列表筛选、通过/拒绝、抽屉详情审批意见（[billing/PayableApprovalList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableApprovalList.vue)）

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_payable_approval_page_view | 进入审批页 | | 财务执行 |
| tms_payable_approval_list_load_result | 列表返回 | api=/payable/approvals、total | 稳定性 |
| tms_payable_approval_action_submit | 点击通过/拒绝 | action=approve/reject、approval_id | 关键闭环（P0） |
| tms_payable_approval_action_result | 接口返回 | api=/payable/approval/{id}/*、success | 审批成功率（P0） |

### D12. 报表管理（Report）

接口映射（已实现）：[report.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/report.js)
- `GET /report/performance`、`GET /report/region-stats`、`GET /report/revenue-analysis`、`GET /report/order-trends`、`POST /report`

关键交互点：选择时间范围、查看报表、创建自定义报表、导出/下载（若页面支持）。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_report_performance_view | 进入绩效页 | | 运营决策渗透 |
| tms_report_load_result | 报表接口返回 | api=/report/*、latency_ms | 报表性能 |
| tms_report_create_submit | 创建自定义报表 | metric_count、filters | 高阶使用 |

### D13. 合作伙伴管理（Partner）

接口映射（已实现）：[Partner.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Partner.js)
- `GET /partner/page`（兼容 `/partner/list`）、`POST /partner`、`GET /partner/export`

关键交互点：列表查询、创建/编辑合作伙伴、状态更新、导出。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_partner_page_view | 进入伙伴页 | | 生态/结算基础 |
| tms_partner_list_load_result | 列表返回 | api=/partner/page、total | 数据准备效率 |
| tms_partner_create_result | 创建结果 | partner_type、success | 供给侧完善 |
| tms_partner_export_click | 导出 | | 运营资产 |

### D14. 货物主数据（Cargo）

接口映射（已实现）：[Cargo.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Cargo.js)
- `GET /cargo/page`、`POST /cargo`、`PUT /cargo/{id}`、`DELETE /cargo/{id}`、`GET /cargo/export`、`POST /cargo/import`
- 分类：`GET /cargo/category/page`、`POST /cargo/category`

关键交互点：列表查询、新增/编辑/删除、导入/导出、分类维护、生成编码/条码/二维码。

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_cargo_page_view | 进入货物页 | | 数据准备深度 |
| tms_cargo_list_load_result | 列表返回 | api=/cargo/page、total | 数据准备效率 |
| tms_cargo_create_result | 创建结果 | cargo_type、success | 数据质量 |
| tms_cargo_import_result | 导入结果 | api=/cargo/import、success、rows | 上线效率（P0-交付） |
| tms_cargo_export_click | 导出 | api=/cargo/export | 运营资产 |
| tms_cargo_code_generate_click | 生成编码/条码/二维码 | kind=code/barcode/qrcode | 工具使用率 |

### D15. 系统管理 / 权限管理（System/Auth）

该模块不直接产生业务订单，但对“可复制交付、合规与风险控制”至关重要。

关键交互点：
- 登录成功/失败、Token 过期（[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js#L428-L456)）
- 用户/角色/权限变更（系统治理）

| 事件名 | 触发时机 | 关键属性 | 预期指标 |
|---|---|---|---|
| tms_auth_login_result | 登录返回 | success、error_code | 登录成功率 |
| tms_auth_token_expired | 401处理 | redirect=/login | 会话健康 |
| tms_system_user_change_result | 用户新增/编辑/禁用 | action=create/update/disable | 安全审计 |
| tms_system_role_change_result | 角色变更 | role_id、perm_count | 权限治理 |
| tms_system_permission_change_result | 权限变更 | resource_id、action | 合规审计 |

## E. 全量指标口径（模块→增长→续费）

### E1. 北极星指标（管理后台）

建议：**周活跃企业数（WAU-Company）× 周履约订单量（Fulfilled Orders）**  
其中履约订单量建议按“订单状态推进到关键节点”的事件/状态统计（创建→分配→运单→签收/完成）。

### E2. 模块级 KPI（全量覆盖的统一口径）

| 模块 | 指标 | 口径（事件/接口） | 目标（示例） |
|---|---|---|---|
| 工作台 | 看板加载成功率 | tms_dashboard_data_load_result.success | > 99% |
| 订单 | 创建成功率 | tms_order_create_result.success / tms_order_create_submit | > 85% |
| 调度 | 分配成功率 | tms_dispatch_create_result.success / tms_dispatch_create_submit | > 80% |
| 运单 | 运单打印渗透 | tms_waybill_print_click / WAU | > 30% |
| 对账 | 导出渗透 | tms_reconciliation_export_click / WAU | > 20% |
| 应付审批 | 审批闭环率 | approve/reject 结果数 / 审批提交数 | > 90% |
| 货物主数据 | 导入成功率 | tms_cargo_import_result.success | > 95% |
| 系统治理 | 401占比 | tms_auth_token_expired / page_view | < 1% |

### E3. 激活口径（7日首单跑通）

企业在 7 天内完成：
- 至少 1 次 `tms_order_create_result.success=true`
- 至少 1 次 `tms_dispatch_create_result.success=true` 或 `tms_order_status_change_result.to_status=已分配`
- 至少 1 次运单查询/打印（可选增强）：`tms_waybill_list_load_result` 或 `tms_waybill_print_click`

## F. 看板字段清单（全量模块）

### F1. 增长/销售看板（漏斗）

- MQL/SQL/Demo/试用/成交：来自 CRM 或表单系统（建议与事件系统通过 `company_id` 对齐）
- 试用激活：TTV、7日激活率、关键链路失败点 Top
- 成交促进：ROI 报告生成次数、打印面单渗透、对账导出渗透

### F2. 客户成功看板（续费/扩容）

- Health Score（分项：订单/调度/运单/对账/稳定性）
- 风险客户名单（7日活跃下降、关键事件下降、错误率上升）
- 扩容线索（对账/应付审批高频、运单打印高频、用户数增长）

### F3. 产品/研发看板（稳定性与体验）

- API：RT p95、错误率、超时率（按模块接口聚合）
- 体验：表单校验失败字段 Top、搜索无结果占比、批量操作失败率

## G. 技术落地建议（全量模块统一采集）

### G1. 前端统一采集位置（建议）

- 路由层：进入页面统一上报 `*_page_view`
- 请求层：axios 拦截器统一上报 `*_load_result`（含 `api/latency_ms/success/error_code`）
- 组件层：按钮点击/弹窗提交上报 `*_submit/*_click`

现有请求封装位置：[request.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/utils/request.js)

### G2. 后端采集接口（建议最小实现）

建议新增“事件采集接口”，可先落到聚合服务：
- `POST /analytics/event`：支持单条/批量上报（JSON）
- 落库：`tms_event_log(event_id,event_time,user_id,org_id,tenant_id,event_name,props_json,success,latency_ms,created_at)`

## H. 版本说明

- v1.0（已存档）：覆盖 Dashboard / Order / Dispatch 三个核心模块的最小可行集
- v1.1（本文件）：按路由“全量模块覆盖”，并补齐计费/对账/应付审批/运单/货物/伙伴/系统治理等增长关键闭环

