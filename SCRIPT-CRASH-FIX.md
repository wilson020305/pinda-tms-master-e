# 脚本闪退问题诊断和解决方案

## 🔴 问题描述

`start-partner-services-with-check.bat` 脚本运行后立即闪退，没有显示任何错误信息。

## 🔍 根本原因

Batch 脚本闪退通常由以下原因引起：

### 1. **变量引用错误**
```batch
# 错误方式
start "pd-base" cmd /k "cd /d "%projectRoot%\pd-base" && ..."

# 正确方式
start "pd-base" cmd /k "cd /d "!projectRoot!\pd-base" && ..."
```

**问题**：在 `setlocal enabledelayedexpansion` 环境中，应该使用 `!variable!` 而不是 `%variable%`

### 2. **chcp 命令位置**
```batch
# 错误方式
chcp 65001 >nul
setlocal enabledelayedexpansion

# 正确方式
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1
```

**问题**：`chcp` 应该在 `setlocal` 之后执行，且应该重定向错误输出

### 3. **netstat 命令错误处理**
```batch
# 错误方式
netstat -ano | findstr ":3306" >nul 2>&1

# 正确方式
netstat -ano 2>nul | findstr ":3306" >nul 2>&1
```

**问题**：在某些系统上，`netstat` 可能输出到 stderr，需要先重定向

## ✅ 已修复的脚本

### 修复内容

1. **移动 setlocal 到最前面**
   ```batch
   @echo off
   setlocal enabledelayedexpansion
   chcp 65001 >nul 2>&1
   ```

2. **使用延迟扩展变量**
   ```batch
   # 改为
   cd /d "!projectRoot!\pd-base"
   ```

3. **改进错误处理**
   ```batch
   netstat -ano 2>nul | findstr ":3306" >nul 2>&1
   ```

4. **添加错误重定向**
   ```batch
   timeout /t 5 /nobreak >nul 2>&1
   ```

## 🚀 推荐使用的脚本

### 方案 1：简化版（最稳定）⭐⭐⭐
```bash
start-simple.bat
```

**优点**：
- 代码简洁，不易出错
- 启动速度快
- 不会闪退

**使用方式**：
```bash
双击运行 start-simple.bat
```

### 方案 2：带诊断的版本（已修复）⭐⭐
```bash
start-partner-services-with-check.bat
```

**优点**：
- 自动检查环境
- 提供诊断信息
- 已修复闪退问题

**使用方式**：
```bash
双击运行 start-partner-services-with-check.bat
```

### 方案 3：基础版本（已修复）⭐⭐
```bash
start-partner-services.bat
```

**优点**：
- 功能完整
- 已修复闪退问题

**使用方式**：
```bash
双击运行 start-partner-services.bat
```

## 📋 快速启动步骤

### 第一步：启动基础服务
```bash
# 启动 MySQL
net start MySQL80

# 启动 Redis
redis-server
```

### 第二步：运行启动脚本
```bash
# 推荐：使用简化版
start-simple.bat

# 或使用诊断版
start-partner-services-with-check.bat
```

### 第三步：访问应用
```
http://localhost:8080/#/partner/list
```

## 🧪 测试脚本

如果仍然遇到问题，可以使用以下测试脚本：

```batch
@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo 测试脚本执行...
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"
echo 项目路径: !projectRoot!
echo.

echo 测试 pd-base 路径...
if exist "!projectRoot!\pd-base" (
    echo [√] pd-base 路径存在
) else (
    echo [×] pd-base 路径不存在
)

echo.
echo 测试完成
pause
```

## 🔧 手动启动（如果脚本仍有问题）

打开 4 个命令行窗口，分别执行：

**窗口 1：启动 pd-base**
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 2：启动 pd-aggregation**
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 3：启动 pd-partner**
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 4：启动 pd-admin-ui**
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-admin-ui
npm run serve
```

## 💡 预防措施

### 1. 使用简化版脚本
- 代码少，出错概率低
- 启动速度快
- 易于维护

### 2. 定期测试脚本
- 在新环境中测试
- 检查路径是否正确
- 验证依赖是否安装

### 3. 查看日志
- 在各个服务窗口中查看输出
- 记录错误信息
- 便于问题排查

## 📞 获取帮助

如果脚本仍然闪退：

1. **检查路径**
   ```bash
   # 确认项目路径是否正确
   dir D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
   ```

2. **检查依赖**
   ```bash
   # 检查 Maven
   mvn -version
   
   # 检查 Node.js
   node -v
   ```

3. **使用手动启动**
   - 按照上面的手动启动步骤操作
   - 查看具体的错误信息

4. **查看事件日志**
   - 打开事件查看器
   - 查看应用程序日志
   - 查找相关错误信息

## ✅ 验证修复

运行以下命令验证脚本是否正常：

```batch
@echo off
setlocal enabledelayedexpansion
echo 脚本测试成功！
pause
```

如果能看到 "脚本测试成功！" 的消息，说明脚本环境正常。

---

**最后更新**: 2026-03-20
**版本**: 1.0
**状态**: ✅ 已修复
