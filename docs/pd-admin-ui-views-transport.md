# PD-Admin-UI 业务视图：运输管理模块

## 模块概览
- 目录：`src/views/transport/`，包含 `Dispatch.vue`、`Tracking.vue`、`Geofence.vue`、`DispatchView.vue`（仅 12 字节，视为未实现）。
- 覆盖功能：订单调度、车辆在途跟踪、地理围栏展示/新增。
- 现状：`Dispatch.vue` 接入真实接口（`@/api/transport`），其余页面多为静态示例数据或占位组件。

## 调度管理 `Dispatch.vue`
1. **列表展示**：通过 `getDispatchList` 拉取调度记录并映射为 `dispatchList`，表格列含订单、司机、车辆、路线、状态、预计到达等，状态使用 `el-tag` 着色。@pd-admin-ui/src/views/transport/Dispatch.vue#1-27
2. **车辆分配**：
   - “分配车辆”对话框使用 `availableOrders/Drivers/Vehicles` 数据（来自 `getAvailableOrders/getAvailableDrivers/getAvailableVehicles`）。
   - `confirmDispatch` 校验必填后调用 `createDispatch`，成功刷新列表。@pd-admin-ui/src/views/transport/Dispatch.vue#29-365
3. **详情与编辑**：提供查看对话框（含时间线示例）和编辑对话框，编辑表单校验后更新本地 `dispatchList`（尚未调用 `updateDispatch`，属于本地操作）。进一步调用真实 API 的代码需补充。@pd-admin-ui/src/views/transport/Dispatch.vue#56-400
4. **完整度**：页面结构完整、接口已接入，但编辑保存仅更新本地数组，并未调用后端；建议在 `saveEdit` 中调用 `updateDispatch` 并刷新列表。此外，运输时间线数据为硬编码示例。

## 在途跟踪 `Tracking.vue`
- 使用静态数组 `trackingList` 展示订单/司机/位置/状态；“查看”对话框包含地图占位与固定时间线，刷新按钮仅提示成功，无真实数据拉取。@pd-admin-ui/src/views/transport/Tracking.vue#1-156
- 消息发送功能为前端提示，未接入短信/消息接口。
- **完整度**：UI 完整，但完全基于示例数据，需对接实时轨迹 API（例如 `@/api/location`）才能发挥作用。

## 地理围栏 `Geofence.vue`
- 表格数据同样为静态列表；支持添加围栏表单（名称/类型/中心点/半径），提交时动态 `require('@/api/geofence')` 调用 `createGeofence`。@pd-admin-ui/src/views/transport/Geofence.vue#1-205
- 查看/编辑/删除操作目前多为提示或占位，无真实 API（除 `createGeofence` 外）。
- **完整度**：新增围栏流程较完整（含经纬度解析），但缺少列表查询、编辑、删除接口调用；地图区域仍为占位元素。

## 其他
- `DispatchView.vue` 仅 12 字节（可能为空组件），需确认是否仍被路由引用，若无用途应删除或补充实现。

## 建议与缺失点
1. **接口打通**：`Dispatch.vue` 编辑保存需调用后端；`Tracking.vue`、`Geofence.vue` 应接入真实数据源并提供刷新/删除能力。
2. **地图展示**：跟踪与围栏页面均使用占位 div，无实际地图渲染；可引入高德/百度地图组件或现有地图封装。
3. **模块拆分**：`Dispatch.vue` 代码较长，可将对话框拆分为独立子组件，复用表单逻辑。
4. **占位文件清理**：处理 `DispatchView.vue`，避免未使用路由造成空白页面。
