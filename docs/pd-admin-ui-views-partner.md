# PD-Admin-UI 业务视图：合作伙伴管理模块

## 模块概览
- 路径：`src/views/partner/`，包含 `PartnerList.vue`（列表）、`PartnerAdd.vue`（新增）、`PartnerEdit.vue`（编辑）、`PartnerView.vue`（详情&扩展能力）。
- API 依赖：集中使用 `@/api/Partner`，详情页额外调用 `@/api/Agreement`、`@/api/Performance`、`@/api/ApplicationPartner` 等扩展接口。
- 特色：
  1. 统一采用 snake_case 字段命名，组件内通过 API 工具转换，兼容多套后端响应结构。
  2. 详情页整合了合同、KPI、资质等附属业务，具备较强的展示与操作能力。

## 合作伙伴列表 `PartnerList.vue`
1. **查询 & 导出**：顶部提供名称/类型/等级筛选，触发 `loadPartnerList` 调用 `PartnerApi.getPartnerList` 并兼容 `{data:{records}}`、`{success,data}` 或数组形态的响应；导出时将筛选条件与已选 ID 传给 `PartnerApi.exportPartner` 并生成 Excel。@pd-admin-ui/src/views/partner/PartnerList.vue#16-399
2. **表格呈现**：列展示编码、名称、类型、联系人、等级、信用评级等，标签颜色由辅助方法计算，右侧操作列支持“查看/编辑/删除”。@pd-admin-ui/src/views/partner/PartnerList.vue#42-106
3. **分页与错误处理**：分页组件联动 `pagination` 状态，`loadPartnerList` 内对 401/403/404/5xx 等情况给出不同提示并清空数据。@pd-admin-ui/src/views/partner/PartnerList.vue#146-214
4. **完整度评估**：
   - ✅ 核心 CRUD 入口齐备，导出流程包含 Blob 下载。
   - ⚠️ API 解析逻辑零散，可提取封装以减少重复判断。
   - ⚠️ 删除/导出缺少操作节流及统一异常处理；无批量删除能力。

## 新增 `PartnerAdd.vue`
- 表单字段覆盖基础信息、联系信息与业务资质，校验规则含必填、长度、手机号/邮箱格式；支持 `generateCode` 自动生成编码。提交时调用 `PartnerApi.createPartner`，根据响应 code/success 判定结果。@pd-admin-ui/src/views/partner/PartnerAdd.vue#198-290
- **完整度**：
  - ✅ 表单字段较全，包含基本验证。
  - ⚠️ 缺少合作伙伴类型/等级等选项的字典源（硬编码在组件中）。
  - ⚠️ 无草稿保存、附件上传等高级需求，适用于最小可用版本。

## 编辑 `PartnerEdit.vue`
- 通过路由参数获取 `partnerId`，加载详情后回填 `formData`，提交时调用 `PartnerApi.updatePartner`。校验规则与新增类似但无编码字段。@pd-admin-ui/src/views/partner/PartnerEdit.vue#197-320
- **完整度**：
  - ✅ 支持字段校验与错误提示；提交成功后跳回列表。
  - ⚠️ 未区分只读字段（如编码）；建议禁用不可编辑字段。
  - ⚠️ 依赖后台返回 snake_case 字段，若 API 改为驼峰需对应适配层。

## 详情与扩展 `PartnerView.vue`
1. **基础信息**：按“基本信息/联系信息/业务信息/系统信息”分块展示，调用 `PartnerApi.getPartnerDetail` 获取数据。@pd-admin-ui/src/views/partner/PartnerView.vue#14-191
2. **业务扩展 Tab**：
   - 合同：分页调用 `AgreementApi.page`，支持新增/编辑/状态变更/删除；表单字段较全面。@pd-admin-ui/src/views/partner/PartnerView.vue#192-535
   - KPI：调用 `PerformanceApi.page`，可新增、编辑、删除 KPI 记录。@pd-admin-ui/src/views/partner/PartnerView.vue#221-574
   - 资质申请：`ApplicationApi.page/submit/review` 支持提交与审批。@pd-admin-ui/src/views/partner/PartnerView.vue#241-612
3. **导航与交互**：提供“返回”、“编辑”按钮，Tab 默认在合同页；多处 `await this.load*()` 确保数据刷新。
4. **完整度评估**：
   - ✅ 功能最完整的合作伙伴页面，涵盖多种子流程。
   - ⚠️ 资质列表获取失败时仅在控制台警告且不再重试；建议用户提示。
   - ⚠️ 合同/KPI/资质分页固定 `current=1,size=10`，缺少翻页 UI。
   - ⚠️ `PartnerApi.__toSnake` 依赖需要在文档/代码内说明来源，便于他人维护。

## 综合缺失与建议
1. **字典管理**：类型、等级、评级等均在前端硬编码，建议统一从配置/字典 API 获取，避免多处维护。
2. **统一响应解析**：列表与详情都在组件内手写兼容逻辑，可在 `PartnerApi` 层整理成 `normalizeListResponse`、`normalizeDetailResponse`。
3. **扩展分页**：详情页的合同/KPI/资质仅读取第一页，若记录数多将无法浏览；需要补齐分页与查询条件。
4. **权限与日志**：删除、导出、审批等高风险操作可补充操作日志与权限校验提示。
5. **可用性**：新增/编辑页面可加入“保存草稿”、“继续添加”按钮；详情页建议加入时间轴或历史记录展示。
