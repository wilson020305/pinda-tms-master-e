# PD-Admin-UI 通用支撑能力概览

## 范围
- 阅读 `src/config`, `src/api`, `src/utils`, `src/directive`，记录前端公共配置/HTTP封装/权限控制现状。
- UI 组件、业务视图另行记录。

## 配置
- `src/config/env.js` 以 JS 管理环境：依据 `NODE_ENV` 暴露 `VUE_APP_BASE_API`、前后端域名、标题、Mock 开关，并在浏览器注入全局变量，开发端口固定 `8080/8191`。@pd-admin-ui/src/config/env.js#1-60
- `src/config/permissions.js` 提供按业务域分组的权限常量、默认权限列表以及 `hasPermission/hasAny/hasAll` 工具函数供指令/页面复用。@pd-admin-ui/src/config/permissions.js#1-132

## HTTP 客户端与 API
1. `src/api/index.js`：简化版 Axios（15s 超时），绑定环境 `baseURL`，请求阶段打印日志、附带 Bearer Token、GET 加 `_t` 去缓存；响应阶段统一弹出 Element Message 并在 401/500 时触发重登。@pd-admin-ui/src/api/index.js#1-148
2. `src/utils/request.js`：主业务封装（120s）。
   - 冗余回退 `process.env.VUE_APP_BASE_API` 或 `http://localhost:8191/tms-api`。
   - 请求侧限制 header 大小、过滤 `null/undefined`、手动序列化 GET、规范 FormData/URLSearchParams、截断过长 Token。
   - 响应侧兼容 `code===200/0/success===true`，对 401/500/601 及任意失败给出 `Message`/`Notification`，并专门处理 431（清理 localStorage/cookie）。@pd-admin-ui/src/utils/request.js#1-201
3. `src/api/AxiosApi.js`：面向 `authority`/验证码的独立 Axios，逻辑与 `request.js` 相似，同样关注请求头超限并在 431 时清空本地存储。@pd-admin-ui/src/api/AxiosApi.js#1-198
4. 业务 API（如 `Agreement.js`, `Application.js`, `order.js`）统一调用前述封装，实现分页/CRUD/导出等 REST 接口，命名保持后端路径一致。@pd-admin-ui/src/api/Agreement.js#1-27@pd-admin-ui/src/api/Application.js#1-47@pd-admin-ui/src/api/order.js#1-97

> **完整度/重复**：HTTP 层存在 `api/index.js`、`utils/request.js`、`api/AxiosApi.js` 三套实现，功能均可用但大量逻辑重复，后续可考虑合并以免调用方混淆。

## 权限指令与本地存储
- `src/directive/index.js` 注册 `v-hasPermission`，在浏览器环境会自动 `Vue.use`。@pd-admin-ui/src/directive/index.js#1-13
- `src/directive/permission/hasPermission.js` 从 `store.getters.permissions` 判断，缺权即移除 DOM，支持 `*:*:*`。@pd-admin-ui/src/directive/permission/hasPermission.js#1-24
- `src/directive/sticky.js` 提供 `v-sticky`，使用 `placeholder + scroll` 监听实现固钉布局。@pd-admin-ui/src/directive/sticky.js#1-92
- `src/utils/localstorage.js` 封装 JSON 读写并容错清理异常值；`src/utils/auth.js` 限制 Token 长度、提供 `clearAuthData/isTokenValid` 等方法。@pd-admin-ui/src/utils/localstorage.js#1-29@pd-admin-ui/src/utils/auth.js#1-70

## 结论
- 通用支撑模块整体完整，涵盖环境配置、权限常量、HTTP 封装、指令与本地存储工具。
- 存在多套 Axios 封装的重复实现，后续建议统一入口（例如保留 `utils/request.js`），减少维护成本。
