# 🐳 品达TMS运输管理系统 - Docker部署指南

## 📋 **系统概述**

品达TMS是一个基于微服务架构的运输管理系统，支持Docker容器化部署。

### 🏗️ **架构组件**

| 组件 | 容器名称 | 端口 | 功能描述 |
|------|----------|------|----------|
| **前端** | tms-frontend | 8080 | Vue.js管理后台 |
| **用户服务** | tms-pd-user | 8186 | 用户管理、登录认证 |
| **基础服务** | tms-pd-base | 8185 | 基础数据管理 |
| **订单服务** | tms-pd-oms | 8187 | 订单管理系统 |
| **数据库** | tms-mysql | 3306 | MySQL 8.0数据库 |
| **缓存** | tms-redis | 6379 | Redis缓存服务 |
| **管理工具** | tms-adminer | 8090 | 数据库管理界面 |

## 🚀 **快速部署**

### 1. 环境要求

- Docker 20.10+
- Docker Compose 2.0+
- 至少 4GB 可用内存
- 至少 10GB 可用磁盘空间

### 2. 部署步骤

```bash
# 1. 克隆项目
git clone <repository-url>
cd pinda-tms

# 2. 构建并启动所有服务
docker-compose up -d

# 3. 查看服务状态
docker-compose ps

# 4. 查看日志
docker-compose logs -f
```

### 3. 访问地址

- **前端管理后台**: http://localhost:8080
- **数据库管理**: http://localhost:8090 (可选，需要启用tools profile)

### 4. 默认账号

| 用户名 | 密码 | 角色 | 描述 |
|--------|------|------|------|
| admin | 123456 | 系统管理员 | 拥有所有权限 |
| manager | 123456 | 运营经理 | 业务管理权限 |
| dispatcher | 123456 | 调度员 | 调度管理权限 |
| driver1 | 123456 | 司机 | 司机操作权限 |

## 🔧 **配置说明**

### 数据库配置

- **数据库名**: pinda_tms
- **用户名**: root
- **密码**: 123456
- **字符集**: utf8mb4

### Redis配置

- **无密码访问**
- **最大内存**: 256MB
- **淘汰策略**: allkeys-lru

### 环境变量

主要环境变量在 `docker-compose.yml` 中配置：

```yaml
environment:
  SPRING_PROFILES_ACTIVE: docker
  SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/pinda_tms
  SPRING_DATASOURCE_USERNAME: root
  SPRING_DATASOURCE_PASSWORD: 123456
  SPRING_REDIS_HOST: redis
  SPRING_REDIS_PORT: 6379
```

## 📊 **数据库结构**

系统包含以下核心表：

| 表名 | 功能 | 记录数 |
|------|------|--------|
| pd_user | 用户管理 | 10条测试数据 |
| pd_role | 角色管理 | 7个角色 |
| pd_agency | 机构管理 | 5个机构 |
| pd_truck | 车辆管理 | 5辆车 |
| pd_order | 订单管理 | 3个订单 |
| pd_transport_task | 运输任务 | 2个任务 |

## 🛠️ **运维命令**

### 服务管理

```bash
# 启动所有服务
docker-compose up -d

# 停止所有服务
docker-compose down

# 重启特定服务
docker-compose restart pd-user

# 查看服务日志
docker-compose logs -f pd-user

# 进入容器
docker-compose exec pd-user sh
```

### 数据管理

```bash
# 备份数据库
docker-compose exec mysql mysqldump -uroot -p123456 pinda_tms > backup.sql

# 恢复数据库
docker-compose exec -T mysql mysql -uroot -p123456 pinda_tms < backup.sql

# 重新初始化数据库
docker-compose down -v
docker-compose up -d
```

### 监控命令

```bash
# 查看资源使用情况
docker stats

# 查看容器状态
docker-compose ps

# 查看网络
docker network ls
```

## 🔍 **故障排除**

### 常见问题

1. **服务启动失败**
   ```bash
   # 查看详细日志
   docker-compose logs service-name
   
   # 检查端口占用
   netstat -tulpn | grep :8080
   ```

2. **数据库连接失败**
   ```bash
   # 检查MySQL服务状态
   docker-compose exec mysql mysqladmin -uroot -p123456 ping
   
   # 查看数据库日志
   docker-compose logs mysql
   ```

3. **前端无法访问后端**
   ```bash
   # 检查网络连通性
   docker-compose exec frontend ping pd-user
   
   # 查看nginx配置
   docker-compose exec frontend cat /etc/nginx/conf.d/default.conf
   ```

### 性能优化

1. **增加内存限制**
   ```yaml
   deploy:
     resources:
       limits:
         memory: 512M
   ```

2. **调整JVM参数**
   ```yaml
   environment:
     JAVA_OPTS: "-Xmx512m -Xms256m -XX:+UseG1GC"
   ```

## 📈 **扩展部署**

### 启用管理工具

```bash
# 启动包含管理工具的完整环境
docker-compose --profile tools up -d
```

### 生产环境配置

1. 修改默认密码
2. 配置SSL证书
3. 设置防火墙规则
4. 配置日志轮转
5. 设置监控告警

## 📞 **技术支持**

- 项目地址: [GitHub Repository]
- 文档地址: [Documentation]
- 问题反馈: [Issues]

---

**🎉 部署完成后，您可以通过 http://localhost:8080 访问TMS管理系统！**
