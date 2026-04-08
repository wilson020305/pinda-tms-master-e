# pd-aggregation 启动失败 - 快速修复

## 🔴 问题

pd-aggregation 启动失败，日志显示 Nacos 连接错误

## ✅ 原因和解决

### 原因
**Nacos 服务器未启动**，但应用配置中 Nacos 被启用

### 解决
**已禁用 Nacos**（本地开发不需要）

修改文件：`pd-aggregation/src/main/resources/application.yml`

添加配置：
```yaml
spring:
  cloud:
    nacos:
      config:
        enabled: false
      discovery:
        enabled: false
```

## 🚀 现在可以启动

```bash
# 方式 1：使用启动脚本（推荐）
start-simple.bat

# 方式 2：手动启动
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

## 📍 访问地址

```
http://localhost:8080/#/partner/list
```

## 📋 启动前检查

- [ ] MySQL 已启动：`net start MySQL80`
- [ ] Redis 已启动：`redis-server`
- [ ] 运行启动脚本：`start-simple.bat`

---

**状态**: ✅ 已修复
