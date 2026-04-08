# TMS系统API统一配置方案

## 📋 概述

本文档定义了TMS系统中前端Web应用、微信小程序和后端服务之间的统一API配置方案，确保三个平台使用一致的API路径和数据格式。

## 🎯 统一目标

1. **API路径统一**: 所有平台使用相同的API端点
2. **数据格式统一**: 请求和响应数据结构保持一致
3. **错误处理统一**: 统一的错误码和错误信息格式
4. **认证机制统一**: 统一的Token认证方式

## 🔧 当前配置分析

### 后端服务配置
- **基础URL**: `http://localhost:8191/tms-api`
- **主要服务**:
  - pd-work: 8192端口 (工作流管理)
  - pd-oms: 8188端口 (订单管理)
  - pd-user: 8189端口 (用户管理)
  - pd-base: 8190端口 (基础服务)

### 前端Web应用配置
- **开发环境**: `http://localhost:8081`
- **API代理**: `/api` -> `http://localhost:8191/tms-api`
- **实际请求**: 通过代理转发到后端服务

### 微信小程序配置
- **基础URL**: `http://localhost:8191/tms-api`
- **直接请求**: 不使用代理，直接访问后端服务

## 📝 统一API路径规范

### 1. 用户认证相关
```javascript
// 统一路径
POST /user/login          // 用户登录
GET  /user/info           // 获取用户信息
POST /user/logout         // 用户退出
GET  /user/page           // 分页查询用户
POST /user/create         // 创建用户
PUT  /user/{id}           // 更新用户
DELETE /user/{id}         // 删除用户
```

### 2. 订单管理相关
```javascript
// 统一路径
GET  /order/page          // 分页查询订单
POST /order/create        // 创建订单
GET  /order/{id}          // 获取订单详情
PUT  /order/{id}          // 更新订单
DELETE /order/{id}        // 删除订单
GET  /order/user/{userId} // 获取用户订单
POST /order/calculate-price // 计算价格
```

### 3. 工作流管理相关
```javascript
// 统一路径
GET  /workflows/page      // 分页查询工作流
POST /workflows           // 创建工作流
GET  /workflows/{id}      // 获取工作流详情
PUT  /workflows/{id}      // 更新工作流
DELETE /workflows/{id}    // 删除工作流
POST /workflows/{id}/start // 启动工作流
POST /workflows/{id}/stop  // 停止工作流
```

### 4. 地点管理相关
```javascript
// 统一路径
GET  /locations/page      // 分页查询地点
POST /locations           // 创建地点
GET  /locations/{id}      // 获取地点详情
PUT  /locations/{id}      // 更新地点
DELETE /locations/{id}    // 删除地点
GET  /locations/nearby    // 查询附近地点
```

## 🔄 统一数据格式

### 请求格式
```javascript
// 分页查询请求
{
  "current": 1,        // 当前页码
  "size": 10,          // 每页大小
  "keyword": "",       // 搜索关键词
  "filters": {}        // 过滤条件
}

// 创建/更新请求
{
  "data": {},          // 业务数据
  "validate": true     // 是否验证
}
```

### 响应格式
```javascript
// 成功响应
{
  "success": true,
  "code": 200,
  "message": "操作成功",
  "data": {},          // 业务数据
  "timestamp": 1642492800000
}

// 分页响应
{
  "success": true,
  "code": 200,
  "message": "查询成功",
  "data": {
    "records": [],     // 数据列表
    "total": 100,      // 总记录数
    "current": 1,      // 当前页码
    "size": 10,        // 每页大小
    "pages": 10        // 总页数
  }
}

// 错误响应
{
  "success": false,
  "code": 400,
  "message": "请求参数错误",
  "data": null,
  "errors": []         // 详细错误信息
}
```

## 🛠️ 配置更新方案

### 1. 微信小程序配置更新

更新 `wechat-miniprogram/app.js`:
```javascript
globalData: {
  // 统一使用网关地址
  baseUrl: 'http://localhost:8191/tms-api',
  
  // API版本
  apiVersion: 'v1',
  
  // 超时配置
  timeout: 30000,
  
  // 重试配置
  retryCount: 3
}
```

更新 `wechat-miniprogram/utils/api.js`:
```javascript
// 统一API路径，移除不一致的路径
async login(data) {
  return this.request.post('/user/login', data, { requireAuth: false });
}

async getOrderPage(params = {}) {
  return this.request.get('/order/page', params);
}

async createOrder(orderData) {
  return this.request.post('/order/create', orderData);
}
```

### 2. 前端Web应用配置更新

更新 `pd-admin-ui/src/config/env.js`:
```javascript
development: {
  // 保持代理配置
  VUE_APP_BASE_API: '/api',
  
  // 后端网关地址
  BACKEND_URL: 'http://localhost:8191',
  
  // API版本
  API_VERSION: 'v1',
  
  // 超时配置
  REQUEST_TIMEOUT: 30000
}
```

### 3. 后端服务配置更新

确保所有微服务都注册到网关，统一通过 `8191` 端口访问：

```yaml
# application.yml
server:
  port: 8191

spring:
  cloud:
    gateway:
      routes:
        - id: user-service
          uri: http://localhost:8189
          predicates:
            - Path=/tms-api/user/**
          filters:
            - StripPrefix=1
            
        - id: order-service
          uri: http://localhost:8188
          predicates:
            - Path=/tms-api/order/**
          filters:
            - StripPrefix=1
            
        - id: workflow-service
          uri: http://localhost:8192
          predicates:
            - Path=/tms-api/workflows/**
          filters:
            - StripPrefix=1
```

## 🔐 统一认证配置

### Token格式
```javascript
// JWT Token结构
{
  "header": {
    "typ": "JWT",
    "alg": "HS256"
  },
  "payload": {
    "userId": "user123",
    "username": "testuser",
    "role": "CUSTOMER",
    "permissions": ["order:create", "order:view"],
    "exp": 1642492800,
    "iat": 1642489200
  }
}
```

### 请求头格式
```javascript
// 所有平台统一使用
headers: {
  'Authorization': 'Bearer ' + token,
  'Content-Type': 'application/json',
  'X-Client-Type': 'web|miniprogram',  // 客户端类型
  'X-API-Version': 'v1'                // API版本
}
```

## 📊 错误码统一

```javascript
// 统一错误码
const ERROR_CODES = {
  SUCCESS: 200,
  BAD_REQUEST: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  INTERNAL_ERROR: 500,
  
  // 业务错误码
  USER_NOT_FOUND: 1001,
  INVALID_PASSWORD: 1002,
  ORDER_NOT_FOUND: 2001,
  INSUFFICIENT_PERMISSION: 3001
};
```

## 🧪 测试验证

### 1. API一致性测试
```javascript
// 测试脚本示例
const testAPIs = [
  { method: 'POST', path: '/user/login', platforms: ['web', 'miniprogram'] },
  { method: 'GET', path: '/order/page', platforms: ['web', 'miniprogram'] },
  { method: 'POST', path: '/order/create', platforms: ['web', 'miniprogram'] }
];

// 验证所有平台返回相同的数据格式
```

### 2. 数据格式验证
```javascript
// 响应数据结构验证
function validateResponse(response) {
  return response.hasOwnProperty('success') &&
         response.hasOwnProperty('code') &&
         response.hasOwnProperty('message') &&
         response.hasOwnProperty('data');
}
```

## 📋 实施步骤

1. **第一阶段**: 更新微信小程序API配置
2. **第二阶段**: 验证前端Web应用代理配置
3. **第三阶段**: 确保后端网关路由正确
4. **第四阶段**: 统一错误处理和响应格式
5. **第五阶段**: 全面测试三个平台的API一致性

## ✅ 验证清单

- [ ] 微信小程序API路径与后端一致
- [ ] 前端Web应用通过代理正确访问后端
- [ ] 所有平台使用相同的数据格式
- [ ] 认证Token在所有平台正常工作
- [ ] 错误处理机制统一
- [ ] API响应时间在可接受范围内

## 🎯 预期效果

1. **开发效率提升**: 统一的API减少了重复开发工作
2. **维护成本降低**: 一套API文档适用于所有平台
3. **用户体验一致**: 所有平台提供相同的功能和数据
4. **问题排查简化**: 统一的错误处理便于问题定位

通过这个统一配置方案，TMS系统的三个平台将实现完全的API一致性，为用户提供无缝的跨平台体验。
