# PD-Admin-UI 业务视图：费用/结算模块

## 模块概览
- 路径：`src/views/billing/`，包含 `PayableList.vue`（应付管理）、`PayableApprovalList.vue`（付款审批）、`Reconciliation.vue`（对账管理）、`Calculation.vue`（费用计算演示）。
- 数据源：`Payable*` 页面对接 `@/api/payable`，`Reconciliation.vue` 对接 `@/api/reconciliation`，`Calculation.vue` 为纯前端模拟。
- 特点：表单查询 + 表格结果 + 审批/抽屉/对话框交互为主要模式，对返回结构存在自适应兼容逻辑，但分页/审批流程仍依赖前端本地状态。

## 应付管理 `PayableList.vue`
1. **筛选与列表**：提供合作伙伴 ID、状态、日期范围等过滤项，查询时调用 `getPayableRecords` 并在收到 `res.data` 或 `res.data.data` 数组后更新表格，额外使用 `tableKey` 强制刷新以规避 Element Table 缓存。@pd-admin-ui/src/views/billing/PayableList.vue#1-155
2. **审批入口**：表格支持多选，点击“发起审批”弹出弹窗填写审批标题、备注、期望付款日，提交时将选中记录 ID 打包为 `recordIds` 调用 `createPaymentApproval`。@pd-admin-ui/src/views/billing/PayableList.vue#75-201
3. **完整度评估**：
   - ✅ 查询、分页、发起审批流程闭环；状态显示与金额格式化完备。
   - ⚠️ 分页总数使用 `list.length`，若后台分页会导致总数不准，建议改为读取 `res.data.total`。
   - ⚠️ 缺少审批发起后的本地刷新（提交成功未调用 `loadData`）。

## 付款审批列表 `PayableApprovalList.vue`
1. **数据获取**：与应付列表类似，`getPaymentApprovals` 结果兼容多种结构，再写入 `tableData` 并更新 `tableKey`。@pd-admin-ui/src/views/billing/PayableApprovalList.vue#1-157
2. **审批操作**：
   - 列表内“通过/拒绝”按钮仅在 `approvalStatus === 1` 且审批人匹配当前用户时启用。
   - 详情通过 `el-drawer` 展示，审批意见与按钮位于抽屉底部，分别调用 `approvePayment` / `rejectPayment`，成功后刷新数据。@pd-admin-ui/src/views/billing/PayableApprovalList.vue#47-224
3. **完整度评估**：
   - ✅ 审批流转（通过/拒绝）逻辑齐全，并考虑了字符串状态（`PENDING/APPROVED/...`）。
   - ⚠️ 权限校验仅依赖前端 `store.user.id`，需结合后端返回避免越权。
   - ⚠️ 抽屉展示缺少关联的应付明细，可考虑请求详情接口丰富信息。

## 对账管理 `Reconciliation.vue`
- 提供订单号、客户、状态、日期范围搜索，查询参数映射到 `getReconciliationList` 所需字段，结果直接展示在表格并附带 JSON 原始数据，便于排查返回结构。@pd-admin-ui/src/views/billing/Reconciliation.vue#1-134
- **完整度**：
  - ✅ 查询与重置流程清晰，并对返回 `success/code` 做了多种兼容。
  - ⚠️ 仅展示列表，无对账详情、差异对比、导出等常见功能；表格字段少且缺操作列。
  - ⚠️ `customerName` 被映射为 `customerId`（示例），需与后端统一。

## 费用计算演示 `Calculation.vue`
- 纯前端表单，根据起止地、重量、体积、货物类型计算价格，所有费用项使用固定公式并在本地展示结果。@pd-admin-ui/src/views/billing/Calculation.vue#1-117
- **完整度**：
  - ✅ 结构简单，适合作为报价演示。
  - ⚠️ 未对接报价 API，也缺少校验（如最大最小限制、字段校验规则）。

## 综合缺失与建议
1. **分页与总数**：统一后端分页协议，避免以 `list.length` 估算总数；审批列表亦应使用真实分页信息。
2. **接口适配**：`Payable*` 组件对返回结构存在大量 `console.log` 与手动兼容，应抽取公共解析函数或通过后端统一响应。
3. **审批安全**：审批/拒绝 API 调用需在后端校验身份，前端仍应在按钮处提示“非审批人不可操作”。
4. **对账与计算深化**：
   - 对账模块可增加“对账详情、差异标记、导出Excel”。
   - 费用计算应支持从订单或报价模板导入，并联动后台定价策略。
5. **交互一致性**：`PayableList` 提交审批后应刷新列表；`Reconciliation` 列表建议新增“查看详情/标记异常”等操作列，保持与其它模块一致。
