# TMS系统配置文件说明

本目录包含了品达TMS物流管理系统的所有配置文件模板，用于不同环境的部署和配置管理。

## 配置文件结构

```
config-templates/
├── README.md                           # 配置文件说明（本文件）
├── application-common.yml              # 通用配置模板
├── application-dev.yml                 # 开发环境配置
├── application-test.yml                # 测试环境配置
├── application-prod.yml                # 生产环境配置
├── bootstrap-common.yml                # 微服务通用Bootstrap配置
├── microservice-ports.yml              # 微服务端口配置
├── security-config.yml                 # 安全配置模板
├── logging-monitoring-config.yml       # 日志和监控配置
└── cache-database-config.yml           # 缓存和数据库配置
```

## 配置文件说明

### 1. application-common.yml
通用配置模板，包含所有微服务的基础配置：
- 数据库连接配置
- Redis缓存配置
- MyBatis Plus配置
- 日志配置
- 跨域配置
- 管理端点配置
- Swagger配置
- 业务配置

### 2. 环境配置文件

#### application-dev.yml (开发环境)
- 使用本地数据库和Redis
- 启用详细日志输出
- 启用热部署
- 禁用缓存以便调试
- 宽松的跨域配置
- 启用所有管理端点

#### application-test.yml (测试环境)
- 使用测试数据库
- 适中的日志级别
- 启用缓存
- 模拟外部服务
- 启用测试数据自动清理

#### application-prod.yml (生产环境)
- 使用环境变量配置
- 精简日志输出
- 严格的安全配置
- 性能优化配置
- 监控和告警配置

### 3. bootstrap-common.yml
微服务通用Bootstrap配置：
- 服务发现配置（Nacos/Consul）
- 配置中心连接
- 熔断器配置
- 重试配置
- 限流配置
- 分布式事务配置
- 链路追踪配置

### 4. microservice-ports.yml
统一管理所有微服务的端口分配：
- 核心服务端口（8185-8199）
- 业务服务端口（8200-8299）
- Web应用端口（8300-8399）
- 前端应用端口（9000-9099）
- 中间件端口配置
- 环境端口偏移规则

### 5. security-config.yml
安全配置模板：
- JWT配置
- 密码策略
- 跨域配置
- 文件上传安全
- 接口限流
- XSS/CSRF防护
- 会话管理
- 审计日志
- 加密配置

### 6. logging-monitoring-config.yml
日志和监控配置：
- 日志级别和格式配置
- 文件滚动策略
- Actuator监控端点
- 健康检查配置
- 性能监控
- 链路追踪
- 告警配置
- 日志收集配置

### 7. cache-database-config.yml
缓存和数据库优化配置：
- Druid连接池优化
- Redis连接池配置
- MyBatis Plus配置
- 缓存策略配置
- 性能监控配置

## 使用方法

### 1. 复制配置文件
将需要的配置文件复制到对应的微服务的 `src/main/resources` 目录下：

```bash
# 复制通用配置到聚合服务
cp config-templates/application-common.yml pd-aggregation/src/main/resources/
cp config-templates/application-dev.yml pd-aggregation/src/main/resources/
```

### 2. 环境变量配置
根据部署环境设置相应的环境变量：

```bash
# 开发环境
export SPRING_PROFILES_ACTIVE=dev
export DB_HOST=localhost
export DB_PASSWORD=123456
export REDIS_HOST=localhost

# 生产环境
export SPRING_PROFILES_ACTIVE=prod
export DB_HOST=prod-mysql
export DB_PASSWORD=your-secure-password
export REDIS_HOST=prod-redis
export REDIS_PASSWORD=your-redis-password
```

### 3. 配置文件优先级
Spring Boot配置文件加载优先级（从高到低）：
1. 命令行参数
2. 环境变量
3. application-{profile}.yml
4. application.yml
5. bootstrap-{profile}.yml
6. bootstrap.yml

### 4. 微服务配置示例

#### 聚合服务配置
```yaml
# pd-aggregation/src/main/resources/application.yml
spring:
  profiles:
    include: common,security,logging,cache
  application:
    name: pd-aggregation

server:
  port: 8191
  servlet:
    context-path: /tms-api
```

#### 用户服务配置
```yaml
# pd-user/src/main/resources/application.yml
spring:
  profiles:
    include: common,security,logging,cache
  application:
    name: pd-user

server:
  port: 8186
  servlet:
    context-path: /user-api
```

## 配置参数说明

### 数据库配置参数
- `DB_HOST`: 数据库主机地址
- `DB_PORT`: 数据库端口（默认3306）
- `DB_NAME`: 数据库名称（默认pinda_tms）
- `DB_USERNAME`: 数据库用户名
- `DB_PASSWORD`: 数据库密码

### Redis配置参数
- `REDIS_HOST`: Redis主机地址
- `REDIS_PORT`: Redis端口（默认6379）
- `REDIS_PASSWORD`: Redis密码
- `REDIS_DATABASE`: Redis数据库编号（默认0）

### 安全配置参数
- `JWT_SECRET`: JWT密钥
- `JWT_EXPIRATION`: JWT过期时间（秒）
- `CORS_ALLOWED_ORIGINS`: 允许的跨域源

### 监控配置参数
- `ACTUATOR_ENDPOINTS`: 暴露的监控端点
- `PROMETHEUS_ENABLED`: 是否启用Prometheus监控
- `SLEUTH_ENABLED`: 是否启用链路追踪

## 最佳实践

### 1. 环境隔离
- 不同环境使用不同的配置文件
- 敏感信息使用环境变量
- 配置文件不包含密码等敏感信息

### 2. 配置管理
- 使用配置中心统一管理配置
- 配置变更要有审计记录
- 重要配置变更需要审批

### 3. 安全考虑
- 生产环境禁用调试端点
- 使用强密码和复杂密钥
- 定期更新密钥和密码

### 4. 性能优化
- 根据实际负载调整连接池大小
- 合理设置缓存过期时间
- 监控关键性能指标

## 故障排查

### 1. 配置文件加载问题
```bash
# 检查配置文件是否正确加载
java -jar app.jar --debug

# 查看实际生效的配置
curl http://localhost:8080/actuator/configprops
```

### 2. 数据库连接问题
```bash
# 检查数据库连接
curl http://localhost:8080/actuator/health

# 查看Druid监控
http://localhost:8080/druid/
```

### 3. Redis连接问题
```bash
# 检查Redis连接
redis-cli -h localhost -p 6379 ping

# 查看Redis监控信息
curl http://localhost:8080/actuator/metrics/redis.connections.active
```

## 注意事项

1. **配置文件编码**: 确保所有配置文件使用UTF-8编码
2. **YAML语法**: 注意YAML文件的缩进和语法规则
3. **环境变量**: 环境变量名称要与配置文件中的占位符一致
4. **端口冲突**: 确保不同服务使用不同的端口
5. **资源限制**: 根据服务器资源调整JVM参数和连接池大小

## 联系方式

如有配置相关问题，请联系：
- 开发团队: tms-dev@pinda.com
- 运维团队: tms-ops@pinda.com
