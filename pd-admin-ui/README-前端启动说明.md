# TMS前端启动说明

## 🚀 快速启动

### 方法1：使用启动脚本（推荐）

#### Windows用户
双击运行 `start-simple-fixed.bat` 文件

#### PowerShell用户
右键选择"使用PowerShell运行" `start-simple-fixed.ps1` 文件

### 方法2：手动启动

```bash
# 1. 进入前端目录
cd pd-admin-ui

# 2. 清理端口占用（如果有）
# Windows: netstat -ano | findstr :3000
# 然后: taskkill /f /pid <进程ID>

# 3. 启动开发服务器
npm run dev
```

## 🌐 访问信息

启动成功后，在浏览器中访问：
- **前端地址**: http://localhost:3000
- **后端代理**: http://localhost:8191
- **API前缀**: /tms-api

## ⚠️ 重要配置说明

### 1. 端口配置
- **前端端口**: 3000（固定）
- **后端端口**: 8191（与后端配置一致）
- **代理配置**: `/tms-api` → `http://localhost:8191`

### 2. 后端服务要求
确保后端服务已启动：
- 数据库：MySQL (localhost:3306)
- Redis：localhost:6379
- 后端服务：localhost:8191

### 3. 环境要求
- Node.js: 8.9+
- npm: 3.0.0+
- 现代浏览器

## 🔧 故障排除

### 问题1：页面空白
**原因**: Vue应用没有正确挂载
**解决**: 
1. 检查浏览器控制台错误信息
2. 确认所有依赖已安装
3. 重新启动服务

### 问题2：端口被占用
**解决**: 
1. 使用启动脚本自动清理端口
2. 手动清理：`netstat -ano | findstr :3000`

### 问题3：后端连接失败
**解决**: 
1. 确认后端服务在8191端口运行
2. 检查代理配置是否正确
3. 验证数据库和Redis连接

## 📁 文件说明

- `start-simple-fixed.bat` - Windows启动脚本
- `start-simple-fixed.ps1` - PowerShell启动脚本
- `vue.config.js` - Vue配置文件
- `package.json` - 项目依赖配置

## 🎯 与SAAS系统的对比

### SAAS系统特点：
- 使用标准Vue CLI开发服务器
- 端口配置一致
- 完整的开发环境

### TMS系统（修复后）：
- 使用标准Vue CLI开发服务器 ✅
- 端口配置一致 ✅
- 完整的开发环境 ✅
- 自动端口清理 ✅
- 自动浏览器打开 ✅

## 📞 技术支持

如果遇到问题，请检查：
1. 环境变量配置是否正确
2. 后端服务是否正常运行
3. 网络连接是否正常
4. 控制台是否有错误信息

---

**注意**: 本说明基于修复后的配置，解决了端口不一致和代理配置问题。
