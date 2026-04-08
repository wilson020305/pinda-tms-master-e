# PD-Admin-UI 业务视图：系统管理模块

## 模块概览
- 路径：`src/views/system/`，涵盖 `UserManagement.vue`、`RoleManagement.vue`、`PermissionManagement.vue`。
- 数据来源：分别依赖 `@/api/User`、`@/api/Role`、`@/api/Permission`，但均在失败时 fallback 到前端默认数据。
- 功能范围：用户/角色/权限的基础 CRUD，对应弹窗表单，部分功能（编辑、删除 API）仅提示未真正对接。

## 用户管理 `UserManagement.vue`
1. **列表展示**：展示用户名、真实姓名、电话、邮箱、角色、状态、创建时间；角色使用 `el-tag` 着色。@pd-admin-ui/src/views/system/UserManagement.vue#9-33
2. **数据加载**：`loadUserList` 调用 `getUserList`，将后端字段（`account/name/mobile`）映射至前端字段，并处理多种日期格式。若请求失败则使用硬编码示例数据。@pd-admin-ui/src/views/system/UserManagement.vue#129-177
3. **新增用户**：弹窗表单校验后组装 `account/name/mobile/email` 等字段，调用 `createUser`，成功将新用户插入列表首位。角色/状态/机构 ID 均使用固定值，密码写死为 `123456`。@pd-admin-ui/src/views/system/UserManagement.vue#242-307
4. **缺失点**：
   - 编辑、删除仅弹提示未对接 API。
   - 未分页、未搜索，`getUserList` 只请求固定 `page:1,size:10`。
   - 角色字段固定为 `'user'`，无角色列表绑定；org/station ID、默认密码硬编码。

## 角色管理 `RoleManagement.vue`
1. **列表**：展示角色名称、编码、描述、权限数量、状态、创建时间，并提供编辑/权限管理/删除按钮。@pd-admin-ui/src/views/system/RoleManagement.vue#9-29
2. **数据加载**：`getRoleList` -> 映射字段 + 日期格式化；失败时使用默认三条数据。@pd-admin-ui/src/views/system/RoleManagement.vue#136-188
3. **新增角色**：表单校验后调用 `createRole`，将返回结果加入本地列表。@pd-admin-ui/src/views/system/RoleManagement.vue#277-321
4. **权限管理**：
   - 打开对话框时调用 `getPermissionsByRoleId`，根据响应设置 `checkedPermissions`；
   - 保存时调用 `assignPermissionsToRole`。@pd-admin-ui/src/views/system/RoleManagement.vue#231-340
5. **缺失点**：
   - 权限树为静态假数据；未从后端加载模块/菜单结构。
   - 编辑逻辑仅 message，无实际对话框。
   - 删除角色后仅在前端移除，未刷新列表校验后端状态。

## 权限管理 `PermissionManagement.vue`
1. **列表**：展示权限名称、编码、类型、所属模块、描述、状态。@pd-admin-ui/src/views/system/PermissionManagement.vue#9-33
2. **数据加载**：`getPermissionList` -> 映射 `module` 默认值；失败时填充四条示例数据。@pd-admin-ui/src/views/system/PermissionManagement.vue#110-170
3. **新增权限**：表单校验后调用 `createPermission`，将新增记录插入 `permissionList`。@pd-admin-ui/src/views/system/PermissionManagement.vue#226-271
4. **缺失点**：
   - 编辑、删除与用户/角色类似，仅提示或调用 API 后未刷新；无分页/搜索。
   - 权限类型、模块枚举硬编码，未关联菜单/路由。

## 综合问题与建议
1. **数据字典与同步**：角色、权限、用户状态均硬编码在前端；应改为后端枚举或配置接口，避免与真实角色/权限不一致。
2. **分页与筛选**：三个列表均无查询条件或分页控制，API 调用固定 `page=1,size=10`。建议加入搜索/分页组件，以匹配真实管理场景。
3. **编辑/删除实现**：目前仅提示未实际更新，需要补充编辑弹窗与 `update`、`delete` API 并在成功后刷新列表。
4. **默认数据与 fallback**：当接口失败时直接使用示例数据可能导致误判；建议显示空态或错误提示，避免误以为是真实数据。
5. **权限树与模块**：角色权限树应基于真实菜单/接口权限动态构建；同时需要联动权限管理模块，形成一致的权限 ID/名称。
6. **安全策略**：创建用户时默认密码、orgId/stationId 写死；建议后端提供默认规则或二次激活流程，前端仅收集必要字段。
