# 品达 TMS 增长数据与埋点附件（可执行版）

- 版本：v1.0
- 最后更新时间：2026-01-23
- 适用端：管理后台（pd-admin-ui），可扩展到司机端/快递员端/客户端

## A. 范围与目标

本附件用于把运营方案落到“**页面→关键动作→事件→属性→指标→看板**”的可执行层，解决三件事：

1. 让增长目标可量化：能回答“拉新/激活/留存/扩容到底有没有提升”
2. 让试用/POC可复盘：能定位“客户卡在链路哪里、为什么转化失败”
3. 让产品迭代可验证：能做 A/B 或前后对比，输出量化收益

覆盖优先页面（与现有代码一致）：

- 工作台/仪表盘：`/dashboard`（[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js#L35-L46)）
- 订单管理：`/order/list`（[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js#L47-L83)）
- 调度管理：`/transport/dispatch`（[router/index.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/router/index.js#L119-L145)）

## B. 埋点总原则（先落地、再精细）

### B1. 事件命名规范

- 统一前缀：`tms_`
- 结构：`{域}_{对象}_{动作}`，例如：`tms_order_list_view`
- 事件必须能回答：谁（用户/组织）在何时（时间）对什么（对象）做了什么（动作），结果如何（成功/失败）

### B2. 事件分类

- 页面类：view、stay、error
- 操作类：click、submit、confirm、export
- 业务类：create、dispatch、status_change、track
- 系统类：api_request、api_error、performance

### B3. 最小集（MVP）优先级

先埋会影响增长漏斗与激活留存的关键动作：

1. 订单创建成功
2. 订单调度/分配成功
3. 在途跟踪/轨迹查看（代表“用得深”）
4. 对账导出/费用计算（代表“价值闭环”）

## C. 全局公共属性字典（每个事件都带）

| 字段 | 类型 | 示例 | 说明 |
|---|---|---|---|
| event_id | string | uuid | 事件唯一ID（去重/追踪） |
| event_time | string | 2026-01-23T10:20:00+08:00 | 事件发生时间 |
| user_id | string | U10001 | 当前登录用户ID |
| user_role | string | admin/dispatcher/finance | 角色（用于分群与权限分析） |
| org_id | string | 110101001 | 机构/网点ID（数据权限相关） |
| tenant_id | string | t1 | 多租户标识（若启用） |
| page_path | string | /order/list | 当前路由路径 |
| route_name | string | OrderList | 路由名称 |
| session_id | string | s_xxx | 会话ID（30min无操作重置） |
| device_type | string | pc | pc / mobile / miniapp |
| ua | string | Chrome/... | 浏览器/客户端信息 |
| trace_id | string | x-trace-id | 端到端链路追踪（可选） |
| app_version | string | admin-ui@x.y.z | 前端版本号 |

建议前端补充自动采集：`page_path / route_name / app_version`，并从后端 Token/当前用户信息注入 `user_id/org_id/tenant_id/user_role`。

## D. 页面与关键事件字典（按漏斗与激活链路组织）

### D1. 工作台（/dashboard）

数据来源（已存在）：
- `GET /anno/dashboard/data`（[Dashboard.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/Dashboard.js#L1-L34)）

| 事件名 | 触发位置 | 触发时机 | 关键属性（除公共属性外） | 预期效果（对应指标） |
|---|---|---|---|---|
| tms_dashboard_view | 工作台 | 页面进入 | referrer_path | WAU（活跃企业/用户） |
| tms_dashboard_data_load | 工作台 | 看板接口返回 | api=/anno/dashboard/data、success、latency_ms、payload_size | 看板可用性/性能 |
| tms_dashboard_data_load_fail | 工作台 | 接口失败/异常 | api、error_code、error_msg | 稳定性指标 |
| tms_dashboard_click_detail | 工作台 | 点击“查看详情” | module=trend/distribution | 引导到下游模块的转化 |

性能建议：
- 看板默认刷新：5 分钟/次（避免高频聚合造成热点）
- 大客户高并发场景：优先做缓存（Redis TTL 300s）与异步聚合

### D2. 订单管理（/order/list）

接口映射（已存在）：
- `POST /order/page` 分页查询（[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L1-L10)）
- `POST /order/create` 创建订单（[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L20-L28)）
- `PUT /order/{id}/status` 状态更新/分配（[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L39-L61)）
- `DELETE /order/{id}` 删除（[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L63-L69)）
- `GET /order/statistics` 订单统计（[order.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/order.js#L90-L96)）

页面关键交互（已存在）：
- 搜索/高级搜索：订单号、客户名、状态、时间范围等（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L111-L239)）
- 创建订单：弹窗表单 + 货物明细（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L2065-L2219)）
- 订单加载：真实 API 查询 + 字段映射（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L1561-L1603)）
- 自动刷新：30 秒更新统计（[order/index.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/order/index.vue#L1605-L1613)）

| 事件名 | 触发位置 | 触发时机 | 关键属性 | 预期效果 |
|---|---|---|---|---|
| tms_order_list_view | 订单列表页 | 页面进入 | default_filters | 活跃与模块渗透 |
| tms_order_list_load | 订单列表页 | 列表接口返回 | api=/order/page、page、size、total、success、latency_ms | 列表性能/稳定性 |
| tms_order_search_submit | 搜索栏 | 点击“搜索” | filters（orderNo/status/dateRange…）、result_total | 搜索使用率→体验 |
| tms_order_search_reset | 搜索栏 | 点击“重置” | | 降低误操作/提升效率 |
| tms_order_advanced_toggle | 高级搜索 | 展开/收起 | state=open/close | 高级功能使用率 |
| tms_order_create_open | 创建订单 | 打开创建弹窗 | entry=button | 创建漏斗起点 |
| tms_order_create_submit | 创建订单 | 提交点击 | cargo_count、amount、has_remark | 过程漏斗 |
| tms_order_create_result | 创建订单 | 创建接口返回 | api=/order/create、success、error_msg、latency_ms、order_id、order_no | 转化核心：创建成功率 |
| tms_order_assign_open | 分配订单 | 打开分配弹窗 | order_id、order_status | 调度链路起点 |
| tms_order_assign_submit | 分配订单 | 点击确认 | target_status=已分配、driver_name_filled | 调度转化 |
| tms_order_status_change_result | 分配/状态变更 | 接口返回 | api=/order/{id}/status、from_status、to_status、success | 激活关键动作 |
| tms_order_delete_confirm | 删除订单 | 弹出确认 | order_id | 风险与权限审计 |
| tms_order_delete_result | 删除订单 | 删除接口返回 | api=/order/{id}、success、latency_ms | 误删风险/稳定性 |
| tms_order_batch_assign_open | 批量分配 | 打开弹窗 | selected_count | 大客场景效率 |
| tms_order_batch_assign_result | 批量分配 | 提交结果 | selected_count、success | 批量功能渗透 |
| tms_order_export_click | 导出 | 点击导出 | export_scope=current_filters/all | 财务/运营闭环信号 |

特殊状态处理（要埋点也要规范 UI）：
- 列表加载：`loading`、空状态、错误态（接口错误、超时、401）
- 表单校验失败：记录 `validation_errors`（字段名列表），用于定位激活卡点
- 批量操作失败：记录失败订单数、失败原因分布

### D3. 调度管理（/transport/dispatch）

接口映射（已存在）：
- `GET /transport-api/dispatch` 调度列表（[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js#L3-L10)）
- `POST /transport-api/dispatch` 新建调度（[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js#L12-L19)）
- `PUT /transport-api/dispatch/{id}` 更新调度（[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js#L21-L28)）
- 可用资源：`GET /transport-api/available-orders|available-drivers|available-vehicles`（[transport.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/api/transport.js#L30-L55)）

页面关键交互（已存在）：
- 列表加载 `v-loading` + 错误提示（[Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue#L1-L55)）
- 分配车辆弹窗：选择订单/司机/车辆并提交（[Dispatch.vue](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/views/transport/Dispatch.vue#L29-L55)）

| 事件名 | 触发位置 | 触发时机 | 关键属性 | 预期效果 |
|---|---|---|---|---|
| tms_dispatch_view | 调度管理 | 页面进入 | | 调度模块渗透 |
| tms_dispatch_list_load | 调度管理 | 列表接口返回 | api=/transport-api/dispatch、success、latency_ms、records | 调度可用性 |
| tms_dispatch_create_open | 分配车辆 | 打开弹窗 | | 调度漏斗起点 |
| tms_dispatch_available_load | 分配车辆 | 拉取可用资源 | api=/transport-api/available-*、success、counts | 资源池健康度 |
| tms_dispatch_create_submit | 分配车辆 | 点击确认 | order_id、driver_id、vehicle_id | 关键激活动作 |
| tms_dispatch_create_result | 分配车辆 | 创建接口返回 | api=/transport-api/dispatch、success、dispatch_id、latency_ms | 调度成功率 |
| tms_dispatch_update_submit | 编辑调度 | 点击保存 | dispatch_id、to_status | 运输链路推进 |

## E. 指标口径与计算规则（增长与留存为核心）

### E1. 核心漏斗（B2B）

1. **模块渗透漏斗**
- 进入订单页 → 成功加载列表 → 打开创建弹窗 → 创建成功

2. **激活漏斗（首单跑通）**
- 创建订单成功 → 订单分配/调度成功 → 在途跟踪被查看（可选）→ 签收/完成（后端链路）

建议指标（口径）：

| 指标 | 定义 | 计算方式（事件） | 目标（示例） |
|---|---|---|---|
| 订单创建成功率 | 创建成功 / 创建提交 | count(tms_order_create_result.success=true)/count(tms_order_create_submit) | > 85% |
| 调度成功率 | 调度成功 / 调度提交 | count(tms_dispatch_create_result.success=true)/count(tms_dispatch_create_submit) | > 80% |
| 激活率（7日） | 7日内跑通“创建→分配”链路的企业占比 | company_level：存在 create_success 且 status_change_to=已分配 | > 60% |
| TTV | 从首次登录到首次“分配成功”的耗时中位数 | median(time(first_status_change_to_assigned)-time(first_login)) | < 7 天 |
| 功能留存（30日） | 30 日后仍持续使用关键动作的企业占比 | cohort：30日内有关键事件 | > 50% |

### E2. 客户健康度（Health Score）

健康度建议采用 100 分制，按“用得频 + 用得深 + 稳定性 + 价值闭环”构成：

- 频率（30分）：WAU、登录天数、订单页访问频次
- 深度（30分）：创建订单数、分配/调度数、轨迹查看数
- 稳定（20分）：接口错误率、超时率、关键链路失败率
- 价值闭环（20分）：导出/对账/计费相关事件（后续补齐到计费模块）

健康度预警规则（示例）：
- 7 天内关键事件下降 > 50% → 高风险
- 连续 3 天接口错误率 > 2% → 体验风险

## F. 看板设计（字段清单 + 更新频率）

### F1. 增长看板（运营/销售）

| 看板模块 | 字段/指标 | 数据源 | 更新频率 | 负责人 |
|---|---|---|---|---|
| 漏斗 | MQL→SQL→Demo→试用→成交 | CRM/表单 + 事件 | 日更 | 增长运营 |
| 试用激活 | TTV、7日激活率、首单成功率 | 事件/后端订单状态 | 日更 | CS |
| 线索质量 | 目标行业占比、线索来源、转化率 | CRM + 事件 | 周更 | 市场 |
| ROI 结果 | 空驶率、调度耗时、准时率（试用前后） | 运营指标表/事件 | 周更 | CS/售前 |

### F2. 产品看板（产品/研发）

| 模块 | 指标 | 数据源 | 更新频率 |
|---|---|---|---|
| 稳定性 | API RT p95、错误率、401占比 | 日志/监控 | 实时/小时 |
| 体验 | 表单校验失败Top、搜索无结果占比 | 事件 | 日更 |
| 功能渗透 | 关键功能使用率（创建/调度/导出） | 事件 | 周更 |

### F3. 客户成功看板（CS）

| 模块 | 指标 | 数据源 | 更新频率 |
|---|---|---|---|
| 健康度 | Health Score、风险客户列表 | 事件 + 业务数据 | 日更 |
| 续费预测 | 活跃趋势、关键动作趋势 | 事件 | 周更 |
| 工单/问题 | 失败事件Top、错误码分布 | 事件/日志 | 日更 |

## G. 技术落地建议（如何把埋点接到系统里）

### G1. 前端采集点（pd-admin-ui）

建议在前端统一封装一个 `analytics.track(eventName, props)`：

- 在路由守卫（进入页面）采集 `*_view`
- 在关键按钮点击/提交处采集 `*_click/*_submit`
- 在 API 成功/失败处采集 `*_result`，可由 axios 拦截器统一补齐 `latency_ms/success/error_code`

可参考当前请求封装位置：
- baseURL 与 token 注入在 [request.js](file:///d%3A/pinda-tms-master-e/pinda-tms-master-e/pd-admin-ui/src/utils/request.js#L1-L41)（`VUE_APP_BASE_API` 默认为 `http://localhost:8191/tms-api`）

### G2. 后端入库与报表（建议接口）

为了可衡量与可复盘，建议新增一个“运营事件采集服务/接口”（可以先落到聚合服务）：

- `POST /analytics/event`：接收事件（批量/单条），落库到 `tms_event_log`
- `GET /analytics/dashboard`：给运营看板提供聚合后的指标（减少前端拼接）

最小表结构建议：
- `tms_event_log(event_id, event_time, user_id, org_id, tenant_id, event_name, props_json, success, latency_ms, created_at)`

---

## H. 交付清单（本附件落地输出）

1. 事件字典（本文件 D 部分）
2. 指标口径（本文件 E 部分）
3. 看板字段清单（本文件 F 部分）
4. 前后端落地建议（本文件 G 部分）

