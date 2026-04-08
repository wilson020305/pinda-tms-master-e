# pd-aggregation 启动 - 快速检查清单

## ✅ 启动前必须检查

### 1. MySQL 已启动
```bash
netstat -ano | findstr ":3306"
```
✅ 应该看到监听状态

### 2. Redis 已启动
```bash
netstat -ano | findstr ":6379"
```
✅ 应该看到监听状态

### 3. Nacos 已启动
```bash
netstat -ano | findstr ":8848"
```
✅ 应该看到监听状态

## 🚀 启动步骤

### 步骤 1：清理缓存
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn clean
```

### 步骤 2：启动服务
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

### 步骤 3：等待启动完成
- 首次启动可能需要 30-60 秒
- 查看日志中是否出现错误

## 📍 验证启动成功

```bash
curl http://localhost:8191/tms-api/actuator/health
```

**预期响应**：
```json
{"status":"UP"}
```

## 🎯 最终目标

访问：http://localhost:8080/#/partner/list

## 🐛 如果启动失败

### 检查 1：数据库连接
```bash
mysql -h 127.0.0.1 -u root -p123456 -e "SELECT 1"
```

### 检查 2：Nacos 连接
访问：http://localhost:8848/nacos

### 检查 3：查看详细日志
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -X
```

---

**关键配置已修复**：
- ✅ 数据库配置
- ✅ Nacos 配置
- ✅ Redis 配置
- ✅ MyBatis Plus 配置
