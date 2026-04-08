# pd-aggregation 启动失败诊断和修复指南

## 🔴 问题描述

**错误信息**：
```
系统接口500异常
服务器内部错误，请稍后重试
```

**构建失败**：
```
[ERROR] Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:2.2.13.RELEASE:run (default-cli) on project pd-aggregation: Application finished with exit code: 1
```

## 🔍 根本原因

**Redis 连接地址配置错误**

配置文件 `pd-aggregation/src/main/resources/application.yml` 中的 Redis 地址被配置为：
```yaml
redis:
  host: 192.168.0.188  # ❌ 错误的地址
  port: 6379
```

但本地 Redis 运行在 `localhost`，导致连接失败。

## ✅ 解决方案

### 方案一：使用修复脚本（推荐）

#### Windows Batch 脚本
```bash
fix-aggregation-startup.bat
```

#### PowerShell 脚本
```powershell
.\fix-aggregation-startup.ps1
```

### 方案二：手动修复

1. **打开配置文件**
   ```
   pd-aggregation/src/main/resources/application.yml
   ```

2. **修改 Redis 配置**
   
   **修改前**：
   ```yaml
   redis:
     host: 192.168.0.188
     port: 6379
   ```
   
   **修改后**：
   ```yaml
   redis:
     host: localhost
     port: 6379
   ```

3. **清理 Maven 缓存**
   ```bash
   cd pd-aggregation
   rmdir /s /q target
   ```

4. **重新启动服务**
   ```bash
   mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
   ```

## 📋 修复步骤详解

### 步骤 1：检查 Redis 是否运行

```bash
# 检查 Redis 端口
netstat -ano | findstr ":6379"

# 如果没有输出，说明 Redis 未启动
# 启动 Redis
redis-server
```

### 步骤 2：修改配置文件

编辑 `pd-aggregation/src/main/resources/application.yml`：

```yaml
server:
  port: 8191
  servlet:
    context-path: /tms-api

spring:
  application:
    name: pd-aggregation
  profiles:
    active: local
  
  redis:
    host: localhost          # ✅ 改为 localhost
    port: 6379
    password: 
    database: 0
    timeout: 10000ms
    lettuce:
      pool:
        max-active: 8
        max-wait: -1ms
        max-idle: 8
        min-idle: 0
```

### 步骤 3：清理构建缓存

```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
rmdir /s /q target
```

### 步骤 4：重新启动服务

```bash
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

## 🧪 验证修复

### 检查服务是否启动成功

1. **查看日志输出**
   ```
   (♥◠‿◠)ﾉﾞ  品达TMS系统启动成功   ლ(´ڡ`ლ)ﾞ
   ```

2. **检查服务健康状态**
   ```bash
   curl http://localhost:8191/tms-api/actuator/health
   ```

3. **访问前端**
   ```
   http://localhost:8080/#/partner/list
   ```

## 🐛 常见问题

### 问题 1：修改后仍然启动失败

**解决方案**：
1. 确保 Redis 已启动
2. 清理 Maven 缓存：`rmdir /s /q target`
3. 重新编译：`mvn clean install -DskipTests`
4. 重新启动服务

### 问题 2：Redis 连接超时

**解决方案**：
```bash
# 检查 Redis 是否运行
redis-cli ping

# 如果返回 PONG，说明 Redis 正常
# 如果无法连接，启动 Redis
redis-server
```

### 问题 3：端口 8191 被占用

**解决方案**：
```bash
# 查找占用端口的进程
netstat -ano | findstr ":8191"

# 杀死进程（替换 PID）
taskkill /PID <PID> /F
```

### 问题 4：Maven 编译错误

**解决方案**：
```bash
# 清理所有缓存
mvn clean

# 重新下载依赖
mvn dependency:resolve

# 重新编译
mvn compile
```

## 📊 配置文件检查清单

- [ ] Redis 地址改为 `localhost`
- [ ] Redis 端口为 `6379`
- [ ] 服务端口为 `8191`
- [ ] 上下文路径为 `/tms-api`
- [ ] 日志级别配置正确
- [ ] 没有数据库连接配置（聚合层不需要）

## 🔧 相关配置文件

| 文件 | 位置 | 说明 |
|------|------|------|
| application.yml | `pd-aggregation/src/main/resources/` | 主配置文件 |
| pom.xml | `pd-aggregation/` | Maven 依赖配置 |
| AggregationApplication.java | `pd-aggregation/src/main/java/com/itheima/pinda/` | 启动类 |

## 📝 修复记录

| 时间 | 问题 | 解决方案 |
|------|------|--------|
| 2026-03-20 | Redis 地址错误 | 改为 localhost |
| - | - | - |

## 💡 预防措施

1. **定期检查配置文件**
   - 确保 Redis 地址正确
   - 确保所有端口配置无冲突

2. **启动前检查清单**
   - [ ] MySQL 已启动
   - [ ] Redis 已启动
   - [ ] 端口未被占用
   - [ ] 配置文件正确

3. **使用启动脚本**
   - 使用 `start-partner-services.bat` 自动检查和启动

## 📞 技术支持

如遇到其他问题，请：
1. 查看完整的启动日志
2. 检查 Redis 连接状态
3. 验证配置文件内容
4. 查阅相关文档

---

**最后更新**: 2026-03-20
**版本**: 1.0
