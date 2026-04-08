# pd-aggregation 启动失败 - Nacos 连接问题诊断

## 🔴 问题描述

pd-aggregation 启动失败，日志显示：
```
[NotifyCenter] Start destroying Publisher
[HttpClientBeanHolder] Start destroying common HttpClient
Application finished with exit code: 1
```

## 🔍 根本原因

**Nacos 服务器未启动，但应用尝试连接 Nacos**

### 问题分析

1. **Nacos 未启动**
   - 端口 8848 无监听
   - 进程中无 nacos 服务

2. **配置中 Nacos 被启用**
   - 应用启动时尝试连接 Nacos
   - 连接失败导致应用启动失败

## ✅ 解决方案

### 方案 1：禁用 Nacos（推荐 - 本地开发）

**已修复**：`pd-aggregation/src/main/resources/application.yml`

添加以下配置：
```yaml
spring:
  cloud:
    nacos:
      config:
        enabled: false
      discovery:
        enabled: false
```

### 方案 2：启动 Nacos 服务器（生产环境）

如果需要使用 Nacos：

```bash
# 启动 Nacos
cd D:\nacos-server-2.3.2\nacos\bin
startup.cmd -m standalone
```

**Nacos 访问地址**：http://localhost:8848/nacos

## 📋 配置检查清单

| 服务 | Nacos 配置 | 状态 |
|------|----------|------|
| pd-base | 已禁用 | ✅ |
| pd-aggregation | 已禁用 | ✅ |
| pd-partner | 已禁用 | ✅ |

## 🚀 现在可以启动

修复后，可以直接启动服务：

```bash
# 使用简化版启动脚本
start-simple.bat

# 或手动启动
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

## 🧪 验证修复

启动后检查：

```bash
# 检查 pd-aggregation 是否启动成功
curl http://localhost:8191/tms-api/actuator/health

# 预期响应
{"status":"UP"}
```

## 📊 启动流程

```
1. 启动 MySQL (端口 3306)
   ↓
2. 启动 Redis (端口 6379)
   ↓
3. 运行 start-simple.bat
   ↓
4. 等待 60 秒
   ↓
5. 访问 http://localhost:8080/#/partner/list
```

## 💡 关键点

### 为什么禁用 Nacos？

- **本地开发**：不需要服务注册和发现
- **简化配置**：减少依赖
- **快速启动**：无需启动 Nacos 服务器
- **独立测试**：各服务可独立运行

### 什么时候需要 Nacos？

- **微服务通信**：服务之间需要动态发现
- **配置管理**：集中管理配置
- **生产环境**：需要服务治理
- **多机部署**：服务分布在不同机器

## 🔧 其他可能的问题

### 问题 1：Redis 连接失败
```bash
# 启动 Redis
redis-server
```

### 问题 2：MySQL 连接失败
```bash
# 启动 MySQL
net start MySQL80
```

### 问题 3：端口被占用
```bash
# 查找占用进程
netstat -ano | findstr ":8191"

# 杀死进程
taskkill /PID <PID> /F
```

## 📁 修改的文件

```
pd-aggregation/src/main/resources/application.yml
```

**修改内容**：添加 Nacos 禁用配置

```yaml
spring:
  cloud:
    nacos:
      config:
        enabled: false
      discovery:
        enabled: false
```

## ✅ 验证清单

- [ ] Nacos 配置已禁用
- [ ] Redis 已启动
- [ ] MySQL 已启动
- [ ] 运行启动脚本
- [ ] pd-aggregation 启动成功
- [ ] 访问前端页面正常

## 📞 如果仍有问题

### 检查日志

在 pd-aggregation 启动窗口查看完整日志，查找错误信息

### 手动启动调试

```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e
```

### 清理缓存重试

```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn clean
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

---

**最后更新**: 2026-03-20
**版本**: 1.0
**状态**: ✅ 已修复
