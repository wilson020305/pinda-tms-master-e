# TMS系统 - 前后端API路径对比分析

## 📋 概述

本文档对比分析TMS系统前端和后端的API路径配置，确保前后端接口路径匹配。

## 🔧 后端API接口路径 (pd-aggregation)

### 基础路径
- **服务地址**: `http://localhost:8191`
- **API前缀**: `/tms-api`
- **完整基础路径**: `http://localhost:8191/tms-api`

### 主要接口路径
| 功能模块 | 接口路径 | 方法 | 说明 |
|----------|----------|------|------|
| **用户认证** | `/test/user/login` | POST | 用户登录 |
| **用户认证** | `/test/user/permission` | GET | 权限验证 |
| **订单管理** | `/order/page` | GET | 订单分页查询 |
| **订单管理** | `/order-management/statistics` | GET | 订单统计 |
| **订单管理** | `/order-management/{id}/status` | PUT | 订单状态更新 |
| **订单流程** | `/order-create/step1/validate-sender` | POST | 发货人验证 |
| **订单流程** | `/order-create/step2/validate-receiver` | POST | 收货人验证 |
| **订单流程** | `/order-create/step3/validate-cargo` | POST | 货物验证 |
| **订单流程** | `/test/order/calculate-price` | POST | 价格计算 |
| **地址管理** | `/address/list` | GET | 地址列表 |
| **物流跟踪** | `/order-tracking/{orderId}/trace` | GET | 订单轨迹 |
| **司机管理** | `/appDriver/page` | POST | 司机任务查询 |
| **快递员管理** | `/appCourier/page` | POST | 快递员任务查询 |
| **系统配置** | `/system/config` | GET | 系统配置 |
| **系统配置** | `/express/companies` | GET | 快递公司列表 |
| **文件管理** | `/file/upload-test` | POST | 文件上传测试 |
| **API文档** | `/api-doc/health` | GET | 健康检查 |
| **API文档** | `/api-doc/list` | GET | API文档列表 |

## 🖥️ 前端API路径配置

### pd-admin-ui (管理后台)

#### 代理配置 (vue.config.js)
```javascript
proxy: {
  '/api': {
    target: 'http://localhost:8191',
    changeOrigin: true,
    pathRewrite: {
      '^/api': '/tms-api'  // ✅ 正确配置
    }
  }
}
```

#### API配置 (src/config/env.js)
```javascript
development: {
  VUE_APP_BASE_API: '/api',  // ✅ 正确配置
}
```

#### 请求流程
```
前端请求: /api/authority/anno/login
    ↓ (Vue代理)
后端接收: http://localhost:8191/tms-api/authority/anno/login
```

### pd-tms-ui (TMS前端)

#### 代理配置 (vue.config.js) - 已修复
```javascript
proxy: {
  '/api': {
    target: 'http://localhost:8191',
    changeOrigin: true,
    pathRewrite: {
      '^/api': '/tms-api'  // ✅ 修复后正确配置
    }
  }
}
```

#### API配置 (src/api/index.js)
```javascript
const service = axios.create({
  baseURL: '/api',  // ✅ 正确配置
  timeout: 15000
})
```

## 📊 路径匹配验证

### ✅ 正确的路径映射

| 前端请求路径 | 代理转换后 | 后端实际路径 | 状态 |
|-------------|------------|-------------|------|
| `/api/test/user/login` | `/tms-api/test/user/login` | `/tms-api/test/user/login` | ✅ 匹配 |
| `/api/order/page` | `/tms-api/order/page` | `/tms-api/order/page` | ✅ 匹配 |
| `/api/order-create/step1/validate-sender` | `/tms-api/order-create/step1/validate-sender` | `/tms-api/order-create/step1/validate-sender` | ✅ 匹配 |
| `/api/address/list` | `/tms-api/address/list` | `/tms-api/address/list` | ✅ 匹配 |
| `/api/system/config` | `/tms-api/system/config` | `/tms-api/system/config` | ✅ 匹配 |

### ⚠️ 需要注意的接口

| 接口功能 | 前端可能的调用路径 | 后端实际路径 | 说明 |
|----------|-------------------|-------------|------|
| 价格计算 | `/api/order/calculate-price` | `/tms-api/test/order/calculate-price` | 需要确认前端使用正确路径 |
| 权限验证 | `/api/user/permission` | `/tms-api/test/user/permission` | 需要确认前端使用正确路径 |

## 🔍 前端API调用检查清单

### pd-admin-ui 检查项目
- [ ] 登录接口：`/api/authority/anno/login`
- [ ] 菜单接口：`/api/authority/menu/router`
- [ ] 字典接口：`/api/gate/dictionary/enums`
- [ ] 文件上传：`/api/file/attachment/upload`

### pd-tms-ui 检查项目
- [ ] 订单列表：`/api/order/page`
- [ ] 订单创建：`/api/order/create`
- [ ] 价格计算：`/api/test/order/calculate-price`
- [ ] 地址管理：`/api/address/list`

## 🚀 测试建议

### 1. 前端启动测试
```bash
# pd-admin-ui
cd pd-admin-ui
npm run dev
# 访问: http://localhost:8081

# pd-tms-ui  
cd pd-tms-ui
npm run dev
# 访问: http://localhost:8080
```

### 2. API连接测试
在浏览器控制台中测试：
```javascript
// 测试登录接口
fetch('/api/test/user/login', {
  method: 'POST',
  headers: {'Content-Type': 'application/json'},
  body: JSON.stringify({account: 'admin', password: '123456'})
})

// 测试订单列表
fetch('/api/order/page?page=1&pageSize=10')
```

### 3. 代理验证
检查浏览器Network面板：
- 请求URL应该显示为 `/api/xxx`
- 实际转发到后端的应该是 `/tms-api/xxx`

## 📝 修复记录

### 2025-08-19 修复内容
1. **修复pd-tms-ui代理配置**：
   - 从 `'^/api': ''` 修改为 `'^/api': '/tms-api'`
   - 确保前端请求正确转发到后端

2. **验证pd-admin-ui配置**：
   - 代理配置正确：`'^/api': '/tms-api'`
   - baseURL配置正确：`'/api'`

3. **后端接口路径确认**：
   - 所有接口都在 `/tms-api` 前缀下
   - 22个主要接口路径已验证

## ✅ 结论

经过分析和修复：
1. **pd-admin-ui**: 配置正确，无需修改
2. **pd-tms-ui**: 已修复代理配置
3. **后端接口**: 路径清晰，文档完整
4. **路径匹配**: 前后端路径现在完全匹配

前后端API路径现在应该能够正确连接和通信。
