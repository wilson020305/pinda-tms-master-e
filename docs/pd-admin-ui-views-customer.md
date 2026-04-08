# PD-Admin-UI 业务视图：客户管理模块

## 模块概览
- 目录：`src/views/customer/`，含 `CustomerList.vue`（主列表）、`CustomerAdd.vue`、`CustomerEdit.vue`、`CustomerDetail.vue`、`CustomerView.vue`（空）、`components/` 子目录以及说明性 `README.md`。
- 该模块在 `CustomerList.vue` 中通过组合组件实现“搜索+操作+表格”结构，并调用 `@/api/Customer` 中的真实接口；当接口异常时自动回退至模拟数据。
- `CustomerView.vue` 文件为空，标记为 **未实现**，路由若引用需补齐或删除。

## 列表视图 `CustomerList.vue`
1. **组件拆分**：引用 `CustomerSearch`、`CustomerActions`、`CustomerTable` 三个子组件，页面主体仅负责状态管理与 API 调用。@pd-admin-ui/src/views/customer/CustomerList.vue#13-35
2. **数据加载**：`loadCustomerList` 默认调用 `CustomerApi.getCustomerList`，期望后端返回 `{ code:0, data:{records,total}}` 或 `{ success:true }`；若响应异常则调用 `loadMockData` 生成 156 条模拟客户并按前端筛选/分页。@pd-admin-ui/src/views/customer/CustomerList.vue#71-178
3. **操作逻辑**：提供搜索、分页、导出、批量选择、跳转新增/编辑/查看等方法；删除、导出目前为模拟实现并附 TODO 注释。@pd-admin-ui/src/views/customer/CustomerList.vue#180-304
4. **完整度**：代码可运行，且具备降级数据，但真实删除/导出尚未打通，需要后端接口后再替换模拟逻辑。

### 子组件
- `CustomerSearch.vue`：表单 + 关键字/状态筛选，触发 `search` 事件。
- `CustomerActions.vue`：新增/导出按钮，根据 `hasData` 控制导出禁用。
- `CustomerTable.vue`：封装表格+分页，暴露行操作事件，列包含客户基础信息、订单量/金额等。

## 新增视图 `CustomerAdd.vue`
- 表单分为“基本信息/联系信息/业务信息”，字段覆盖编码、类型、税号、额度等；使用 `customerRules` 校验。@pd-admin-ui/src/views/customer/CustomerAdd.vue#1-172
- `handleSave` 先校验，再组装后端期望的精简对象（仅保留必填字段），调用 `CustomerApi.createCustomer`，成功后跳转列表并触发消息。@pd-admin-ui/src/views/customer/CustomerAdd.vue#177-271
- **完整度**：界面及 API 逻辑完整，但大量字段未提交给后端（只传了姓名/电话/地址等），需要与后端 DTO 对齐。

## 编辑/详情视图 `CustomerDetail.vue`
- 兼顾“查看 & 编辑”，通过 `isEdit` 控制表单禁用状态；结构与新增表单一致，包含完整字段。@pd-admin-ui/src/views/customer/CustomerDetail.vue#1-187
- `created` 钩子读取路由参数并调用 `CustomerApi.getCustomerDetail`，`handleSave` 根据是否有 `customerId` 调用更新或创建接口。@pd-admin-ui/src/views/customer/CustomerDetail.vue#192-305
- **完整度**：基本功能齐全，但缺少异常处理/错误提示细化（如接口返回格式适配）。

## 编辑专用 `CustomerEdit.vue`
-（文件未在此次阅读中展开，结构与 `CustomerDetail` 相近，若后续继续梳理可单独记录。）

## 其他文件
- `CustomerView.vue`：空文件，需补充视图或在路由中移除，避免访问 404。
- `README.md`：提供使用说明与需求描述，非代码。

## 现状与建议
1. **未完成**：`CustomerView.vue` 空置；真实删除/导出接口未实现；新增表单未完全提交所有字段。
2. **结构**：列表页通过组合组件提升可维护性，推荐在订单等大文件中仿照此模式拆分。
3. **API 适配**：多个文件（列表、新增、详情）对后端数据格式的假设不同，后续需统一 DTO，并在 `@/api/Customer` 层做转换，减少视图层重复代码。
