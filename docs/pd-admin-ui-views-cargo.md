# PD-Admin-UI 业务视图：货物主数据模块

## 模块概览
- 目录：`src/views/cargo/`，包含 `CargoList.vue`、`CargoAdd.vue`、`CargoEdit.vue`、`CargoView.vue`、`CargoCategoryList.vue`。
- 依赖：全部调用 `@/api/Cargo`（含货物 CRUD、导入导出、分类树等接口）。
- 角色：
  1. `CargoList` 负责主数据查询、分页、导入导出；
  2. `CargoAdd/CargoEdit` 负责表单录入与更新；
  3. `CargoView` 用于分块展示详情；
  4. `CargoCategoryList` 维护分类树并支撑级联选择。

## 货物列表 `CargoList.vue`
1. **查询与分页**：支持名称/编码/分类/状态筛选，参数映射为 `{current,size,...searchForm}` 调用 `CargoApi.getCargoList`，为兼容多种后端格式写了大量 `console.log` 与兜底逻辑（records/items/array/深度检索/测试数据）。@pd-admin-ui/src/views/cargo/CargoList.vue#19-305
2. **导出/导入**：导出将筛选+选中 ID 作为参数调用 `CargoApi.exportCargo` 并以 Blob 下载，导入则通过 `el-upload` 提交至 `/api/cargo/import`，支持手动提交与文件类型/大小校验。@pd-admin-ui/src/views/cargo/CargoList.vue#135-518
3. **操作入口**：表格包含查看/编辑/删除按钮，对应路由跳转及 `CargoApi.deleteCargo` 调用；列表支持分页尺寸/页码切换。@pd-admin-ui/src/views/cargo/CargoList.vue#51-474
4. **完整度评估**：
   - ✅ 功能齐全，覆盖 CRUD、导入导出、分类下拉。
   - ⚠️ 响应解析过于冗长，应在 `CargoApi` 层封装统一解析避免组件中混杂调试输出。
   - ⚠️ 分类选项硬编码，后续若在分类管理中新增将无法同步；建议改为接口获取。
   - ⚠️ 导入接口 URL 为硬编码 `/api/cargo/import`，需要与 `request` 基础路径统一。

## 新增 `CargoAdd.vue`
1. **多分区表单**：分为“基本信息/物理属性/价值信息/特殊要求/标识信息”，字段覆盖重量体积、保险、存储、条码等，提供自动生成编码/条码/二维码与体积计算。@pd-admin-ui/src/views/cargo/CargoAdd.vue#21-303
2. **数据清理**：`cleanFormData` 将数字字段转 `Number|null`、字符串字段留空或 null，以避免后端类型错误。@pd-admin-ui/src/views/cargo/CargoAdd.vue#395-424
3. **提交流程**：表单校验→`cleanFormData`→调试打印→调用 `CargoApi.testCargo`（疑似调试接口，无 try/catch 包裹）→`CargoApi.createCargo` 成功后返回列表。@pd-admin-ui/src/views/cargo/CargoAdd.vue#426-475
4. **完整度评估**：
   - ✅ 字段丰富，校验规则完善。
   - ⚠️ `CargoApi.testCargo` 仅为临时调试，线上应删除或加条件。
   - ⚠️ 分类/单位/状态仍为硬编码列表，需与枚举一致。
   - ⚠️ 未提供附件上传（如货物图片），若业务需要需扩展。

## 编辑 `CargoEdit.vue`
- 结构基本复制自新增，区别在于：
  1. 货物编码禁用编辑；
  2. `mounted` 时根据路由 ID 调用 `CargoApi.getCargoDetail` 回填数据；
  3. 提交时使用 `CargoApi.updateCargo`。@pd-admin-ui/src/views/cargo/CargoEdit.vue#1-500
- **完整度**：
  - ✅ 支持字段回填和清理逻辑，与新增保持一致。
  - ⚠️ 加载详情时未处理驼峰/下划线字段差异，依赖后端直接匹配；对接多端需增加转换。
  - ⚠️ 若后端返回 `categoryId` 等 ID 字段但前端使用名称，需要额外映射。

## 详情 `CargoView.vue`
- 以 `el-card` 分区展示全部属性，数值字段统一格式化（重量/体积/价值/费率），状态使用 `getStatusLabel`/`getStatusTagType`。路由参数缺失时直接跳回列表。@pd-admin-ui/src/views/cargo/CargoView.vue#1-329
- **完整度**：
  - ✅ 展示内容与新增/编辑字段一致，便于审阅。
  - ⚠️ 无“复制”或“导出详情”功能；若需审核流程，可增加状态流水。

## 分类管理 `CargoCategoryList.vue`
1. **树形管理**：使用 `el-table` + `tree-props` 展示多级分类；提供新增/子分类/编辑/删除操作，全部复用 `CargoApi` 的分类接口。@pd-admin-ui/src/views/cargo/CargoCategoryList.vue#1-355
2. **表单与级联**：新增/编辑对话框使用 `el-cascader` 选择上级，提交前将数组转换为最后一级 ID；编码可自动生成。@pd-admin-ui/src/views/cargo/CargoCategoryList.vue#98-397
3. **完整度评估**：
   - ✅ 支持多级分类、危险品标记、排序、图标。
   - ⚠️ 搜索条件（名称/类型）在 `loadCategoryList` 中未真正使用，需将 filter 传给 API。
   - ⚠️ 分类树两次独立调用接口，建议缓存或共用响应。
   - ⚠️ `parentId` 只取当前节点，不构建完整路径，若需校验需增加 `findPath`。

## 综合缺失与建议
1. **枚举与字典**：分类、状态、单位、危险品类型均硬编码，建议抽象字典配置或调用公共枚举 API。
2. **API 数据解析**：将列表/分类的多套响应兼容逻辑迁移到 `CargoApi`，并移除大量调试日志。
3. **批量操作**：目前仅支持单条删除；可在列表添加批量删除/批量启停。
4. **导入导出安全**：导入成功后未校验返回结果，建议显示失败明细；导入接口 URL 应基于 `request` 封装并支持 token。
5. **表单体验**：
   - 新增/编辑可提供“保存并继续新增/编辑下一条”按钮。
   - 体积计算应在任一维度变更时实时更新（当前已监听 length/width/height，但 volume 允许手动修改易出错，可添加只读或提示）。
6. **权限控制**：删除、导入导出操作未结合权限指令（如 `v-hasPermission`），应按角色限制。
