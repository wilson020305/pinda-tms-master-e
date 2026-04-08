# 合作伙伴列表 - 快速启动指南

## 🎯 问题

合作伙伴列表显示 500 错误

## ✅ 原因

前端代理指向 pd-aggregation（端口 8191），但 pd-aggregation 未启动

## 🚀 解决方案

### 启动所有必要的服务

```bash
start-partner-complete.bat
```

### 或手动启动（按顺序）

**基础服务**：
```bash
net start MySQL80
redis-server
cd D:\nacos-server-2.3.2\nacos\bin && startup.cmd -m standalone
```

**微服务**（打开 4 个命令行窗口）：

**窗口 1 - pd-base**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 2 - pd-aggregation**（关键！）：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 3 - pd-partner**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 4 - pd-admin-ui**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-admin-ui
npm run serve
```

## 📍 访问地址

```
http://localhost:3000/#/partner/list
```

## 📊 启动的服务

| 服务 | 端口 | 用途 |
|------|------|------|
| pd-base | 8185 | 基础服务 |
| pd-aggregation | 8191 | 聚合服务（前端代理） |
| pd-partner | 8211 | 合作伙伴管理 |
| pd-admin-ui | 3000 | 前端界面 |

## ✅ 验证

```bash
# 检查 pd-aggregation
curl http://localhost:8191/tms-api/actuator/health

# 预期响应
{"status":"UP"}
```

## 💡 关键点

- **pd-aggregation 是必需的** - 它是前端的代理层
- **启动顺序**：pd-base → pd-aggregation → pd-partner → pd-admin-ui
- **所有基础服务必须就绪**：MySQL、Redis、Nacos

---

**推荐**: 使用 `start-partner-complete.bat`
