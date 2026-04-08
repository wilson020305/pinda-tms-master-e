# TMS前后端连接问题完整解决方案

## 🚨 问题描述

根据测试结果，TMS系统存在以下问题：
- ✅ 前端服务在8081端口正常运行
- ❌ 后端服务在8191端口无法访问
- ❌ 前端代理配置无法工作
- ❌ 所有API请求都返回 "Failed to fetch"

## 🔍 根本原因分析

### 1. **后端服务未启动**
- 端口8191没有被占用
- 后端JAR文件可能不存在或未构建
- Java环境可能有问题

### 2. **代理配置依赖后端服务**
- Vue代理配置指向 `http://localhost:8191`
- 如果后端服务未启动，代理无法转发请求
- 导致所有 `/api/*` 请求失败

### 3. **CORS问题**
- 后端服务未启动，无法处理CORS预检请求
- 浏览器阻止跨域请求

## ✅ 解决方案

### 步骤1：检查后端服务状态
```bash
# 运行后端服务检查工具
check-backend.bat
```

### 步骤2：启动后端服务
如果后端服务未启动，需要：

1. **检查Java环境**
   ```bash
   java -version
   ```

2. **构建后端项目**
   ```bash
   cd ../pd-aggregation
   mvn clean package
   ```

3. **启动后端服务**
   ```bash
   java -jar target/pd-aggregation-1.0.0-SNAPSHOT.jar
   ```

### 步骤3：验证后端服务
```bash
# 测试后端服务
curl http://localhost:8191

# 测试后端API
curl http://localhost:8191/tms-api

# 测试具体接口
curl http://localhost:8191/tms-api/authority/anno/login
```

### 步骤4：重新测试前端代理
后端服务启动成功后：

1. **使用代理调试工具**
   - 访问：`http://localhost:8081/proxy-debug.html`
   - 运行"完整测试"

2. **使用API测试工具**
   - 访问：`http://localhost:8081/api-test.html`
   - 测试代理配置

## 🔧 故障排除

### 问题1：后端服务启动失败
**可能原因**：
- Java版本不兼容
- 数据库连接失败
- Redis连接失败
- 端口被占用

**解决方法**：
```bash
# 检查Java版本
java -version

# 检查端口占用
netstat -ano | findstr ":8191"

# 查看启动日志
tail -f logs/application.log
```

### 问题2：代理配置不工作
**可能原因**：
- 后端服务未启动
- Vue配置文件错误
- 端口配置不匹配

**解决方法**：
1. 确保后端服务在8191端口运行
2. 检查 `vue.config.js` 中的代理配置
3. 重启前端开发服务器

### 问题3：CORS错误
**可能原因**：
- 后端服务未启动
- 后端CORS配置错误
- 代理配置问题

**解决方法**：
1. 启动后端服务
2. 检查后端CORS配置
3. 使用Vue代理避免CORS问题

## 📋 完整的启动流程

### 1. **启动后端服务**
```bash
# 进入后端目录
cd ../pd-aggregation

# 构建项目
mvn clean package

# 启动服务
java -jar target/pd-aggregation-1.0.0-SNAPSHOT.jar
```

### 2. **启动前端服务**
```bash
# 进入前端目录
cd ../pd-admin-ui

# 启动开发服务器
npm run dev
```

### 3. **验证连接**
```bash
# 测试后端
curl http://localhost:8191

# 测试前端
curl http://localhost:8081

# 测试代理
curl http://localhost:8081/api/authority/menu/router
```

## 🎯 验证修复效果

修复完成后，应该能看到：

1. ✅ 后端服务在8191端口正常运行
2. ✅ 前端服务在8081端口正常运行
3. ✅ 代理配置正常工作
4. ✅ API请求能正确转发
5. ✅ 浏览器Network面板显示正常的网络活动

## 📞 如果仍有问题

### 1. **检查系统环境**
- Node.js版本：8.9+
- Java版本：8+
- 端口8081和8191是否可用

### 2. **检查网络配置**
- 防火墙设置
- 杀毒软件设置
- 本地网络配置

### 3. **检查项目配置**
- 后端配置文件中的端口设置
- 前端Vue配置文件中的代理设置
- 数据库和Redis连接配置

### 4. **使用诊断工具**
- `emergency-fix.bat` - 紧急修复工具
- `check-backend.bat` - 后端服务检查工具
- `proxy-debug.html` - 代理配置调试工具
- `api-test.html` - API连接测试工具

## 🔍 调试技巧

### 1. **查看服务日志**
- 前端：Vue开发服务器控制台
- 后端：Java应用启动日志

### 2. **使用网络工具**
- 浏览器开发者工具Network面板
- curl命令行工具
- Postman等API测试工具

### 3. **检查端口状态**
```bash
# Windows
netstat -ano | findstr ":8081"
netstat -ano | findstr ":8191"

# Linux/Mac
netstat -tulpn | grep :8081
netstat -tulpn | grep :8191
```

## 📊 成功指标

当问题解决后，你应该能看到：

1. **后端服务**：`http://localhost:8191` 返回正常响应
2. **前端服务**：`http://localhost:8081` 正常加载
3. **代理测试**：`http://localhost:8081/api/*` 请求成功
4. **API调用**：登录等接口正常工作
5. **网络活动**：浏览器显示正常的请求和响应

---

**注意**：本解决方案基于当前测试结果，主要问题是后端服务未启动。请按照步骤逐一检查和修复。
