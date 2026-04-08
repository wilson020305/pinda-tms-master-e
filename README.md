# 品达TMS系统

## 系统简介

品达TMS（Transportation Management System）是一个现代化的物流运输管理系统，提供完整的运输管理解决方案。

## 系统架构

- **后端**: Spring Boot + MyBatis Plus + MySQL + Redis
- **前端**: Vue.js 2.x + Element UI + Vuex + Vue Router
- **数据库**: MySQL 5.7+
- **缓存**: Redis 3.0+

## 环境要求

### 后端环境
- Java 8+
- Maven 3.6+
- MySQL 5.7+
- Redis 3.0+

### 前端环境
- Node.js 8.9+
- npm 3.0+

## 快速启动

### 1. 克隆项目
```bash
git clone <repository-url>
cd pinda-tms-master
```

### 2. 配置数据库
1. 创建MySQL数据库：
```sql
CREATE DATABASE pinda_tms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 修改数据库配置：
编辑 `pd-aggregation/src/main/resources/application.yml` 文件，修改数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pinda_tms?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8&allowMultiQueries=true
    username: your_username
    password: your_password
```

### 3. 启动后端服务
```bash
cd pd-aggregation
mvn spring-boot:run
```

后端服务将在 `http://localhost:8081/tms-api` 启动

### 4. 启动前端服务
```bash
cd pd-admin-ui
npm install
npm run dev
```

前端服务将在 `http://localhost:8080` 启动

### 5. 使用Windows启动脚本（推荐）
直接双击运行 `start-tms.bat` 文件，脚本会自动启动前后端服务。

## 系统配置

### 后端配置
主要配置文件：`pd-aggregation/src/main/resources/application.yml`

- 服务端口：8081
- 上下文路径：/tms-api
- 数据库配置
- Redis配置
- 跨域配置

### 前端配置
主要配置文件：`pd-admin-ui/vue.config.js`

- 开发服务器端口：8080
- API代理配置：/tms-api -> http://localhost:8081
- 构建输出配置

## 功能特性

- 用户认证与授权
- 运输订单管理
- 车辆调度管理
- 路线规划
- 实时跟踪
- 报表统计
- 系统管理

## 开发指南

### 后端开发
1. 遵循RESTful API设计规范
2. 使用统一的响应格式
3. 实现完整的异常处理
4. 添加必要的日志记录

### 前端开发
1. 使用Vue.js组件化开发
2. 遵循Element UI设计规范
3. 实现响应式布局
4. 添加必要的错误处理

## 常见问题

### 1. 前端页面空白
- 检查后端服务是否正常启动
- 检查API代理配置是否正确
- 查看浏览器控制台错误信息

### 2. 后端连接失败
- 检查数据库服务是否启动
- 验证数据库连接配置
- 确认Redis服务状态

### 3. 跨域问题
- 后端已配置CORS支持
- 前端代理配置正确
- 检查浏览器安全策略

## 技术支持

如有问题，请联系开发团队或查看系统日志。

## 许可证

MIT License

