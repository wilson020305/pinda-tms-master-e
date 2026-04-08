## 前端路由与权限校验方案

### 路由策略

- 在路由 meta 中声明 roles，用于动态菜单加载与路由访问拦截
- 在路由 meta 中声明 permissions，用于细粒度功能点控制
- 系统管理员独占系统管理、权限管理、日志审计与字典配置入口
- 业务管理员可访问报表、运价与异常处理相关模块
- 普通业务用户可访问订单创建与日常业务操作

### 动态权限路由

- 路由配置已加入 meta.roles
- 路由配置已加入 meta.permissions
- 登录后基于当前角色生成菜单
- 未授权路由将跳转到 401

### 组件级权限校验

- 模板内使用 v-has-role / v-has-any-role / v-has-no-role 控制按钮显示
- 模板内使用 v-has-permission / v-has-any-permission / v-has-no-permission 控制操作权限
- 订单创建、客户提交审核、客户审核通过等操作在前端进行角色化隔离

### 数据与操作中间件

- 数据过滤：基于角色对列表数据进行前端过滤
- 敏感操作：系统管理员执行删除类操作需二次验证

### 相关实现位置

- 动态路由过滤：pd-admin-ui/src/utils/routeAccess.js
- 权限守卫：pd-admin-ui/src/permission.js
- 数据过滤中间件：pd-admin-ui/src/utils/dataGuard.js
- 组件权限指令：pd-admin-ui/src/utils/permissionDirect.js
- 工作台原型：docs/workbench_prototypes.html

### 后端角色透传

- 请求头优先：X-User-Role / X-User-Id / X-Org-Id
- 参数兜底：userRole / userId / orgId
