# TMS系统生产环境部署指南

## 概述

本文档描述了TMS系统在生产环境中的部署配置和步骤。生产环境采用Docker容器化部署，支持高可用、负载均衡和监控。

## 系统架构

```
┌─────────────────┐    ┌─────────────────┐
│   Nginx (80)    │    │   Frontend      │
│   (负载均衡)     │    │   (静态资源)     │
└─────────────────┘    └─────────────────┘
         │                       │
         ▼                       ▼
┌─────────────────────────────────────────┐
│           Backend Cluster              │
│  ┌─────────────┐  ┌─────────────┐     │
│  │ Backend-1   │  │ Backend-2   │     │
│  │   (8191)    │  │   (8192)    │     │
│  └─────────────┘  └─────────────┘     │
└─────────────────────────────────────────┘
         │                       │
         ▼                       ▼
┌─────────────────┐    ┌─────────────────┐
│  MySQL Master   │    │   Redis Master  │
│     (3306)      │    │     (6379)      │
└─────────────────┘    └─────────────────┘
         │                       │
         ▼                       ▼
┌─────────────────┐    ┌─────────────────┐
│  MySQL Slave    │    │   Redis Slave   │
│     (3307)      │    │     (6380)      │
└─────────────────┘    └─────────────────┘
```

## 环境要求

### 硬件要求
- **CPU**: 4核心以上
- **内存**: 8GB以上
- **磁盘**: 100GB以上可用空间
- **网络**: 千兆网络

### 软件要求
- **操作系统**: Linux (Ubuntu 18.04+, CentOS 7+)
- **Docker**: 20.10+
- **Docker Compose**: 2.0+
- **Java**: 8+
- **Maven**: 3.6+

## 部署步骤

### 1. 环境准备

```bash
# 克隆项目
git clone <repository-url>
cd pinda-tms-master

# 安装Docker和Docker Compose
curl -fsSL https://get.docker.com | sh
sudo usermod -aG docker $USER
sudo systemctl enable docker
sudo systemctl start docker

# 安装Docker Compose
sudo curl -L "https://github.com/docker/compose/releases/download/v2.20.0/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose
sudo chmod +x /usr/local/bin/docker-compose
```

### 2. 配置环境变量

```bash
# 复制生产环境配置文件
cp docker.env.prod docker.env

# 编辑配置文件，修改密码和配置
vim docker.env
```

### 3. 构建项目

```bash
# 构建项目
mvn clean package -DskipTests -Pprod

# 验证构建结果
ls -la pd-aggregation/target/
```

### 4. 启动服务

```bash
# 使用启动脚本
chmod +x start-prod.sh
./start-prod.sh

# 或手动启动
docker-compose -f docker-compose.prod.yml up -d
```

### 5. 验证部署

```bash
# 检查服务状态
docker-compose -f docker-compose.prod.yml ps

# 检查服务健康状态
curl http://localhost/health
curl http://localhost:8191/actuator/health
```

## 配置说明

### 数据库配置

#### MySQL主从配置
- **主库**: 端口3306，负责写操作
- **从库**: 端口3307，负责读操作
- **复制模式**: 异步复制
- **故障转移**: 手动切换

#### Redis主从配置
- **主库**: 端口6379，负责写操作
- **从库**: 端口6380，负责读操作
- **持久化**: AOF + RDB
- **内存策略**: LRU淘汰

### 后端服务配置

#### 负载均衡
- **策略**: 最少连接数
- **健康检查**: 30秒间隔
- **故障转移**: 自动剔除故障节点

#### JVM配置
- **堆内存**: 4GB最大，2GB初始
- **GC算法**: G1GC
- **GC暂停**: 最大200ms

### 前端配置

#### Nginx配置
- **静态资源**: 1年缓存
- **API代理**: 限流保护
- **Gzip压缩**: 启用
- **安全头**: 完整配置

## 监控配置

### Prometheus监控
- **端口**: 9090
- **指标收集**: 15秒间隔
- **数据保留**: 15天

### Grafana仪表板
- **端口**: 3000
- **默认用户**: admin
- **默认密码**: 见环境变量配置

## 安全配置

### 网络安全
- **端口暴露**: 最小化原则
- **防火墙**: 只开放必要端口
- **网络隔离**: Docker网络隔离

### 应用安全
- **密码策略**: 强密码要求
- **访问控制**: 基于角色的权限
- **日志审计**: 完整操作日志

## 备份策略

### 数据库备份
```bash
# MySQL备份
docker exec tms-mysql-master mysqldump -u root -p pinda_tms > backup_$(date +%Y%m%d_%H%M%S).sql

# Redis备份
docker exec tms-redis-master redis-cli -a <password> BGSAVE
```

### 配置文件备份
```bash
# 备份配置文件
tar -czf config_backup_$(date +%Y%m%d_%H%M%S).tar.gz \
    docker.env.prod \
    mysql/ \
    redis/ \
    nginx/ \
    monitoring/
```

## 故障处理

### 常见问题

#### 服务无法启动
```bash
# 检查日志
docker-compose -f docker-compose.prod.yml logs <service-name>

# 检查资源使用
docker stats
```

#### 数据库连接失败
```bash
# 检查MySQL状态
docker exec tms-mysql-master mysqladmin -u root -p ping

# 检查网络连接
docker network ls
docker network inspect tms-network
```

#### 性能问题
```bash
# 检查资源使用
docker stats

# 检查日志
docker-compose -f docker-compose.prod.yml logs --tail=100
```

### 恢复步骤

1. **停止所有服务**
   ```bash
   docker-compose -f docker-compose.prod.yml down
   ```

2. **清理数据卷**（谨慎操作）
   ```bash
   docker volume prune
   ```

3. **重新启动服务**
   ```bash
   docker-compose -f docker-compose.prod.yml up -d
   ```

## 维护操作

### 日常维护
```bash
# 查看服务状态
docker-compose -f docker-compose.prod.yml ps

# 查看资源使用
docker stats

# 清理日志
docker system prune -f
```

### 更新部署
```bash
# 拉取最新代码
git pull origin main

# 重新构建
mvn clean package -DskipTests -Pprod

# 重启服务
docker-compose -f docker-compose.prod.yml restart backend-1 backend-2
```

## 联系信息

- **技术支持**: research-maint@itcast.cn
- **文档维护**: 研究院研发组
- **更新时间**: 2025-01-14

## 附录

### 端口映射表

| 服务 | 内部端口 | 外部端口 | 说明 |
|------|----------|----------|------|
| Nginx | 80 | 80 | 前端访问 |
| Backend-1 | 8191 | 8191 | 后端服务1 |
| Backend-2 | 8191 | 8192 | 后端服务2 |
| MySQL Master | 3306 | 3306 | 主数据库 |
| MySQL Slave | 3306 | 3307 | 从数据库 |
| Redis Master | 6379 | 6379 | 主缓存 |
| Redis Slave | 6379 | 6380 | 从缓存 |
| Prometheus | 9090 | 9090 | 监控服务 |
| Grafana | 3000 | 3000 | 仪表板 |

### 环境变量说明

| 变量名 | 说明 | 默认值 |
|--------|------|--------|
| MYSQL_ROOT_PASSWORD | MySQL root密码 | StrongPassword123! |
| MYSQL_DATABASE | 数据库名 | pinda_tms |
| REDIS_PASSWORD | Redis密码 | StrongRedisPass789! |
| JAVA_OPTS | JVM参数 | 见配置文件 |
| TZ | 时区 | Asia/Shanghai |
