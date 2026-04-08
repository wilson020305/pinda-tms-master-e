# PD-Admin-UI 业务视图：运单管理模块

## 模块概览
- 目录：`src/views/waybill/`，含 `Index.vue`（列表）与 `Print.vue`（打印面单）。
- API 依赖：`@/api/waybill` 提供 `findWaybillPage`、`getWaybillDetail`。
- 功能：查询分页/状态过滤、查看详情（跳转至调度页）、打印运输面单。

## 运单列表 `Index.vue`
1. **筛选条件**：支持按运单ID、订单ID、运输状态、调度状态过滤；状态字典硬编码在组件中并映射到 `el-select`。@pd-admin-ui/src/views/waybill/Index.vue#3-27
2. **数据加载**：`loadData` 组合 `page/pageSize` 与查询条件调用 `findWaybillPage`，只兼容 `res.items/res.counts` 格式，未处理 `records/total` 等其他响应形态。@pd-admin-ui/src/views/waybill/Index.vue#105-125
3. **表格**：展示 ID、订单ID、状态、调度状态、创建时间，操作列提供“打印”（跳转 `/waybill/print/:id`）与“详情”（跳转到调度页面并附带 `waybillId`）。@pd-admin-ui/src/views/waybill/Index.vue#39-138
4. **分页**：使用 `el-pagination` 双向绑定 `page.current/size`，加载时需手动传 `reset` 标记。
5. **完整度评估**：
   - ✅ 列表功能完备，状态映射清晰。
   - ⚠️ 缺少空态/错误提示，响应只判断 `res.items`，若后端返回空对象会保持上一页数据。
   - ⚠️ 无导出/批量操作；“详情”仅跳至调度页，未提供独立运单详情视图。
   - ⚠️ 查询条件无法按时间段、车牌、司机等进一步过滤。

## 运单打印 `Print.vue`
1. **数据来源**：创建即调用 `getWaybillDetail(id)` 获取运单 + 关联订单字段并缓存到 `wb`。@pd-admin-ui/src/views/waybill/Print.vue#79-84
2. **模板内容**：包含发件/收件信息、货物摘要、件数、重量、体积、备注、当前状态、打印时间；地址通过 `composeAddress` 将省/市/区/详细地址组合展示，兼容 `xxxName` 字段。@pd-admin-ui/src/views/waybill/Print.vue#17-95
3. **交互**：顶部工具栏提供返回和打印按钮，`doPrint` 使用 `window.print()`；媒体查询控制打印排版（目标 100mm×180mm 标签）。@pd-admin-ui/src/views/waybill/Print.vue#1-123
4. **完整度评估**：
   - ✅ 打印模板结构清晰，兼容多种字段命名。
   - ⚠️ 未考虑二维码/条码展示；若需粘贴物流面单，需要嵌入图码组件。
   - ⚠️ `getWaybillDetail` 响应未校验成功状态，失败时页面空白；建议增加 loading/错误提示。

## 建议
1. **分页与响应**：在 `findWaybillPage` 响应中兼容 `{data:{records,total}}` 或 `{success,data}`，并在无数据时清空 `tableData`，避免显示旧记录。
2. **扩展过滤**：增加时间范围、车队、司机、线路等筛选项，配合后端字段丰富查询能力。
3. **详情视图**：提供独立运单详情页（含运输轨迹、费用、签收信息），而不仅仅跳转调度页。
4. **打印增强**：支持二维码/条码、签收确认区、客户 Logo 等；打印失败或数据缺失时提供提示。
5. **批量打印/导出**：列表多选后可批量打印或导出运单数据，提升操作效率。
