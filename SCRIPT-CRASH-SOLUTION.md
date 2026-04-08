# 脚本闪退问题 - 解决方案总结

## 🔴 问题

`start-partner-services-with-check.bat` 脚本闪退

## ✅ 解决方案

### 原因分析

脚本中存在以下问题导致闪退：

1. **变量引用错误** - 在 `setlocal enabledelayedexpansion` 中应使用 `!var!` 而不是 `%var%`
2. **命令顺序错误** - `chcp` 应在 `setlocal` 之后
3. **错误处理不完善** - 某些命令的错误输出未正确处理

### 修复方案

已修复以下脚本：
- ✅ `start-partner-services-with-check.bat` - 已修复
- ✅ `start-partner-services.bat` - 已修复
- ✅ `start-simple.bat` - 新建（最稳定）

## 🚀 推荐使用

### 最稳定方案（推荐）⭐⭐⭐

```bash
start-simple.bat
```

**特点**：
- 代码简洁，不易出错
- 不会闪退
- 启动速度快

**使用步骤**：
1. 启动 MySQL：`net start MySQL80`
2. 启动 Redis：`redis-server`
3. 双击运行：`start-simple.bat`
4. 访问：http://localhost:8080/#/partner/list

### 备选方案

如果需要诊断功能，使用：
```bash
start-partner-services-with-check.bat
```

## 📋 快速启动流程

```
1. 启动 MySQL
   ↓
2. 启动 Redis
   ↓
3. 双击 start-simple.bat
   ↓
4. 等待 60 秒
   ↓
5. 访问 http://localhost:8080/#/partner/list
```

## 🧪 验证

启动后，检查以下地址：

| 服务 | 地址 | 预期 |
|------|------|------|
| 前端 | http://localhost:8080 | 页面加载 |
| 合作伙伴列表 | http://localhost:8080/#/partner/list | 显示列表 |
| 聚合服务 | http://localhost:8191/tms-api/actuator/health | {"status":"UP"} |
| 合作伙伴API | http://localhost:8211/partner-api/actuator/health | {"status":"UP"} |

## 📁 相关文件

| 文件 | 说明 |
|------|------|
| `start-simple.bat` | 简化版启动脚本（推荐） |
| `start-partner-services-with-check.bat` | 诊断版启动脚本（已修复） |
| `start-partner-services.bat` | 基础启动脚本（已修复） |
| `SCRIPT-CRASH-FIX.md` | 详细修复说明 |

## 💡 如果仍然有问题

### 方案 1：手动启动

打开 4 个命令行窗口：

```bash
# 窗口 1
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 2
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 3
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true

# 窗口 4
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-admin-ui
npm run serve
```

### 方案 2：检查环境

```bash
# 检查 Maven
mvn -version

# 检查 Node.js
node -v

# 检查 MySQL
netstat -ano | findstr ":3306"

# 检查 Redis
netstat -ano | findstr ":6379"
```

---

**状态**: ✅ 已解决
**最后更新**: 2026-03-20
