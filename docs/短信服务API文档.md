# 短信服务API文档

## 概述

本文档描述了TMS系统中短信通知服务的API接口，支持阿里云和腾讯云两种短信服务提供商。

## 基础信息

- **服务名称**: 短信通知服务
- **服务路径**: `/sms`
- **支持提供商**: 阿里云、腾讯云
- **认证方式**: 基于角色的权限控制

## 接口列表

### 1. 发送验证码短信

**接口名称**: 发送验证码短信
**功能描述**: 向指定手机号发送验证码短信
**接口地址**: `/sms/verification-code`
**请求方式**: POST

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phone | string | 是 | 手机号 | 13800138000 |
| code | string | 是 | 验证码 | 123456 |

#### 响应参数

```json
{
  "code": 200,
  "body": true,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 2. 发送通用短信通知

**接口名称**: 发送通用短信通知
**功能描述**: 根据模板代码和参数发送自定义短信
**接口地址**: `/sms/send`
**请求方式**: POST
**权限要求**: ADMIN, CUSTOMER_MANAGER

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phone | string | 是 | 手机号 | 13800138000 |
| templateCode | string | 是 | 短信模板代码 | SMS_ORDER_CREATED |
| templateParams | object | 否 | 模板参数 | {"orderId": "123"} |

#### 响应参数

```json
{
  "code": 200,
  "body": true,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 3. 批量发送短信

**接口名称**: 批量发送短信
**功能描述**: 向多个手机号批量发送相同内容的短信
**接口地址**: `/sms/batch-send`
**请求方式**: POST
**权限要求**: ADMIN

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phones | array | 是 | 手机号数组 | ["13800138000", "13900139000"] |
| templateCode | string | 是 | 短信模板代码 | SMS_ORDER_CREATED |
| templateParams | object | 否 | 模板参数 | {"orderId": "123"} |

#### 响应参数

```json
{
  "code": 200,
  "body": 2,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 4. 发送订单状态变更通知

**接口名称**: 发送订单状态变更通知
**功能描述**: 发送订单状态变更的短信通知
**接口地址**: `/sms/order-status-change`
**请求方式**: POST
**权限要求**: ADMIN, CUSTOMER_MANAGER, DISPATCHER

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phone | string | 是 | 手机号 | 13800138000 |
| orderId | string | 是 | 订单ID | ORDER001 |
| oldStatus | string | 是 | 原状态 | 待确认 |
| newStatus | string | 是 | 新状态 | 已确认 |

#### 响应参数

```json
{
  "code": 200,
  "body": true,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 5. 发送订单发货通知

**接口名称**: 发送订单发货通知
**功能描述**: 发送订单发货成功的短信通知
**接口地址**: `/sms/order-shipped`
**请求方式**: POST
**权限要求**: ADMIN, DISPATCHER

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phone | string | 是 | 手机号 | 13800138000 |
| orderId | string | 是 | 订单ID | ORDER001 |
| estimatedArrivalTime | string | 是 | 预计到达时间 | 预计1-3个工作日 |

#### 响应参数

```json
{
  "code": 200,
  "body": true,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 6. 获取短信服务状态

**接口名称**: 获取短信服务状态
**功能描述**: 获取当前短信服务的运行状态和配置信息
**接口地址**: `/sms/status`
**请求方式**: GET

#### 请求参数

无

#### 响应参数

```json
{
  "code": 200,
  "body": {
    "hasAvailableProvider": true,
    "defaultProvider": "阿里云短信服务",
    "availableProviders": ["aliyun", "tencent"],
    "currentProvider": "aliyun"
  },
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

### 7. 测试短信服务

**接口名称**: 测试短信服务
**功能描述**: 发送测试短信验证服务是否正常
**接口地址**: `/sms/test`
**请求方式**: POST
**权限要求**: ADMIN

#### 请求参数

| 参数名 | 类型 | 必填 | 说明 | 示例值 |
|-------|------|-----|------|--------|
| phone | string | 是 | 手机号 | 13800138000 |

#### 响应参数

```json
{
  "code": 200,
  "body": true,
  "message": "操作成功",
  "success": true,
  "timestamp": 1640995200000
}
```

## 短信模板说明

### 阿里云短信模板

| 模板代码 | 模板内容 | 参数说明 |
|---------|----------|----------|
| SMS_ORDER_CREATED | 您的订单${orderId}已创建成功，订单金额：${orderAmount}。感谢您的选择！ | orderId: 订单ID, orderAmount: 订单金额 |
| SMS_ORDER_STATUS_CHANGE | 您的订单${orderId}状态已更新：${oldStatus} -> ${newStatus}。请及时关注订单进展。 | orderId: 订单ID, oldStatus: 原状态, newStatus: 新状态 |
| SMS_ORDER_SHIPPED | 您的订单${orderId}已发货，预计到达时间：${estimatedArrivalTime}。请保持手机畅通，注意查收。 | orderId: 订单ID, estimatedArrivalTime: 预计到达时间 |
| SMS_ORDER_DELIVERED | 您的订单${orderId}已送达，请及时签收。如有问题请联系客服。 | orderId: 订单ID |
| SMS_ORDER_SIGNED | 您的订单${orderId}已签收完成，感谢您的使用！如有问题请联系客服。 | orderId: 订单ID |

### 腾讯云短信模板

| 模板代码 | 模板内容 | 参数说明 |
|---------|----------|----------|
| SMS_ORDER_CREATED | 您的订单{1}已创建成功，订单金额：{2}。感谢您的选择！ | {1}: 订单ID, {2}: 订单金额 |
| SMS_ORDER_STATUS_CHANGE | 您的订单{1}状态已更新：{2} -> {3}。请及时关注订单进展。 | {1}: 订单ID, {2}: 原状态, {3}: 新状态 |
| SMS_ORDER_SHIPPED | 您的订单{1}已发货，预计到达时间：{2}。请保持手机畅通，注意查收。 | {1}: 订单ID, {2}: 预计到达时间 |
| SMS_ORDER_DELIVERED | 您的订单{1}已送达，请及时签收。如有问题请联系客服。 | {1}: 订单ID |
| SMS_ORDER_SIGNED | 您的订单{1}已签收完成，感谢您的使用！如有问题请联系客服。 | {1}: 订单ID |

## 配置说明

### 环境变量配置

```bash
# 阿里云配置
export ALIYUN_ACCESS_KEY_ID=your_access_key_id
export ALIYUN_ACCESS_KEY_SECRET=your_access_key_secret
export ALIYUN_SMS_SIGN_NAME=品达物流

# 腾讯云配置
export TENCENT_SECRET_ID=your_secret_id
export TENCENT_SECRET_KEY=your_secret_key
export TENCENT_SMS_SDK_APP_ID=your_sdk_app_id
export TENCENT_SMS_SIGN_NAME=品达物流

# 短信模板配置
export SMS_TEMPLATE_ORDER_CREATED=SMS_ORDER_CREATED
export SMS_TEMPLATE_ORDER_STATUS_CHANGE=SMS_ORDER_STATUS_CHANGE
export SMS_TEMPLATE_ORDER_SHIPPED=SMS_ORDER_SHIPPED
export SMS_TEMPLATE_ORDER_DELIVERED=SMS_ORDER_DELIVERED
export SMS_TEMPLATE_ORDER_SIGNED=SMS_ORDER_SIGNED
```

### 配置文件示例

```yaml
sms:
  provider: aliyun
  aliyun:
    access-key-id: ${ALIYUN_ACCESS_KEY_ID:your_access_key_id}
    access-key-secret: ${ALIYUN_ACCESS_KEY_SECRET:your_access_key_secret}
    sign-name: ${ALIYUN_SMS_SIGN_NAME:品达物流}
    region-id: cn-hangzhou
  tencent:
    secret-id: ${TENCENT_SECRET_ID:your_secret_id}
    secret-key: ${TENCENT_SECRET_KEY:your_secret_key}
    sdk-app-id: ${TENCENT_SMS_SDK_APP_ID:your_sdk_app_id}
    sign-name: ${TENCENT_SMS_SIGN_NAME:品达物流}
```

## 错误码说明

| 错误码 | 说明 | 解决方案 |
|-------|------|----------|
| 400 | 请求参数错误 | 检查请求参数是否完整和正确 |
| 401 | 未授权访问 | 检查用户是否已登录 |
| 403 | 权限不足 | 检查用户角色是否有权限访问该接口 |
| 500 | 服务器内部错误 | 检查短信服务配置和网络连接 |

## 使用示例

### 发送验证码

```bash
curl -X POST "http://localhost:8080/sms/verification-code" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "phone=13800138000&code=123456"
```

### 发送订单状态变更通知

```bash
curl -X POST "http://localhost:8080/sms/order-status-change" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -H "X-User-Role: ADMIN" \
  -d "phone=13800138000&orderId=ORDER001&oldStatus=待确认&newStatus=已确认"
```

### 测试短信服务

```bash
curl -X POST "http://localhost:8080/sms/test" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -H "X-User-Role: ADMIN" \
  -d "phone=13800138000"
```

## 注意事项

1. **权限控制**: 部分接口需要特定角色权限，请确保用户具有相应权限
2. **模板参数**: 发送短信时需要提供正确的模板参数，参数不匹配会导致发送失败
3. **手机号格式**: 手机号应为11位数字，无需添加国家代码
4. **频率限制**: 短信服务商通常有发送频率限制，请合理控制发送频率
5. **成本控制**: 短信发送会产生费用，请根据实际需求使用
6. **错误处理**: 建议实现重试机制和错误日志记录
7. **测试环境**: 在生产环境使用前，建议先在测试环境验证配置和功能

## 技术支持

如有问题，请联系TMS开发团队或查看系统日志获取详细错误信息。
