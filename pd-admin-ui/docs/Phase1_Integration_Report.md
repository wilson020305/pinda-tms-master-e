# Phase 1 联调报告

## 1. 概览
本阶段完成了基础服务与认证模块的前后端联调准备工作。主要涉及登录、验证码、用户信息及权限配置。

## 2. 完成项
### 2.1 登录与验证码
- **API 更新**: 修改 `src/api/Login.js`，启用验证码接口 (`getCaptcha`)，确认登录接口 (`login`) 指向 `/authority/anno/login`。
- **页面更新**: 修改 `src/views/login1/index.vue`：
    - 恢复验证码输入框和图片展示逻辑。
    - 实现 `randomNum` 生成 UUID Key。
    - `mounted` 钩子中调用 `getCodeImage` 获取验证码。
    - 登录请求参数增加 `key` 和 `code`。

### 2.2 用户信息与权限
- **登录响应处理**: 确认后端返回的 `token` 和 `user` 对象被正确保存到 Vuex (`account/setToken`, `account/setUser`)。
- **权限配置**: 目前采用前端硬编码的权限列表 (`src/config/permissions.js` 和 `login1/index.vue` 中的 `saveUserInfo`)。这是为了快速打通流程，后续需对接后端动态权限接口。

### 2.3 基础数据 API
- **字典管理**: `src/api/Dictionary.js` 路径确认为 `/authority/dictionary`。
- **组织机构**: `src/api/Org.js` 路径确认为 `/authority/org`。

## 3. 待办事项 (TODO)
1.  **动态权限**: 对接后端 `/authority/menu/router` 或类似接口，实现根据用户角色动态加载菜单和按钮权限，替换目前的硬编码列表。
2.  **用户信息增强**: 确认登录返回的 `user` 对象包含所有必要字段（如头像、部门ID等），如有缺失需调用 `/authority/anno/verify` 或 `/authority/user/{id}` 获取详情。
3.  **多租户支持**: 目前 `tenant` 默认为 `0000`，后续需验证多租户登录逻辑。

## 4. 测试建议
- 启动前端服务 (`npm run dev`)。
- 访问登录页，检查验证码是否正常显示。
- 使用测试账号登录，观察控制台请求是否成功，以及 Token 是否正确存储。
- 登录后检查左侧菜单是否根据权限正常显示。
