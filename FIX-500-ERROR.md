# 合作伙伴列表 500 错误 - 根本原因和解决方案

## 🔴 问题

合作伙伴列表显示 500 错误：
```
系统接口500异常
服务器内部错误，请稍后重试
```

## 🔍 根本原因

**前端代理配置指向 pd-aggregation（端口 8191），但 pd-aggregation 未启动**

### 前端请求流程

```
前端 (http://localhost:3000)
  ↓
请求 /tms-api/partner/page
  ↓
代理转发到 http://localhost:8191/partner/page
  ↓
pd-aggregation (端口 8191)
  ↓
pd-aggregation 转发到 pd-partner (端口 8211)
  ↓
返回数据
```

### 配置文件

**vue.config.js 中的代理配置**：
```javascript
proxy: {
  '/tms-api': {
    target: `http://localhost:8191`,  // 指向 pd-aggregation
    changeOrigin: true,
    pathRewrite: {
      '^/tms-api': ''
    }
  }
}
```

## ✅ 解决方案

**启动 pd-aggregation 服务**

### 完整启动流程

```
1. 启动基础服务
   • MySQL (端口 3306)
   • Redis (端口 6379)
   • Nacos (端口 8848)

2. 启动微服务（按顺序）
   • pd-base (端口 8185) - 基础服务
   • pd-aggregation (端口 8191) - 聚合服务（关键！）
   • pd-partner (端口 8211) - 合作伙伴服务

3. 启动前端
   • pd-admin-ui (端口 3000) - 前端服务

4. 访问应用
   • http://localhost:3000/#/partner/list
```

## 🚀 使用新的启动脚本

```bash
start-partner-complete.bat
```

**这个脚本会启动所有必要的服务**：
- ✅ pd-base
- ✅ pd-aggregation（关键）
- ✅ pd-partner
- ✅ pd-admin-ui

## 📊 服务依赖关系

```
前端 (3000)
  ↓ 代理 /tms-api
pd-aggregation (8191)
  ↓ 调用
pd-partner (8211)
  ↓ 访问
MySQL (3306)
```

## 🧪 验证

### 检查 pd-aggregation 是否启动

```bash
curl http://localhost:8191/tms-api/actuator/health
```

**预期响应**：
```json
{"status":"UP"}
```

### 检查前端是否能访问 API

在浏览器中访问：
```
http://localhost:3000/#/partner/list
```

**预期**：显示合作伙伴列表，无 500 错误

## 💡 关键点

1. **pd-aggregation 是必需的** - 它是前端的代理层
2. **pd-aggregation 需要启动成功** - 否则前端无法访问后端
3. **启动顺序很重要** - pd-base → pd-aggregation → pd-partner → pd-admin-ui
4. **所有基础服务必须就绪** - MySQL、Redis、Nacos

## 🐛 如果仍然显示 500 错误

### 检查 1：pd-aggregation 是否启动成功

在 pd-aggregation 启动窗口查看日志，确认没有错误

### 检查 2：pd-partner 是否启动成功

在 pd-partner 启动窗口查看日志，确认没有错误

### 检查 3：检查浏览器控制台

按 F12 打开开发者工具，查看 Network 标签页：
- 请求是否发送到 http://localhost:8191/tms-api/partner/page
- 响应状态码是什么
- 响应内容是什么

### 检查 4：清理缓存重试

```bash
# 清理 Maven 缓存
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn clean

# 重新启动
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

## 📁 相关文件

| 文件 | 说明 |
|------|------|
| `start-partner-complete.bat` | 完整启动脚本（推荐） |
| `pd-admin-ui/vue.config.js` | 前端代理配置 |
| `pd-aggregation/src/main/resources/application.yml` | pd-aggregation 配置 |

---

**最后更新**: 2026-03-20
**版本**: 1.0
**推荐**: 使用 `start-partner-complete.bat` 启动所有服务
