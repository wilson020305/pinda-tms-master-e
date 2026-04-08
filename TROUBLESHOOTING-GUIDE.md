# 合作伙伴列表微服务启动问题总结和解决方案

## 📋 问题汇总

### 问题 1：pd-base 启动失败 - 端口 8185 被占用

**错误信息**：
```
Web server failed to start. Port 8185 was already in use.
```

**原因**：端口 8185 被另一个 Java 进程占用

**解决方案**：
```bash
# 杀死占用进程
taskkill /PID 25688 /F
```

**状态**：✅ 已解决

---

### 问题 2：pd-aggregation 启动失败 - Redis 连接错误

**错误信息**：
```
系统接口500异常
服务器内部错误，请稍后重试
```

**根本原因**：Redis 连接地址配置错误
- 配置文件中 Redis 地址：`192.168.0.188`
- 实际本地 Redis 地址：`localhost`

**修复内容**：
```yaml
# 修改前
redis:
  host: 192.168.0.188

# 修改后
redis:
  host: localhost
```

**修复文件**：`pd-aggregation/src/main/resources/application.yml`

**状态**：✅ 已解决

---

## 🔧 快速修复工具

### 1. 端口占用修复脚本
- **fix-port-8185.bat** - 修复端口 8185 被占用
- **fix-port-8185.ps1** - PowerShell 版本

### 2. pd-aggregation 修复脚本
- **fix-aggregation-startup.bat** - 修复 pd-aggregation 启动失败
- **fix-aggregation-startup.ps1** - PowerShell 版本

### 3. 启动脚本
- **start-partner-services.bat** - 基础启动脚本
- **start-partner-services-with-check.bat** - 带诊断的启动脚本
- **start-partner-services.ps1** - PowerShell 版本

---

## 🚀 正确的启动流程

### 第一步：检查前置条件

```bash
# 1. 检查 MySQL 是否运行
netstat -ano | findstr ":3306"

# 2. 检查 Redis 是否运行
netstat -ano | findstr ":6379"

# 3. 检查 Maven 是否安装
mvn -version

# 4. 检查 Node.js 是否安装
node -v
```

### 第二步：启动基础服务

```bash
# 启动 MySQL（如果未启动）
net start MySQL80

# 启动 Redis（如果未启动）
redis-server
```

### 第三步：启动微服务

**方式一：使用诊断启动脚本（推荐）**
```bash
start-partner-services-with-check.bat
```

**方式二：使用基础启动脚本**
```bash
start-partner-services.bat
```

**方式三：手动启动**

打开 4 个命令行窗口，分别执行：

```bash
# 窗口 1：启动 pd-base
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 2：启动 pd-aggregation
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 3：启动 pd-partner
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 4：启动 pd-admin-ui
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-admin-ui
npm run serve
```

### 第四步：验证服务

```bash
# 检查 pd-base 健康状态
curl http://localhost:8185/actuator/health

# 检查 pd-aggregation 健康状态
curl http://localhost:8191/tms-api/actuator/health

# 检查 pd-partner 健康状态
curl http://localhost:8211/partner-api/actuator/health

# 访问前端
http://localhost:8080/#/partner/list
```

---

## 📊 服务启动顺序和时间

| 序号 | 服务 | 端口 | 启动时间 | 依赖 |
|------|------|------|--------|------|
| 1 | pd-base | 8185 | 10-15s | MySQL, Redis |
| 2 | pd-aggregation | 8191 | 15-20s | pd-base, Redis |
| 3 | pd-partner | 8211 | 10-15s | MySQL, Redis |
| 4 | pd-admin-ui | 8080 | 5-10s | 无 |

**总启动时间**：约 40-60 秒

---

## 🧪 故障排除

### 问题：服务启动后仍然显示 500 错误

**检查清单**：
1. [ ] 所有 4 个微服务都已启动
2. [ ] Redis 连接正常
3. [ ] MySQL 连接正常
4. [ ] 浏览器缓存已清除
5. [ ] 查看浏览器控制台错误信息

**解决步骤**：
```bash
# 1. 查看后端日志
# 检查各个服务的启动窗口是否有错误信息

# 2. 检查 Redis 连接
redis-cli ping

# 3. 检查 MySQL 连接
mysql -u root -p

# 4. 清除浏览器缓存
# 按 F12 打开开发者工具
# 右键刷新按钮 -> 清空缓存并硬性重新加载

# 5. 重启所有服务
# 关闭所有服务窗口
# 重新运行启动脚本
```

### 问题：某个服务启动失败

**检查步骤**：
1. 查看启动窗口的错误信息
2. 检查相关的配置文件
3. 检查依赖的服务是否已启动
4. 清理 Maven 缓存：`mvn clean`
5. 重新启动服务

### 问题：端口被占用

**查找占用进程**：
```bash
netstat -ano | findstr ":8080"
netstat -ano | findstr ":8185"
netstat -ano | findstr ":8191"
netstat -ano | findstr ":8211"
```

**杀死进程**：
```bash
taskkill /PID <PID> /F
```

---

## 📁 相关文件位置

| 文件 | 位置 | 说明 |
|------|------|------|
| pd-base 配置 | `pd-base/src/main/resources/application.yml` | 基础服务配置 |
| pd-aggregation 配置 | `pd-aggregation/src/main/resources/application.yml` | 聚合服务配置 |
| pd-partner 配置 | `pd-partner/src/main/resources/application.yml` | 合作伙伴服务配置 |
| 启动脚本 | 项目根目录 | 各种启动脚本 |
| 修复脚本 | 项目根目录 | 各种修复脚本 |
| 日志文件 | `logs/partner-services/` | 服务日志 |

---

## 💡 最佳实践

### 1. 启动前检查
```bash
# 创建一个检查脚本
start-partner-services-with-check.bat
```

### 2. 定期清理缓存
```bash
# 清理 Maven 缓存
mvn clean

# 清理 npm 缓存
npm cache clean --force
```

### 3. 监控服务状态
```bash
# 定期检查服务健康状态
curl http://localhost:8191/tms-api/actuator/health
curl http://localhost:8211/partner-api/actuator/health
```

### 4. 查看日志
```bash
# 实时查看日志
# 在各个服务的启动窗口中查看输出
```

---

## 📞 获取帮助

### 查看文档
- `PARTNER-SERVICES-STARTUP-GUIDE.md` - 启动指南
- `FIX-AGGREGATION-STARTUP.md` - pd-aggregation 修复指南
- `合作伙伴管理模块开发总结.md` - 功能文档

### 检查日志
```
D:\pinda-tms-master-e\pinda-tms-master-e\logs\partner-services\
```

### 常见错误代码
- **500** - 服务器内部错误，检查后端日志
- **404** - 接口不存在，检查 API 路径
- **503** - 服务不可用，检查服务是否启动

---

## ✅ 验证清单

启动完成后，请检查以下项目：

- [ ] pd-base 已启动（端口 8185）
- [ ] pd-aggregation 已启动（端口 8191）
- [ ] pd-partner 已启动（端口 8211）
- [ ] pd-admin-ui 已启动（端口 8080）
- [ ] Redis 已连接
- [ ] MySQL 已连接
- [ ] 前端页面可以访问
- [ ] 合作伙伴列表可以加载
- [ ] 没有 500 错误

---

**最后更新**: 2026-03-20
**版本**: 1.0
**状态**: ✅ 所有问题已解决
