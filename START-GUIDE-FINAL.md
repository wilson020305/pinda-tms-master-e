# 合作伙伴列表 - 最终启动说明

## ✅ 脚本已修复

新的 `start-partner-complete.bat` 已创建，修复了闪退问题。

## 🚀 使用方法

### 第一步：启动基础服务

```bash
# 1. MySQL
net start MySQL80

# 2. Redis
redis-server

# 3. Nacos
cd D:\nacos-server-2.3.2\nacos\bin
startup.cmd -m standalone
```

### 第二步：运行启动脚本

```bash
# 双击运行
start-partner-complete.bat
```

### 第三步：访问应用

```
http://localhost:3000/#/partner/list
```

## 📊 启动的服务

| 服务 | 端口 | 说明 |
|------|------|------|
| pd-base | 8185 | 基础服务 |
| pd-aggregation | 8191 | 聚合服务 |
| pd-partner | 8211 | 合作伙伴管理 |
| pd-admin-ui | 3000 | 前端界面 |

## ⏱️ 启动时间

- pd-base: 10-15 秒
- pd-aggregation: 15-20 秒
- pd-partner: 10-15 秒
- pd-admin-ui: 5-10 秒
- **总计**: 40-60 秒

## ✅ 验证

启动后检查：

```bash
# 检查 pd-aggregation
curl http://localhost:8191/tms-api/actuator/health

# 预期响应
{"status":"UP"}
```

## 🐛 如果脚本仍然闪退

### 方案 1：手动启动

打开 4 个命令行窗口，分别执行：

**窗口 1**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 2**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 3**：
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

**窗口 4**：
```bash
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

# 检查 Nacos
netstat -ano | findstr ":8848"
```

## 💡 关键点

1. **基础服务必须先启动** - MySQL、Redis、Nacos
2. **脚本会自动启动 4 个微服务** - 无需手动操作
3. **等待 60 秒** - 让所有服务完全启动
4. **访问前端** - http://localhost:3000/#/partner/list

---

**状态**: ✅ 已解决
**推荐**: 使用 `start-partner-complete.bat`
