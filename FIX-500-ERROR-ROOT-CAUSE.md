# 合作伙伴列表 500 错误 - 根本原因诊断

## 🔴 问题

合作伙伴列表显示 500 错误

## 🔍 根本原因

**前端 API 调用路径错误**

### 问题分析

前端代码调用：
```javascript
const response = await request.get('/partner/page', params);
```

但前端代理配置中：
- `/tms-api` → pd-aggregation (8191)
- `/partner-api` → pd-partner (8211)

**问题**：`/partner/page` 没有匹配任何代理规则，请求被发送到了错误的地方。

## ✅ 解决方案

### 方案 1：修改前端 API 调用路径（推荐）

修改文件：`pd-admin-ui/src/views/partner/list.vue` 或相关 API 文件

**修改前**：
```javascript
const response = await request.get('/partner/page', params);
```

**修改后**：
```javascript
const response = await request.get('/partner-api/partner/page', params);
```

### 方案 2：修改前端代理配置

修改文件：`pd-admin-ui/vue.config.js`

添加默认代理规则：
```javascript
proxy: {
  '/partner': {
    target: `http://localhost:8211`,
    changeOrigin: true,
    pathRewrite: {
      '^/partner': '/partner-api/partner'
    },
    timeout: 30000
  },
  '/tms-api': {
    target: `http://localhost:8191`,
    changeOrigin: true,
    pathRewrite: {
      '^/tms-api': ''
    },
    timeout: 30000
  },
  '/partner-api': {
    target: `http://localhost:8211`,
    changeOrigin: true,
    pathRewrite: {
      '^/partner-api': ''
    },
    timeout: 30000
  }
}
```

## 📊 请求流程对比

### 错误的流程
```
前端 → /partner/page
  ↓ 无匹配代理
  ↓ 发送到默认地址（错误）
  ↓ 500 错误
```

### 正确的流程
```
前端 → /partner-api/partner/page
  ↓ 匹配 /partner-api 代理
  ↓ 转发到 http://localhost:8211/partner/page
  ↓ pd-partner 处理
  ↓ 返回数据
```

## 🚀 快速修复

### 最简单的方案：修改 vue.config.js

添加以下代理规则：

```javascript
'/partner': {
  target: `http://localhost:8211`,
  changeOrigin: true,
  pathRewrite: {
    '^/partner': '/partner-api/partner'
  },
  timeout: 30000
}
```

这样前端调用 `/partner/page` 会被自动转发到 `http://localhost:8211/partner-api/partner/page`

## ✅ 验证修复

1. 修改 vue.config.js
2. 重启 pd-admin-ui：`npm run serve`
3. 访问 http://localhost:3000/#/partner/list
4. 应该能看到合作伙伴列表，无 500 错误

---

**最后更新**: 2026-03-20
**版本**: 1.0
**推荐**: 修改 vue.config.js 添加 /partner 代理规则
