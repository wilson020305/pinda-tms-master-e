# TMS微服务功能测试指南

## 🚀 当前启动的微服务

### 主服务：pd-aggregation (聚合服务)
- **端口**: 8191
- **基础URL**: `http://localhost:8191/tms-api`
- **Swagger文档**: `http://localhost:8191/tms-api/swagger-ui.html`

## 📋 可测试的功能模块

### 1. 🔐 用户认证模块

#### 登录功能 ✅ 已测试通过
```bash
POST /test/user/login
{
  "username": "admin",
  "password": "123456"
}
```

**测试账号**:
- 管理员: `admin` / `123456`
- 客户: `customer` / `123456`
- 客户经理: `manager` / `123456`

#### 其他认证接口
- `GET /health` - 健康检查
- `GET /status` - 系统状态
- `GET /api-info` - API信息

### 2. 📦 订单管理模块

#### 订单创建流程
```bash
# 第一步：验证发货人信息
POST /order-create/step1/validate-sender
{
  "senderName": "张三",
  "senderPhone": "13800138000",
  "senderAddress": "北京市朝阳区xxx"
}

# 第二步：验证收货人信息
POST /order-create/step2/validate-receiver
{
  "receiverName": "李四",
  "receiverPhone": "13900139000",
  "receiverAddress": "上海市浦东新区xxx"
}

# 第三步：验证货物信息
POST /order-create/step3/validate-cargo
{
  "cargoInfos": [
    {
      "name": "文件",
      "goodsType": "1",
      "quantity": 1,
      "weight": 0.5,
      "volume": 0.1,
      "value": 100
    }
  ]
}

# 第四步：计算价格
POST /order-create/step4/calculate-price
{
  "senderAddress": "北京市朝阳区xxx",
  "receiverAddress": "上海市浦东新区xxx",
  "cargoInfos": [...]
}

# 第五步：确认下单
POST /order-create/step5/confirm-order
{
  "senderName": "张三",
  "senderPhone": "13800138000",
  "senderAddress": "北京市朝阳区xxx",
  "receiverName": "李四",
  "receiverPhone": "13900139000", 
  "receiverAddress": "上海市浦东新区xxx",
  "cargoInfos": [...],
  "amount": 50.00
}
```

#### 订单查询管理
```bash
# 创建订单
POST /order/create

# 分页查询订单
GET /order/page?page=1&pageSize=10&status=1

# 查询订单详情
GET /order/{orderId}

# 根据订单号查询
GET /order/no/{orderNo}

# 根据状态查询订单
GET /order/status/{status}

# 更新订单状态
PUT /order/{orderId}/status?status=2&reason=已发货

# 取消订单
PUT /order/{orderId}/cancel?reason=客户取消

# 删除订单
DELETE /order/{orderId}

# 获取订单统计
GET /order/statistics
```

### 3. 👥 客户管理模块

```bash
# 分页查询客户列表
GET /customer/page?page=1&size=10&keyword=张三&status=1

# 查询客户详情
GET /customer/{customerId}

# 创建客户
POST /customer/create
{
  "name": "张三",
  "phone": "13800138000",
  "email": "zhangsan@example.com",
  "address": "北京市朝阳区xxx"
}

# 更新客户信息
PUT /customer/{customerId}

# 删除客户
DELETE /customer/{customerId}

# 客户统计信息
GET /customer/statistics
```

### 4. 🏢 组织管理模块

```bash
# 查询组织列表
GET /org/list

# 查询组织详情
GET /org/{orgId}

# 创建组织
POST /org/create

# 更新组织
PUT /org/{orgId}

# 删除组织
DELETE /org/{orgId}
```

### 5. 👤 用户管理模块

```bash
# 分页查询用户
GET /user/page?page=1&pageSize=10

# 查询用户详情
GET /user/{userId}

# 创建用户
POST /user/create
{
  "username": "testuser",
  "password": "123456",
  "realName": "测试用户",
  "phone": "13800138000",
  "email": "test@example.com"
}

# 更新用户
PUT /user/{userId}

# 删除用户
DELETE /user/{userId}

# 重置密码
PUT /user/{userId}/reset-password
```

### 6. 🔑 权限管理模块

```bash
# 查询角色列表
GET /role/list

# 查询权限列表
GET /permission/list

# 分配用户角色
POST /user/{userId}/roles
{
  "roleIds": ["1", "2"]
}

# 查询用户权限
GET /user/{userId}/permissions

# 检查用户权限
GET /permission/check?userId={userId}&permission={permission}
```

### 7. 📊 数据字典模块

```bash
# 分页查询字典
GET /authority/dictionary/page?current=1&size=10

# 查询字典详情
GET /authority/dictionary/{id}

# 根据编码查询字典
GET /authority/dictionary/code/{code}

# 创建字典
POST /authority/dictionary/create

# 更新字典
PUT /authority/dictionary/{id}

# 删除字典
DELETE /authority/dictionary/{id}
```

### 8. 📱 移动端专用接口

```bash
# 快递员相关
GET /app/courier/orders - 快递员订单列表
GET /app/courier/profile - 快递员个人信息

# 司机相关  
GET /app/driver/jobs - 司机任务列表
GET /app/driver/profile - 司机个人信息
```

## 🧪 测试建议

### 1. 基础功能测试
1. **登录测试** ✅ - 使用不同角色账号登录
2. **订单创建** - 完整的5步下单流程
3. **订单查询** - 分页查询、条件筛选
4. **价格计算** - 不同地址和货物的价格计算

### 2. 权限测试
1. **管理员权限** - 测试所有管理功能
2. **客户权限** - 测试下单和查询功能
3. **客户经理权限** - 测试客户管理功能

### 3. 数据验证测试
1. **必填字段验证** - 测试空值提交
2. **数据格式验证** - 测试手机号、邮箱格式
3. **业务逻辑验证** - 测试订单状态流转

### 4. 异常情况测试
1. **网络异常** - 测试超时和重试
2. **数据异常** - 测试错误数据处理
3. **权限异常** - 测试无权限访问

## 🔧 测试工具推荐

### 1. Postman测试
- 导入Swagger文档生成测试集合
- 设置环境变量和认证Token
- 批量执行测试用例

### 2. 微信开发者工具
- 在小程序中直接测试API调用
- 查看网络请求和响应
- 调试前端交互逻辑

### 3. 浏览器测试
- 访问Swagger文档进行在线测试
- 使用浏览器开发者工具查看请求

## 📞 技术支持

如果在测试过程中遇到问题：

1. **查看日志** - 检查后端服务控制台日志
2. **检查数据库** - 确认数据是否正确写入
3. **验证权限** - 确认用户有相应的操作权限
4. **网络连接** - 确认服务地址和端口正确

## 🎯 重点测试功能

根据小程序需求，建议重点测试：

1. **用户登录** ✅ - 已验证通过
2. **订单创建流程** - 5步下单流程
3. **价格计算** - 运费计算准确性
4. **订单查询** - 个人订单列表
5. **订单状态更新** - 发货状态修改

开始测试吧！🚀
