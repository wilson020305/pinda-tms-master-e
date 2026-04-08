# 品达 TMS 增长数据与埋点附件（页面级清单 + Schema + 示例）

- 版本：v1.2
- 最后更新时间：2026-01-23
- 适用端：管理后台（pd-admin-ui）；后续可同口径扩展到司机端/快递员端/客户端

## 0. 本附件解决什么问题

- 运营侧：把“增长建议”落成可统计、可复盘的指标与看板字段
- 产品侧：把“体验改进”落成可验证的 A/B 或前后对比指标
- 研发侧：把“埋点接入”落成统一 Schema、统一事件字典与落点清单

本附件在 v1.1 “模块全量覆盖”的基础上，进一步细化到“页面级/控件级事件落点”，并提供可直接交付研发的：

1. 事件 JSON Schema（[product_operation_event_schema_v1.0.json](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/docs/product_operation_event_schema_v1.0.json)）
2. 事件示例（JSONL）（[product_operation_event_examples_v1.0.jsonl](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/docs/product_operation_event_examples_v1.0.jsonl)）

## 1. 埋点命名与公共属性（统一规范）

### 1.1 事件命名

- 前缀：`tms_`
- 结构：`{domain}_{object}_{action}`
- 例：`tms_order_create_submit`、`tms_payable_approval_action_result`

### 1.2 公共属性（每条事件必须携带）

参考 Schema：`event_id/event_time/event_name/page_path/route_name/device_type/success/props` 为必填。

建议补齐：
- `user_id/user_role/org_id/tenant_id`：用于分群、权限、归因
- `latency_ms/error_code/error_msg`：用于稳定性与体验诊断
- `session_id/app_version/referrer_path`：用于漏斗与回溯

## 2. 页面级埋点清单（按现有路由与真实代码落点）

路由来源：[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js)

说明：
- “触发点（代码）”尽量引用到现有函数/按钮，便于研发直接落点
- “关键 props”只列最小集，研发可按需要补充

### 2.1 工作台 /dashboard（Dashboard）

页面实现：[dashboard/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/dashboard/index.vue)
接口实现：[Dashboard.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Dashboard.js)

| 事件名 | 触发点（代码/交互） | success 判定 | 关键 props（建议） | 指标用途 |
|---|---|---|---|---|
| tms_dashboard_page_view | 路由进入（router.afterEach） | true | referrer_path | 活跃/模块渗透 |
| tms_dashboard_data_load_result | 看板请求返回（GET /anno/dashboard/data） | code==200/0 | api, payload_size | 稳定性/RT |
| tms_dashboard_alert_close | 关闭网络提示/错误提示 | true | alert_type | 体验诊断 |

### 2.2 订单管理 /order/list（Order）

页面实现：[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue)
接口实现：[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js)

核心交互（现有代码落点）：
- 列表加载：`loadOrderList()`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L1561-L1603)）
- 搜索/重置：`handleSearch()`、`resetSearch()`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2041-L2063)）
- 创建订单：`showCreateOrderDialog()`、`submitCreateOrder()`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2065-L2138)）
- 分配订单：`assignOrder()`、`submitAssignOrder()`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2382-L2444)）
- 批量分配：`batchAssignOrders()`、`submitBatchAssign()`（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2548-L2597)）

| 事件名 | 触发点 | success 判定 | 关键 props（建议） | 指标用途 |
|---|---|---|---|---|
| tms_order_page_view | 路由进入 | true | referrer_path | 模块渗透 |
| tms_order_list_load_result | loadOrderList 调用 /order/page 返回 | code==200 | api, page, size, total, filters | 列表RT/失败率 |
| tms_order_search_submit | 点击“搜索” | true | filters | 搜索效率 |
| tms_order_search_reset | 点击“重置” | true | | 体验诊断 |
| tms_order_advanced_toggle | 点击“高级搜索” | true | state=open/close | 高级功能渗透 |
| tms_order_create_open | 打开创建弹窗 | true | entry=button | 创建漏斗起点（P0） |
| tms_order_create_submit | 点击“确认创建” | true | cargo_count, amount | 表单漏斗 |
| tms_order_create_result | /order/create 返回 | code==200 | api, order_id, order_no | 创建成功率（P0） |
| tms_order_assign_open | 打开分配弹窗 | true | order_id, current_status | 激活链路起点（P0） |
| tms_order_status_change_result | /order/{id}/status 返回 | code==200 | api, from_status, to_status, order_id | 分配成功率（P0） |
| tms_order_batch_assign_open | 打开批量分配弹窗 | true | selected_count | 大客效率 |
| tms_order_batch_assign_result | 批量分配提交结果 | success=true/false | selected_count, failed_count | 批量成功率 |
| tms_order_delete_result | 删除订单返回 | code==200 | api, order_id | 风险/权限 |
| tms_order_export_click | 点击导出（若接入 /order/export） | true | export_scope, format | 价值闭环信号（P0） |

### 2.3 客户管理 /customer/list（Customer）

页面实现：[CustomerList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/customer/CustomerList.vue)
接口实现：[Customer.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Customer.js)

现有落点：
- 列表加载：`loadCustomerList()`（CustomerList.vue）
- 搜索：`handleSearch()`（CustomerSearch 组件触发）
- 导出：`handleExport()`（当前为前端 CSV 模拟导出）

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_customer_page_view | 路由进入 | true | | 数据准备渗透 |
| tms_customer_list_load_result | /gate/user/customer/page 返回 | code==0 或 success | api, page, size, total, filters | 数据准备效率 |
| tms_customer_search_submit | CustomerSearch 触发搜索 | true | keyword, status | 搜索效率 |
| tms_customer_export_click | 点击导出 | true | export_scope=selected/current | 运营资产 |
| tms_customer_delete_result | 删除确认与结果 | success | customer_id | 风险审计 |

### 2.4 运输管理 - 调度 /transport/dispatch（Dispatch）

页面实现：[transport/Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue)
接口实现：[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js)

现有落点：
- 列表加载：`loadDispatchList()`（[Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue#L222-L253)）
- 打开分配弹窗：`showDispatchDialog`（按钮“分配车辆”）
- 拉取可用资源：`loadAvailableData()`（[Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue#L255-L260)）

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_dispatch_page_view | 路由进入 | true | | 调度渗透 |
| tms_dispatch_list_load_result | /transport-api/dispatch 返回 | records存在 | api, records_count | 稳定性 |
| tms_dispatch_create_open | 点击“分配车辆” | true | entry=header_button | 激活链路 |
| tms_dispatch_available_load_result | 拉取可用订单/司机/车辆 | success | api, orders_count, drivers_count, vehicles_count | 资源池健康 |
| tms_dispatch_create_submit | 点击“确认分配” | true | order_id, driver_id, vehicle_id | 激活关键动作（P0） |
| tms_dispatch_create_result | /transport-api/dispatch 返回 | success | api, dispatch_id | 调度成功率（P0） |

### 2.5 运输管理 - 在途 /transport/tracking（Tracking）

页面实现：[transport/Tracking.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Tracking.vue)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_tracking_page_view | 路由进入 | true | | “用得深”信号 |
| tms_tracking_refresh_click | 点击“刷新数据” | true | | 活跃 |
| tms_tracking_view_dialog_open | 点击“查看”打开轨迹弹窗 | true | order_no, route | 轨迹查看率（留存） |

### 2.6 运输管理 - 围栏 /transport/geofence（Geofence）

页面实现：[transport/Geofence.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Geofence.vue)
接口实现：[geofence.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/geofence.js)

现有落点：
- 创建围栏：`confirmAddGeofence()` 调用 `createGeofence()`（[Geofence.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Geofence.vue#L166-L204)）

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_geofence_page_view | 路由进入 | true | | 高阶能力渗透 |
| tms_geofence_create_open | 点击“添加围栏” | true | type | 使用引导 |
| tms_geofence_create_submit | 点击“确认添加” | true | type, has_center, radius | 表单质量 |
| tms_geofence_create_result | /geofence-api/geofence 返回 | success | api, geofence_id | 成功率 |

### 2.7 运单管理 /waybill/list（Waybill）

页面实现：[waybill/Index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/waybill/Index.vue)
接口实现：[waybill.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/waybill.js)

现有落点：
- 列表加载：`loadData()` 调用 `findWaybillPage()`（[waybill/Index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/waybill/Index.vue#L104-L127)）
- 打印：`goPrint(id)`（[waybill/Index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/waybill/Index.vue#L136-L138)）

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_waybill_page_view | 路由进入 | true | | 履约深度 |
| tms_waybill_list_load_result | /transport-order-manager/page 返回 | res.items存在 | api, total, filters | 稳定性 |
| tms_waybill_search_submit | 点击搜索 | true | filters | 查询效率 |
| tms_waybill_print_click | 点击“打印” | true | waybill_id | 面单渗透（P0） |
| tms_waybill_detail_click | 点击“详情” | true | waybill_id, to_path | 运单→调度联动 |

### 2.8 计费管理 - 费用计算 /billing/calculation（Calculation）

页面实现：[billing/Calculation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Calculation.vue)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_billing_calc_page_view | 路由进入 | true | | 价值闭环前置 |
| tms_billing_calc_submit | 点击“计算费用” | 表单通过 | origin_filled, dest_filled, weight, volume, cargo_type | 使用渗透 |
| tms_billing_calc_result | 计算完成 | priceResult存在 | total_price | 计费可信度 |

### 2.9 计费管理 - 对账 /billing/reconciliation（Reconciliation）

页面实现：[billing/Reconciliation.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/Reconciliation.vue)
接口实现：[reconciliation.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/reconciliation.js)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_reconciliation_page_view | 路由进入 | true | | 财务闭环 |
| tms_reconciliation_list_load_result | /reconciliation/list 返回 | ok 判定 | api, count, filters | 稳定性 |
| tms_reconciliation_search_submit | 点击搜索 | true | order_no, status, date_range | 运营效率 |
| tms_reconciliation_export_click | 点击导出（若接入） | true | export_scope | 价值闭环（P0） |

### 2.10 计费管理 - 应付 /billing/payable（Payable）

页面实现：[billing/PayableList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableList.vue)
接口实现：[payable.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/payable.js)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_payable_page_view | 路由进入 | true | | 财务渗透 |
| tms_payable_list_load_result | /payable/records 返回 | list解析成功 | api, total, filters | 稳定性 |
| tms_payable_select_change | 勾选变化 | true | selected_count | 审批漏斗 |
| tms_payable_approval_open | 打开审批弹窗 | true | selected_count | 漏斗起点（P0） |
| tms_payable_approval_submit | 提交审批 | true | record_ids_count, expected_pay_date | 价值闭环（P0） |
| tms_payable_approval_result | /payable/approval 返回 | success | api, approval_id | 成功率（P0） |

### 2.11 计费管理 - 付款审批 /billing/payable-approval（PayableApproval）

页面实现：[billing/PayableApprovalList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/billing/PayableApprovalList.vue)
接口实现：[payable.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/payable.js)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_payable_approval_page_view | 路由进入 | true | | 财务执行 |
| tms_payable_approval_list_load_result | /payable/approvals 返回 | list解析成功 | api, total, filters | 稳定性 |
| tms_payable_approval_action_submit | 点击通过/拒绝 | true | action, approval_id | 关键闭环（P0） |
| tms_payable_approval_action_result | approve/reject 返回 | success | api, approval_id | 闭环率（P0） |

### 2.12 合作伙伴 /partner/list（Partner）

页面实现：[PartnerList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/partner/PartnerList.vue)
接口实现：[Partner.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Partner.js)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_partner_page_view | 路由进入 | true | | 供给/生态 |
| tms_partner_list_load_result | /partner/page 返回 | records存在 | api, total, filters | 稳定性 |
| tms_partner_search_submit | 点击搜索 | true | name, type, level | 查询效率 |
| tms_partner_create_open | 点击新增 | true | entry=header_button | 数据准备 |
| tms_partner_delete_result | 删除返回 | success | partner_id | 风险审计 |
| tms_partner_export_click | 点击导出 | success | selected_count, filters | 运营资产 |

### 2.13 货物主数据 /cargo/list（Cargo）

页面实现：[CargoList.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/cargo/CargoList.vue)
接口实现：[Cargo.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Cargo.js)

| 事件名 | 触发点 | success 判定 | 关键 props | 指标用途 |
|---|---|---|---|---|
| tms_cargo_page_view | 路由进入 | true | | 数据准备 |
| tms_cargo_list_load_result | /cargo/page 返回 | records存在 | api, total, filters | 稳定性 |
| tms_cargo_search_submit | 点击搜索 | true | name, code, category, status | 查询效率 |
| tms_cargo_create_open | 点击新增 | true | entry=header_button | 数据准备 |
| tms_cargo_export_click | 点击导出 | success | selected_count, filters | 运营资产 |
| tms_cargo_import_open | 打开导入弹窗 | true | | 交付效率（P0） |
| tms_cargo_import_submit | 点击确定导入 | true | file_name, file_size, file_type | 导入漏斗 |
| tms_cargo_import_result | 上传回调成功/失败 | success | api, rows, error_msg | 导入成功率（P0） |

## 3. 事件属性字典（建议最小集）

| 属性 | 类型 | 示例 | 说明 |
|---|---|---|---|
| api | string | /order/page | 关联接口路径 |
| filters | object | {"status":2,"orderNo":"..."} | 查询条件（字段名固定） |
| order_id/order_no | string | 189... / ORD... | 业务主键 |
| waybill_id | string | TW... | 运单ID |
| selected_count | number | 10 | 批量操作数量 |
| export_scope | string | selected/current_filters/all | 导出范围 |
| format | string | xlsx/csv/pdf | 导出格式 |
| file_name | string | cargo.xlsx | 导入文件名 |
| file_size | number | 1048576 | 字节数 |
| file_type | string | application/vnd... | MIME |
| action | string | approve/reject | 审批动作 |

## 4. 交付研发的“最小接入清单”

1. 前端：在路由层上报 `*_page_view`；在关键按钮/表单提交处上报 `*_submit`；在 API 返回处上报 `*_result`
2. 后端：提供 `POST /analytics/event` 接口入库（可先落到聚合服务）；按 Schema 校验
3. 数据：按事件表聚合生成漏斗/留存/健康度看板

