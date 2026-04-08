# TMS运输管理系统 - 完整接口测试计划

## 📋 测试概述

### 测试目标
- 验证所有API接口的功能正确性
- 确保接口响应格式符合规范
- 测试异常情况的处理
- 验证数据库操作的正确性
- 确保系统的稳定性和性能

### 测试环境
- **后端服务**: http://localhost:8191/tms-api
- **数据库**: MySQL 8.0 (localhost:3306/pinda_tms)
- **Redis**: localhost:6379 (无密码)
- **JDK版本**: 1.8

## 🎯 测试分类

### 1. 核心业务接口测试
#### 1.1 用户认证模块
- [x] 用户登录 - `/test/user/login`
- [x] 权限验证 - `/test/user/permission`
- [ ] 用户注册 - `/user/register`
- [ ] 密码重置 - `/user/reset-password`
- [ ] 登出 - `/user/logout`

#### 1.2 订单管理模块
- [x] 订单分页查询 - `/order/page`
- [x] 订单创建 - `/order/create`
- [x] 订单详情查询 - `/order-management/detail/{id}`
- [x] 订单状态更新 - `/order-management/{id}/status`
- [x] 订单统计信息 - `/order-management/statistics`
- [ ] 订单取消 - `/order/{id}/cancel`
- [ ] 订单修改 - `/order/{id}/update`

#### 1.3 订单创建流程
- [x] 发货人信息验证 - `/order-create/step1/validate-sender`
- [x] 收货人信息验证 - `/order-create/step2/validate-receiver`
- [x] 货物信息验证 - `/order-create/step3/validate-cargo`
- [x] 价格计算 - `/test/order/calculate-price`

#### 1.4 地址管理模块
- [x] 地址列表查询 - `/address/list`
- [ ] 地址添加 - `/address/add` (需修复)
- [ ] 地址修改 - `/address/{id}/update`
- [ ] 地址删除 - `/address/{id}/delete`
- [ ] 设置默认地址 - `/address/{id}/set-default`

#### 1.5 物流跟踪模块
- [x] 订单轨迹查询 - `/order-tracking/{orderId}/trace`
- [ ] 实时位置更新 - `/tracking/location/update`
- [ ] 轨迹历史查询 - `/tracking/history/{orderId}`

### 2. 管理后台接口测试
#### 2.1 司机管理
- [x] 司机任务分页查询 - `/appDriver/page` (需修复数据库)
- [x] 管理后台司机任务查询 - `/webManager/driverJob/page`
- [ ] 司机信息管理 - `/driver/manage`

#### 2.2 快递员管理
- [ ] 快递员任务分页查询 - `/appCourier/page` (需修复数据库)
- [ ] 管理后台取派任务查询 - `/webManager/taskPickupDispatchJob/page` (需修复数据库)

#### 2.3 运输订单管理
- [ ] 管理后台运输订单查询 - `/webManager/transportOrder/page` (需修复数据库)

### 3. 基础数据接口测试
#### 3.1 快递公司
- [x] 快递公司列表 - `/express/companies`
- [ ] 快递公司详情 - `/express/companies/{id}`

#### 3.2 价格管理
- [x] 价格模板查询 - `/pricing/templates`
- [ ] 价格计算规则 - `/pricing/rules`

#### 3.3 系统配置
- [x] 系统配置信息 - `/system/config`
- [ ] 系统参数设置 - `/system/settings`

### 4. 文件管理接口测试
- [x] 文件上传测试 - `/file/upload-test`
- [ ] 文件上传 - `/file/upload`
- [ ] 文件下载 - `/file/download/{id}`
- [ ] 文件删除 - `/file/delete/{id}`

### 5. API文档接口测试
- [x] 健康检查 - `/api-doc/health`
- [x] API信息查询 - `/api-info`
- [x] API文档列表 - `/api-doc/list`
- [x] 用户管理API列表 - `/api-doc/user-management-apis`
- [x] 订单管理API列表 - `/api-doc/order-management-apis`
- [x] 权限管理API列表 - `/api-doc/authority-management-apis`
- [x] API测试工具 - `/api-doc/test-tool`

### 6. 合作伙伴接口测试
- [x] 合作伙伴客户列表 - `/partner/customers`

## 📊 测试执行计划

### 阶段1: 基础功能测试 (已完成)
- ✅ 健康检查和系统状态
- ✅ 用户认证基础功能
- ✅ 订单基础CRUD操作
- ✅ 地址管理基础功能

### 阶段2: 数据库修复和完整功能测试 (进行中)
- 🔄 修复数据库表结构
- 🔄 司机和快递员管理功能
- 🔄 运输订单管理功能
- 🔄 完整的订单流程测试

### 阶段3: 异常情况和边界测试
- [ ] 参数验证测试
- [ ] 权限控制测试
- [ ] 并发访问测试
- [ ] 大数据量测试

### 阶段4: 性能和稳定性测试
- [ ] 接口响应时间测试
- [ ] 系统负载测试
- [ ] 内存泄漏检测
- [ ] 长时间运行稳定性

## 🧪 测试用例设计

### 测试数据准备
```sql
-- 用户测试数据
INSERT INTO pd_auth_user (id, username, password, real_name, phone, email, status) 
VALUES (1, 'admin', '123456', '管理员', '13800138000', 'admin@pinda.com', 1);

-- 订单测试数据
INSERT INTO pd_order (id, order_no, sender_name, receiver_name, status) 
VALUES ('order_001', 'TMS202508190001', '张三', '李四', 1);
```

### 测试脚本结构
```javascript
// 测试配置
const TEST_CONFIG = {
  baseUrl: 'http://localhost:8191/tms-api',
  timeout: 10000,
  retryCount: 3
};

// 测试分类
const TEST_CATEGORIES = {
  AUTHENTICATION: '用户认证',
  ORDER_MANAGEMENT: '订单管理',
  ADDRESS_MANAGEMENT: '地址管理',
  LOGISTICS_TRACKING: '物流跟踪',
  SYSTEM_CONFIG: '系统配置'
};
```

## 📈 测试结果评估标准

### 成功标准
- **功能正确性**: 100%的核心功能正常
- **响应时间**: 95%的接口响应时间 < 2秒
- **错误处理**: 所有异常情况都有合适的错误信息
- **数据一致性**: 数据库操作保持ACID特性

### 质量指标
- **接口成功率**: ≥ 95%
- **响应时间**: 平均 < 1秒，最大 < 5秒
- **错误率**: < 5%
- **覆盖率**: 核心业务流程 100%覆盖

## 📝 测试报告模板

### 测试执行记录
- 测试时间
- 测试环境
- 测试数据
- 执行结果
- 问题记录
- 修复建议

### 问题分类
- **P0 - 阻塞性**: 影响核心功能，必须立即修复
- **P1 - 严重**: 影响主要功能，需要优先修复
- **P2 - 一般**: 影响次要功能，可以延后修复
- **P3 - 轻微**: 不影响功能，优化建议

## 🔄 持续集成

### 自动化测试
- 每次代码提交后自动运行基础测试
- 每日定时运行完整测试套件
- 发布前运行全量回归测试

### 监控告警
- 接口响应时间监控
- 错误率监控
- 系统资源监控
- 数据库性能监控

---

**测试计划制定完成，开始执行测试！** 🚀
