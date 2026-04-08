# Redis接口配置说明

## 问题描述
前端显示Redis连接404错误，说明后端没有实现Redis测试接口。

## 解决方案

### 1. 在后端添加Redis测试接口

在Java后端项目中添加以下接口：

#### 创建Redis测试Controller

```java
package com.itheima.pinda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/redis")
    public Map<String, Object> testRedis() {
        Map<String, Object> result = new HashMap<>();
        long startTime = System.currentTimeMillis();
        
        try {
            // 测试Redis连接
            String testKey = "test:connection:" + System.currentTimeMillis();
            String testValue = "Redis连接测试成功";
            
            // 写入测试数据
            redisTemplate.opsForValue().set(testKey, testValue, 60, TimeUnit.SECONDS);
            
            // 读取测试数据
            Object retrievedValue = redisTemplate.opsForValue().get(testKey);
            
            // 删除测试数据
            redisTemplate.delete(testKey);
            
            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;
            
            result.put("status", "success");
            result.put("message", "Redis连接正常");
            result.put("responseTime", responseTime);
            result.put("testKey", testKey);
            result.put("testValue", testValue);
            result.put("retrievedValue", retrievedValue);
            result.put("timestamp", System.currentTimeMillis());
            
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;
            
            result.put("status", "error");
            result.put("message", "Redis连接失败: " + e.getMessage());
            result.put("responseTime", responseTime);
            result.put("error", e.getClass().getSimpleName());
            result.put("timestamp", System.currentTimeMillis());
        }
        
        return result;
    }
}
```

### 2. 配置Redis连接

#### 在application.yml中添加Redis配置

```yaml
spring:
  redis:
    host: localhost
    port: 6379
    password:  # 如果有密码，请填写
    database: 0
    timeout: 2000ms
    lettuce:
      pool:
        max-active: 8
        max-wait: -1ms
        max-idle: 8
        min-idle: 0
```

#### 添加Redis配置类

```java
package com.itheima.pinda.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        
        // 设置key序列化方式
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());
        
        // 设置value序列化方式
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        
        template.afterPropertiesSet();
        return template;
    }
}
```

### 3. 添加Redis依赖

#### 在pom.xml中添加依赖

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>

<dependency>
    <groupId>org.apache.commons</groupId>
    <artifactId>commons-pool2</artifactId>
</dependency>
```

## 测试步骤

### 1. 启动Redis服务
```bash
# Windows
redis-server

# Linux
sudo systemctl start redis

# Docker
docker run -d --name redis -p 6379:6379 redis:latest
```

### 2. 启动后端服务
确保Java后端服务运行在端口8191上。

### 3. 测试接口
```bash
# 测试ping接口
curl http://localhost:8191/test/ping

# 测试Redis接口
curl http://localhost:8191/test/redis
```

### 4. 前端测试
刷新前端页面，Redis状态应该显示为"正常"。

## 故障排除

### 常见问题

1. **Redis连接失败**
   - 检查Redis服务是否启动
   - 检查端口6379是否开放
   - 检查防火墙设置

2. **接口404错误**
   - 确认Controller类已添加
   - 检查RequestMapping路径
   - 重启后端服务

3. **序列化错误**
   - 检查Redis配置类
   - 确认依赖已添加
   - 检查实体类是否可序列化

## 预期结果

配置成功后，前端Redis状态监控应该显示：
- 状态：正常
- 响应时间：具体数值（毫秒）
- 最后检查：当前时间

如果仍有问题，请检查后端日志中的错误信息。
