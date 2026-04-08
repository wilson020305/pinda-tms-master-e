# TMS前后端连接修复说明

## 问题分析

### 为什么SAAS前后端能连接成功，而TMS不行？

通过对比分析，发现了以下关键差异：

#### 1. **环境变量配置缺失**
- **SAAS项目**：在`vue.config.js`中直接配置了代理路径`/saas-admin`，后端端口`8484`
- **TMS项目**：依赖`process.env.VUE_APP_BASE_API`环境变量，但项目中没有`.env.development`文件

#### 2. **代理配置不一致**
- **SAAS**：代理路径`/saas-admin` → 后端`http://192.168.18.147:8484`
- **TMS**：代理路径`/api` → 后端`http://localhost:8191`，但实际请求使用`/tms-api`

#### 3. **端口配置混乱**
- TMS前端配置了8081端口，但代理指向8191端口
- 缺少明确的环境变量配置

## 修复方案

### 1. **创建环境配置文件**
创建了`src/config/env.js`文件，替代缺失的`.env.development`文件：

```javascript
const env = {
  development: {
    VUE_APP_BASE_API: '/api',
    VUE_APP_DEV_REQUEST_DOMAIN_PREFIX: 'http://localhost:8081',
    VUE_APP_PROD_REQUEST_DOMAIN_PREFIX: 'http://localhost:8191',
    BACKEND_URL: 'http://localhost:8191',
    FRONTEND_URL: 'http://localhost:8081'
  }
}
```

### 2. **修复vue.config.js代理配置**
参考SAAS项目的成功配置：

```javascript
devServer: {
  host: '0.0.0.0',  // 使用0.0.0.0允许外部访问，参考SAAS配置
  port: 8081,
  proxy: {
    '/api': {
      target: 'http://localhost:8191',
      changeOrigin: true,
      pathRewrite: {
        '^/api': '/tms-api'
      }
    },
    '/tms-api': {
      target: 'http://localhost:8191',
      changeOrigin: true,
      pathRewrite: {
        '^/tms-api': '/tms-api'
      }
    }
  }
}
```

### 3. **修复API请求配置**
更新了所有API相关文件，使其使用环境配置：

- `src/utils/request.js`
- `src/api/index.js`
- `src/api/AxiosApi.js`
- `src/api/Common.js`

### 4. **创建启动脚本**
提供了修复后的启动脚本：
- `start-fixed-tms.bat` - Windows批处理版本
- `start-fixed-tms.ps1` - PowerShell版本

## 修复后的配置对比

| 配置项 | 修复前 | 修复后 |
|--------|--------|--------|
| 前端端口 | 8081 | 8081 |
| 后端端口 | 8191 | 8191 |
| 代理路径 | `/api` → `/tms-api` | `/api` → `/tms-api` + `/tms-api` → `/tms-api` |
| 环境变量 | 缺失 | 通过`env.js`配置 |
| 主机配置 | `localhost` | `0.0.0.0`（允许外部访问） |

## 使用方法

### 1. **启动前端服务**
```bash
# 使用批处理脚本
start-fixed-tms.bat

# 或使用PowerShell脚本
start-fixed-tms.ps1

# 或直接使用npm
npm run dev
```

### 2. **访问地址**
- 前端：http://localhost:8081
- 后端：http://localhost:8191

### 3. **验证连接**
前端会自动通过代理将`/api`请求转发到后端`/tms-api`接口。

## 关键修复点

1. **统一代理配置**：确保前端请求路径与后端接口路径一致
2. **环境变量管理**：通过`env.js`统一管理所有环境配置
3. **端口一致性**：前端8081端口，后端8191端口，代理正确转发
4. **CORS支持**：添加了跨域请求支持
5. **调试信息**：启用了代理调试日志，便于排查问题

## 注意事项

1. **确保后端服务已启动**：后端必须在8191端口运行
2. **检查防火墙设置**：确保8081和8191端口未被阻止
3. **依赖包安装**：首次运行前需要执行`npm install`
4. **Node.js版本**：需要Node.js 8.9+版本

## 故障排除

如果仍然无法连接，请检查：

1. 后端服务是否正常运行在8191端口
2. 浏览器控制台是否有错误信息
3. 网络请求是否正确转发（查看Network面板）
4. 代理配置是否正确生效

通过以上修复，TMS项目现在应该能够像SAAS项目一样成功连接前后端了。
