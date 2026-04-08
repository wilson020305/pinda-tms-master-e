# Redis缓存配置说明

## 概述
品达TMS管理系统使用Redis作为缓存服务，提供高性能的数据缓存和会话管理。

## Redis安装

### Windows环境
1. 下载Redis for Windows: https://github.com/microsoftarchive/redis/releases
2. 安装Redis服务
3. 启动Redis服务

### Linux环境
```bash
# Ubuntu/Debian
sudo apt-get install redis-server

# CentOS/RHEL
sudo yum install redis

# 启动服务
sudo systemctl start redis
sudo systemctl enable redis
```

### Docker环境
```bash
# 拉取Redis镜像
docker pull redis:latest

# 运行Redis容器
docker run -d --name redis -p 6379:6379 redis:latest

# 或者使用docker-compose
version: '3.8'
services:
  redis:
    image: redis:latest
    ports:
      - "6379:6379"
    volumes:
      - redis_data:/data
    command: redis-server --appendonly yes

volumes:
  redis_data:
```

## 配置说明

### 基本配置
```properties
# Redis服务器地址
spring.redis.host=localhost
# Redis端口
spring.redis.port=6379
# Redis密码（如果有）
spring.redis.password=
# 连接超时时间
spring.redis.timeout=2000ms
# 连接池最大连接数
spring.redis.lettuce.pool.max-active=8
# 连接池最大阻塞等待时间
spring.redis.lettuce.pool.max-wait=-1ms
# 连接池中的最大空闲连接
spring.redis.lettuce.pool.max-idle=8
# 连接池中的最小空闲连接
spring.redis.lettuce.pool.min-idle=0
```

### 高级配置
```properties
# 数据库索引
spring.redis.database=0
# 连接超时
spring.redis.connect-timeout=2000ms
# 读取超时
spring.redis.read-timeout=2000ms
# 序列化方式
spring.redis.value-serializer=org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer
spring.redis.key-serializer=org.springframework.data.redis.serializer.StringRedisSerializer
```

## 缓存策略

### 缓存注解使用
```java
// 缓存方法结果
@Cacheable(value = "userCache", key = "#id")
public User getUserById(Long id) {
    return userRepository.findById(id);
}

// 更新缓存
@CachePut(value = "userCache", key = "#user.id")
public User updateUser(User user) {
    return userRepository.save(user);
}

// 删除缓存
@CacheEvict(value = "userCache", key = "#id")
public void deleteUser(Long id) {
    userRepository.deleteById(id);
}
```

### 缓存键命名规范
- 用户信息: `user:{id}`
- 订单信息: `order:{orderNo}`
- 车辆信息: `vehicle:{vehicleId}`
- 路线信息: `route:{routeId}`

## 监控和调试

### Redis CLI工具
```bash
# 连接Redis
redis-cli

# 查看所有键
KEYS *

# 查看键类型
TYPE key_name

# 查看键值
GET key_name

# 查看键过期时间
TTL key_name

# 删除键
DEL key_name

# 清空数据库
FLUSHDB
```

### 性能监控
```bash
# 查看Redis信息
INFO

# 查看内存使用
INFO memory

# 查看连接信息
INFO clients

# 查看命令统计
INFO stats
```

## 故障排除

### 常见问题
1. **连接超时**
   - 检查Redis服务是否启动
   - 检查防火墙设置
   - 检查网络连接

2. **内存不足**
   - 调整maxmemory配置
   - 设置合适的淘汰策略
   - 清理过期键

3. **性能问题**
   - 使用连接池
   - 批量操作
   - 合理设置过期时间

### 日志查看
```bash
# 查看Redis日志
tail -f /var/log/redis/redis-server.log

# 查看应用日志中的Redis相关信息
grep -i redis application.log
```

## 安全配置

### 密码保护
```properties
# 设置Redis密码
spring.redis.password=your_strong_password
```

### 网络安全
```properties
# 绑定到本地地址
bind 127.0.0.1
# 禁用危险命令
rename-command FLUSHDB ""
rename-command FLUSHALL ""
```

## 备份和恢复

### 数据备份
```bash
# 创建备份
redis-cli BGSAVE

# 手动备份
cp /var/lib/redis/dump.rdb /backup/redis_backup.rdb
```

### 数据恢复
```bash
# 停止Redis服务
sudo systemctl stop redis

# 恢复数据文件
cp /backup/redis_backup.rdb /var/lib/redis/dump.rdb

# 启动Redis服务
sudo systemctl start redis
```

## 最佳实践

1. **合理设置过期时间**
   - 热点数据设置较长过期时间
   - 冷数据设置较短过期时间

2. **使用合适的序列化方式**
   - 简单数据类型使用String序列化
   - 复杂对象使用JSON序列化

3. **监控缓存命中率**
   - 定期检查缓存效果
   - 调整缓存策略

4. **避免缓存雪崩**
   - 设置随机过期时间
   - 使用熔断机制

## 联系支持
如有问题，请联系技术支持团队或查看项目文档。
