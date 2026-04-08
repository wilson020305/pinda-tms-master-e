# 快速参考卡片 - 合作伙伴列表微服务启动

## 🎯 一句话总结

**修复了 2 个问题**：端口 8185 被占用 + Redis 地址配置错误 → 现在可以正常启动

---

## ⚡ 快速启动（3 步）

### 1️⃣ 启动基础服务
```bash
# 启动 MySQL
net start MySQL80

# 启动 Redis
redis-server
```

### 2️⃣ 运行启动脚本
```bash
# 双击运行（推荐）
start-partner-services-with-check.bat

# 或使用基础脚本
start-partner-services.bat
```

### 3️⃣ 访问应用
```
http://localhost:8080/#/partner/list
```

---

## 🔧 已修复的问题

### ✅ 问题 1：pd-base 启动失败
- **原因**：端口 8185 被占用
- **解决**：已杀死占用进程
- **脚本**：`fix-port-8185.bat`

### ✅ 问题 2：pd-aggregation 启动失败
- **原因**：Redis 地址配置错误（192.168.0.188 → localhost）
- **解决**：已修改配置文件
- **脚本**：`fix-aggregation-startup.bat`

---

## 📍 服务地址

| 服务 | 地址 | 端口 |
|------|------|------|
| 合作伙伴列表 | http://localhost:8080/#/partner/list | 8080 |
| 前端首页 | http://localhost:8080 | 8080 |
| 聚合服务 | http://localhost:8191/tms-api | 8191 |
| 合作伙伴 API | http://localhost:8211/partner-api | 8211 |

---

## 🚀 启动脚本列表

| 脚本 | 用途 | 推荐 |
|------|------|------|
| `start-partner-services-with-check.bat` | 带诊断的启动 | ⭐⭐⭐ |
| `start-partner-services.bat` | 基础启动 | ⭐⭐ |
| `fix-port-8185.bat` | 修复端口占用 | 需要时 |
| `fix-aggregation-startup.bat` | 修复 pd-aggregation | 需要时 |

---

## 🧪 快速诊断

```bash
# 检查 MySQL
netstat -ano | findstr ":3306"

# 检查 Redis
netstat -ano | findstr ":6379"

# 检查服务健康状态
curl http://localhost:8191/tms-api/actuator/health
curl http://localhost:8211/partner-api/actuator/health
```

---

## 🐛 常见问题速查

| 问题 | 解决方案 |
|------|--------|
| 500 错误 | 检查所有服务是否启动，查看后端日志 |
| 端口被占用 | 运行 `fix-port-8185.bat` |
| Redis 连接失败 | 启动 Redis：`redis-server` |
| MySQL 连接失败 | 启动 MySQL：`net start MySQL80` |
| 前端页面空白 | 清除浏览器缓存，F12 查看控制台错误 |

---

## 📊 启动时间表

```
启动 pd-base        → 10-15 秒
启动 pd-aggregation → 15-20 秒
启动 pd-partner     → 10-15 秒
启动 pd-admin-ui    → 5-10 秒
─────────────────────────────
总计               → 40-60 秒
```

---

## 📁 重要文件

```
项目根目录/
├── start-partner-services-with-check.bat    ⭐ 推荐使用
├── start-partner-services.bat
├── fix-port-8185.bat
├── fix-aggregation-startup.bat
├── PARTNER-SERVICES-STARTUP-GUIDE.md        📖 详细指南
├── FIX-AGGREGATION-STARTUP.md               📖 修复指南
├── TROUBLESHOOTING-GUIDE.md                 📖 故障排除
└── logs/partner-services/                   📋 日志文件
```

---

## ✅ 启动检查清单

- [ ] MySQL 已启动
- [ ] Redis 已启动
- [ ] 运行启动脚本
- [ ] 等待 60 秒
- [ ] 访问 http://localhost:8080/#/partner/list
- [ ] 合作伙伴列表显示正常
- [ ] 没有 500 错误

---

## 💡 提示

1. **首次启动较慢**：Maven 需要下载依赖，请耐心等待
2. **查看日志**：在各个服务的启动窗口中查看实时日志
3. **定期清理**：`mvn clean` 清理缓存
4. **使用诊断脚本**：`start-partner-services-with-check.bat` 自动检查环境

---

## 🎉 成功标志

当你看到以下信息时，说明启动成功：

```
(♥◠‿◠)ﾉﾞ  品达TMS系统启动成功   ლ(´ڡ`ლ)ﾞ
```

然后访问：http://localhost:8080/#/partner/list

---

**最后更新**: 2026-03-20 | **版本**: 1.0 | **状态**: ✅ 就绪
