# 合作伙伴列表 - 最终启动说明

## ✅ 脚本已修复

新的 `start-services.bat` 已创建，修复了所有编码和路径问题。

## 🚀 启动步骤

### 第一步：启动基础服务

**MySQL**：
```bash
net start MySQL80
```

**Redis**：
```bash
redis-server
```

**Nacos**：
```bash
cd D:\nacos-server-2.3.2\nacos\bin
startup.cmd -m standalone
```

### 第二步：运行启动脚本

```bash
start-services.bat
```

### 第三步：访问应用

```
http://localhost:3000/#/partner/list
```

## 📊 启动的服务

| 服务 | 端口 |
|------|------|
| pd-base | 8185 |
| pd-aggregation | 8191 |
| pd-partner | 8211 |
| pd-admin-ui | 3000 |

## ⏱️ 启动时间

总计约 60-90 秒

## ✅ 验证

```bash
curl http://localhost:3000/#/partner/list
```

## 🐛 如果脚本仍有问题

### 手动启动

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

---

**状态**: ✅ 已解决
**推荐**: 使用 `start-services.bat`
