# PD-Admin-UI 基础配置与入口层概览

## 模块定位
- 该层负责前端整体运行环境的配置（依赖、构建脚本、运行脚本）以及 Vue 应用的入口、全局布局、路由与权限控制。
- 技术栈：Vue 2.6 + Vue Router + Vuex + Element UI，配合 axios、echarts、quill、nprogress 等生态库。

## 依赖与脚本
- `package.json` 定义了常用脚本：`dev` 启动 `vue-cli-service serve`、`build`/`build:prod`/`build:development` 打包、`preview` 供本地静态预览、`lint` 执行 ESLint。（依赖版本固定在 Vue CLI 3.x 与 Element UI 2.15.0）
- 依赖库完整，包含富文本、图表、拖拽、国际化等常用功能组件，暂无缺失或重复配置。

## Vue 入口 `src/main.js`
- 引入 `core-js` 和 `regenerator-runtime` 以兼容老浏览器。
- 配置全局错误/警告处理：对 Element UI 表单报错进行忽略式降噪，并统一输出警告日志。
- 手动实现简易 `$t` 国际化方法，覆盖登录、导航、提示、表格校验等文案，可满足中文化需求。
- 注册 Element UI、权限指令 `v-permission`、滚动加载指令 `v-loadMore`，并通过事件总线 `$bus` 支持组件通信。
- 全局挂载 `msgSuccess/msgError/msgInfo`，统一消息提示风格。

## 根组件与布局
- `App.vue` 极简，仅渲染 `<router-view/>` 并预留刷新时的缓存逻辑。
- `src/layout/index.vue` 负责整体框架：
  - 左侧 Sidebar、右侧 Navbar + AppMain + 可选 Settings Panel。
  - 通过 Vuex 的 `setting` 模块控制 sidebar、tagsView、fixedHeader、设备类型等 UI 状态。
  - 提供移动端遮罩、固定头部等自适应样式逻辑。

## 全局配置 `settings.js`
- 定义系统标题、是否展示设置面板/TagsView/Sidebar Logo、是否固定 Header、错误日志触发环境等。
- `socialLoginUrl` 显式指向 `http://localhost:8080`，与前端端口保持一致，避免跨端口问题。

## 路由与权限
- `src/router/index.js`：
  - 采用静态 `constRouter`，涵盖 dashboard、订单/客户/运输/计费/报表/运单/合作伙伴/货物/系统/权限等业务模块，每个模块嵌套 `Layout`。
  - 为详情/打印等页面配置 `hidden` 路由及面包屑元信息，支持 `meta.noCache`、`meta.icon` 等配置。
  - 路由守卫：使用 `db.get('TOKEN')` 校验登录状态，未登录时统一重定向 `/login`，并结合 NProgress 提示状态。
- `src/permission.js` 再次注入全局守卫：
  - 处理文档标题同步、白名单放行、Token 校验；对于登录态缺失的请求强制跳转登录。
  - 预留了统一的缓存清理方法 `clearAuthData`，当前被注释以避免影响渲染，提示未来可恢复。

## 状态管理 `src/store/index.js`
- 自动加载 `store/modules` 下的所有模块（尚未在本轮阅读中展开）。
- 仅注册 `getters`、模块集合，维持与 Vue CLI 3 标准结构一致。

## 完整度与备注
- 入口层代码完整，包含必要的脚手架、错误处理、国际化占位、布局与路由控制，未发现缺失文件。
- 路由配置覆盖大量业务页面，但仅提供静态路由，动态菜单/权限后续需结合接口实现。
- Vuex 模块及布局子组件尚未阅读，后续在“通用支撑能力”阶段继续梳理。
