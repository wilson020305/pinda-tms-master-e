# 合作伙伴列表微服务启动指南

## 📋 概述

本指南用于启动访问 `http://localhost:8080/#/partner/list` 合作伙伴列表所需的全部微服务。

## 🎯 需要启动的服务

| 服务名称 | 端口 | 说明 |
|---------|------|------|
| pd-base | - | 基础服务（依赖） |
| pd-aggregation | 8191 | 聚合服务 |
| pd-partner | 8211 | 合作伙伴管理服务 |
| pd-admin-ui | 8080 | 前端管理界面 |
| MySQL | 3306 | 数据库（需提前启动） |
| Redis | 6379 | 缓存服务（需提前启动） |

## 🚀 快速启动

### 方式一：使用 Batch 脚本（推荐 Windows 用户）

1. **双击运行脚本**
   ```
   start-partner-services.bat
   ```

2. **按提示操作**
   - 脚本会检查 MySQL 和 Redis 是否已启动
   - 确认后按 Y 继续启动微服务

### 方式二：使用 PowerShell 脚本

1. **打开 PowerShell**
   - 右键点击 `start-partner-services.ps1`
   - 选择"使用 PowerShell 运行"

2. **或在 PowerShell 中执行**
   ```powershell
   Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
   .\start-partner-services.ps1
   ```

### 方式三：手动启动

如果脚本启动失败，可以手动启动各个服务：

#### 1. 启动 pd-base
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-base
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

#### 2. 启动 pd-aggregation
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

#### 3. 启动 pd-partner
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-partner
mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
```

#### 4. 启动 pd-admin-ui
```bash
cd D:\pinda-tms-master-e\pinda-tms-master-e\pd-admin-ui
npm run serve
```

## 📍 访问地址

启动完成后，可以访问以下地址：

| 功能 | 地址 |
|------|------|
| **合作伙伴列表** | http://localhost:8080/#/partner/list |
| 前端首页 | http://localhost:8080 |
| 聚合服务 | http://localhost:8191 |
| 合作伙伴 API | http://localhost:8211/partner-api |
| 合作伙伴 Swagger | http://localhost:8211/partner-api/swagger-ui.html |

## ⏱️ 启动时间

- **pd-base**: 10-15 秒
- **pd-aggregation**: 15-20 秒
- **pd-partner**: 10-15 秒
- **pd-admin-ui**: 5-10 秒

**总计**: 约 30-60 秒

## 🔧 前置要求

### 1. 安装 Maven
确保已安装 Maven 并配置到系统 PATH：
```bash
mvn -version
```

### 2. 安装 Node.js
确保已安装 Node.js 和 npm：
```bash
node -v
npm -v
```

### 3. 启动 MySQL
```bash
# Windows 服务启动
net start MySQL80

# 或使用 Docker
docker run -d --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8.0
```

### 4. 启动 Redis
```bash
# Windows 直接运行
redis-server

# 或使用 Docker
docker run -d --name redis -p 6379:6379 redis:latest
```

## 📊 服务启动检查

### 检查服务是否正常运行

#### 1. 检查 pd-aggregation
```bash
curl http://localhost:8191/actuator/health
```

#### 2. 检查 pd-partner
```bash
curl http://localhost:8211/partner-api/actuator/health
```

#### 3. 检查前端
在浏览器中访问 http://localhost:8080

### 查看日志

日志文件位置：
```
D:\pinda-tms-master-e\pinda-tms-master-e\logs\partner-services\
```

- `pd-base.log` - 基础服务日志
- `pd-aggregation.log` - 聚合服务日志
- `pd-partner.log` - 合作伙伴服务日志
- `pd-admin-ui.log` - 前端服务日志

## 🐛 常见问题

### 问题 1：Maven 命令找不到
**解决方案**：
- 确保已安装 Maven
- 检查 Maven 是否在系统 PATH 中
- 重启命令行窗口

### 问题 2：npm 命令找不到
**解决方案**：
- 确保已安装 Node.js
- 检查 npm 是否在系统 PATH 中
- 重启命令行窗口

### 问题 3：端口被占用
**解决方案**：
```bash
# 查看占用端口的进程
netstat -ano | findstr :8080
netstat -ano | findstr :8191
netstat -ano | findstr :8211

# 杀死进程（替换 PID）
taskkill /PID <PID> /F
```

### 问题 4：MySQL 连接失败
**解决方案**：
- 确保 MySQL 已启动
- 检查 MySQL 端口 3306 是否开放
- 验证数据库连接配置

### 问题 5：Redis 连接失败
**解决方案**：
- 确保 Redis 已启动
- 检查 Redis 端口 6379 是否开放
- 验证 Redis 连接配置

### 问题 6：前端页面空白
**解决方案**：
- 检查浏览器控制台错误信息（F12）
- 确保后端服务已启动
- 清除浏览器缓存
- 尝试使用无痕模式

### 问题 7：合作伙伴列表无数据
**解决方案**：
- 确保数据库已初始化
- 检查数据库中是否有合作伙伴数据
- 查看后端服务日志

## 🛑 停止服务

### 方式一：关闭命令行窗口
直接关闭各个服务的命令行窗口即可停止服务。

### 方式二：使用任务管理器
1. 打开任务管理器（Ctrl + Shift + Esc）
2. 找到 `java.exe` 进程
3. 右键选择"结束任务"

### 方式三：使用命令行
```bash
# 查找 Java 进程
tasklist | findstr java

# 杀死进程
taskkill /IM java.exe /F
```

## 📝 配置文件

### pd-partner 配置
文件位置：`pd-partner/src/main/resources/application.yml`

```yaml
server:
  port: 8211
  servlet:
    context-path: /partner-api
spring:
  cloud:
    nacos:
      config:
        enabled: false
      discovery:
        enabled: false
```

### pd-admin-ui 配置
文件位置：`pd-admin-ui/vue.config.js`

代理配置用于连接后端服务。

## 🔐 安全建议

1. **生产环境**：不要使用 `local` 配置文件
2. **数据库密码**：修改默认密码
3. **Redis 密码**：设置 Redis 访问密码
4. **防火墙**：限制服务访问 IP

## 📚 相关文档

- [合作伙伴管理模块开发总结](./docs/合作伙伴管理模块开发总结.md)
- [合作伙伴管理模块接口设计文档](./docs/合作伙伴管理模块接口设计文档.md)
- [快速启动指南](./pd-admin-ui/快速启动指南.md)

## 💡 提示

- 首次启动可能需要下载 Maven 依赖，请耐心等待
- 建议在启动前检查系统资源（内存、CPU）
- 如果服务启动缓慢，可以增加 JVM 内存配置
- 定期检查日志文件，及时发现问题

## 📞 技术支持

如遇到问题，请：
1. 查看日志文件
2. 检查常见问题部分
3. 查阅相关文档
4. 联系技术支持团队

---

**最后更新**: 2026-03-20
**版本**: 1.0
