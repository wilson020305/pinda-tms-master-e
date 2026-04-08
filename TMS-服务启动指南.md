# TMS 运输管理系统 - 服务启动指南

## 🎯 问题解决

已修复的问题：
- ✅ **MULTIPART_RELATED 500错误** - Feign版本兼容性问题 
- ✅ **代理连接错误** - 端口配置不一致问题
- ✅ **微服务通信问题** - Ribbon配置修复

## 📋 服务端口配置

| 服务名称 | 端口 | 说明 |
|---------|------|-----|
| pd-admin-ui | 8080 | 前端Vue界面 |
| pd-web-manager | 8161 | Web管理后台 |
| pd-aggregation | 8191 | 聚合服务 |
| MySQL | 3306 | 数据库 |
| Redis | 6379 | 缓存 |

## 🚀 快速启动

### 方法一：一键启动所有服务
```bash
# Windows
start-all-services.bat

# PowerShell  
.\start-all-services.bat
```

### 方法二：分步启动

#### 1. 启动聚合服务
```bash
# Windows
start-aggregation.bat

# PowerShell
.\start-aggregation.bat
```

#### 2. 启动Web管理后台
```bash
# Windows
start-web-manager.bat

# PowerShell  
.\start-web-manager.bat
```

#### 3. 启动前端界面
```bash
cd pd-admin-ui
npm install  # 首次运行
npm run serve
```

## 🔍 服务测试

### 测试脚本
```powershell
# PowerShell
.\test-services.ps1
```

### 手动测试
1. **健康检查**: http://localhost:8161/test/health
2. **Feign测试**: http://localhost:8161/test/feign  
3. **前端界面**: http://localhost:8080
4. **运单管理**: http://localhost:8080/#/waybill/list

## 🛠️ 故障排除

### 1. 端口被占用
```bash
# 查看端口占用
netstat -ano | findstr "8161"
netstat -ano | findstr "8191"  
netstat -ano | findstr "8080"

# 杀死占用进程
taskkill /PID <进程ID> /F
```

### 2. MySQL/Redis 未启动
- 确保MySQL服务在3306端口运行
- 确保Redis服务在6379端口运行
- 检查数据库连接配置

### 3. Maven编译失败
```bash
# 清理重新编译
mvn clean compile -DskipTests
```

### 4. 前端依赖问题
```bash
cd pd-admin-ui
npm install --force
npm run serve
```

## 📊 服务访问地址

启动成功后，可以访问：

- **🖥️ 前端管理界面**: http://localhost:8080
  - 用户名/密码：根据系统配置
  
- **🔧 后端管理接口**: http://localhost:8161
  - Swagger文档：http://localhost:8161/swagger-ui.html
  - 健康检查：http://localhost:8161/test/health
  
- **🔗 聚合服务**: http://localhost:8191
  - 内部服务，主要供其他服务调用

## 📝 常见问题

### Q: 页面显示"Proxy error: ECONNREFUSED"
**A**: 后端服务未启动，请按顺序启动聚合服务和Web管理服务

### Q: 出现MULTIPART_RELATED错误
**A**: 已修复，确保使用最新的配置文件

### Q: 运单管理页面显示空数据
**A**: 确保pd-aggregation服务正常运行，可访问Feign测试接口验证

### Q: 编译错误
**A**: 确保Java版本为1.8，Maven版本3.6+

## 🎉 成功标志

当看到以下日志时，表示服务启动成功：

```
pd-aggregation: Started Application in xxx seconds
pd-web-manager: Started WebManagerApplication in xxx seconds  
pd-admin-ui: Local: http://localhost:8080/
```

现在您可以正常使用TMS运输管理系统了！
