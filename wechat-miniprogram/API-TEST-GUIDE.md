# TMS小程序API接口测试指南

## 🎯 测试概述

本文档详细说明了TMS运输管理系统微信小程序与后端API接口的连接测试情况。

## 📊 测试结果总览

**测试时间**: 2025-08-19  
**测试成功率**: 83.3% (5/6)  
**后端服务**: http://localhost:8191/tms-api  

### ✅ 成功的API接口 (5个)

| 序号 | 功能 | 方法 | 路径 | 状态码 | 状态 |
|------|------|------|------|--------|------|
| 1 | 健康检查 | GET | `/api-doc/health` | 200 | ✅ |
| 2 | 用户登录 | POST | `/test/user/login` | 200 | ✅ |
| 3 | 订单分页查询 | GET | `/order/page` | 200 | ✅ |
| 4 | 发货人验证 | POST | `/order-create/step1/validate-sender` | 200 | ✅ |
| 5 | 收货人验证 | POST | `/order-create/step2/validate-receiver` | 200 | ✅ |

### ❌ 需要修复的API接口 (1个)

| 序号 | 功能 | 方法 | 路径 | 状态码 | 问题 |
|------|------|------|------|--------|------|
| 6 | 价格计算 | POST | `/test/order/calculate-price` | 500 | BigDecimal序列化错误 |

## 🔧 API接口详细测试

### 1. 健康检查 ✅

**请求信息**:
```
GET /tms-api/api-doc/health
```

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "status": "UP",
    "environment": "development",
    "services": {
      "database": "UP",
      "redis": "UP",
      "messageQueue": "UP"
    },
    "version": "1.0.0"
  }
}
```

### 2. 用户登录 ✅

**请求信息**:
```
POST /tms-api/test/user/login
Content-Type: application/json

{
  "account": "admin",
  "password": "123456"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "登录测试完成",
  "data": {
    "success": true,
    "user": {
      "id": 1,
      "username": "admin",
      "realName": "管理员",
      "roleCode": "ADMIN"
    },
    "token": "TOKEN_1_1755546404069"
  }
}
```

### 3. 订单分页查询 ✅

**请求信息**:
```
GET /tms-api/order/page?page=1&pageSize=10
```

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "records": [
      {
        "id": "order_001",
        "orderNo": "TMS202508190001",
        "senderName": "李四",
        "receiverName": "张三",
        "amount": "50.00",
        "status": 1
      }
    ],
    "total": 1,
    "current": 1,
    "pages": 1
  }
}
```

### 4. 发货人信息验证 ✅

**请求信息**:
```
POST /tms-api/order-create/step1/validate-sender
Content-Type: application/json

{
  "senderName": "张三",
  "senderPhone": "13800138000",
  "senderAddress": "北京市朝阳区"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "发货人信息验证通过",
  "data": {
    "step": 1,
    "nextStep": 2,
    "senderInfo": {
      "senderName": "张三",
      "senderPhone": "13800138000",
      "senderAddress": "北京市朝阳区"
    }
  }
}
```

### 5. 收货人信息验证 ✅

**请求信息**:
```
POST /tms-api/order-create/step2/validate-receiver
Content-Type: application/json

{
  "receiverName": "李四",
  "receiverPhone": "13800138001",
  "receiverAddress": "上海市浦东新区"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "收货人信息验证通过",
  "data": {
    "step": 2,
    "nextStep": 3,
    "receiverInfo": {
      "receiverName": "李四",
      "receiverPhone": "13800138001",
      "receiverAddress": "上海市浦东新区"
    }
  }
}
```

### 6. 价格计算 ❌

**请求信息**:
```
POST /tms-api/test/order/calculate-price?weight=2.5&volume=0.1&distance=100
Content-Type: application/json
```

**错误响应**:
```json
{
  "timestamp": "2025-08-19 03:46:44",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Type definition error: [simple type, class java.lang.Object]; nested exception is com.fasterxml.jackson.databind.exc.InvalidDefinitionException: No serializer found for class java.math.BigDecimal..."
}
```

**问题分析**: BigDecimal序列化错误，需要在后端配置Jackson序列化器。

## 🛠️ 小程序API配置

### API基础配置
```javascript
// app.js
globalData: {
  baseUrl: 'http://localhost:8191/tms-api'
}
```

### API调用示例
```javascript
// utils/api.js
const api = require('../../utils/api');

// 用户登录
const loginResult = await api.login({
  account: 'admin',
  password: '123456'
});

// 订单查询
const orders = await api.getOrderPage({
  page: 1,
  pageSize: 10
});
```

## 🧪 如何运行测试

### 1. 启动后端服务
```bash
cd pd-aggregation
java -jar target/pd-aggregation.jar --spring.profiles.active=local
```

### 2. 在小程序中测试
1. 打开微信开发者工具
2. 导航到 `pages/api-test/api-test` 页面
3. 点击"运行所有测试"按钮
4. 查看测试结果

### 3. 使用Node.js脚本测试
```bash
node test-miniprogram-api.js
```

## 🔍 问题排查

### 常见问题

1. **连接失败**: 检查后端服务是否启动
2. **404错误**: 检查API路径是否正确
3. **500错误**: 检查后端日志，通常是参数或配置问题

### 调试建议

1. 使用小程序调试工具查看网络请求
2. 检查控制台日志
3. 验证请求参数格式
4. 确认后端服务状态

## 📋 待办事项

- [ ] 修复价格计算API的BigDecimal序列化问题
- [ ] 添加更多API接口测试
- [ ] 完善错误处理机制
- [ ] 添加接口性能测试

## 📞 技术支持

如遇到问题，请联系开发团队：
- 邮箱：support@pinda.com
- 微信群：TMS开发交流群

---

**最后更新**: 2025-08-19  
**文档版本**: v1.0
