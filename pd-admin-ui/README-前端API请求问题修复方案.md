# TMS前端API请求问题修复方案

## 🚨 问题描述

TMS前端启动后，无法发送API请求到后端服务，表现为：
- 页面加载正常，但没有任何网络活动
- 登录等接口调用失败
- 浏览器Network面板显示无请求
- 控制台无错误信息

## 🔍 根本原因分析

通过深入分析，发现了以下关键问题：

### 1. **代理配置缺失**
- `vue.config.js` 中缺少代理配置
- 前端请求无法转发到后端服务

### 2. **API路径配置混乱**
- 环境配置文件中的API路径不一致
- 多个API文件使用了不同的baseURL配置
- 开发环境和生产环境配置混乱

### 3. **环境变量缺失**
- 缺少标准的环境变量文件
- 配置依赖关系复杂

## ✅ 修复方案

### 1. **添加Vue代理配置**
在 `vue.config.js` 中添加了正确的代理配置：

```javascript
devServer: {
  proxy: {
    '/api': {
      target: 'http://localhost:8191',
      changeOrigin: true,
      pathRewrite: {
        '^/api': '/tms-api'  // 将 /api 重写为 /tms-api
      },
      logLevel: 'debug'  // 开启代理日志，方便调试
    }
  }
}
```

### 2. **统一API路径配置**
所有配置现在统一使用 `/api` 作为前端请求路径：

```javascript
// src/config/env.js
development: {
  VUE_APP_BASE_API: '/api',  // 统一使用 /api
  // ...
}

// src/api/index.js
baseURL: envConfig.VUE_APP_BASE_API || '/api'

// src/api/AxiosApi.js
baseURL: envConfig.VUE_APP_BASE_API || '/api'
```

### 3. **添加调试日志**
在API请求中添加了详细的调试日志：

```javascript
// 请求拦截器
console.log('发送请求:', {
  method: config.method,
  url: config.url,
  baseURL: config.baseURL,
  fullURL: config.baseURL + config.url
});

// 响应拦截器
console.log('收到响应:', {
  status: response.status,
  url: response.config.url,
  data: res
});
```

## 🚀 使用方法

### 1. **快速启动和测试**
```bash
# 使用启动脚本（推荐）
start-and-test.bat

# 或手动启动
npm run dev
```

### 2. **API配置测试**
启动后访问：`http://localhost:8081/api-test.html`

### 3. **检查配置状态**
在浏览器控制台查看API配置信息日志

## 📋 修复后的配置流程

```
前端请求: /api/authority/anno/login
    ↓
Vue代理: /api → /tms-api
    ↓
后端接收: http://localhost:8191/tms-api/authority/anno/login
```

## 🔧 故障排除步骤

### 步骤1：检查服务状态
```bash
# 检查前端端口
netstat -an | findstr ":8081"

# 检查后端端口
netstat -an | findstr ":8191"
```

### 步骤2：验证代理配置
在浏览器中访问：`http://localhost:8081/api/authority/anno/login`

### 步骤3：查看控制台日志
检查浏览器控制台的API配置信息和请求日志

### 步骤4：使用测试工具
运行 `api-test.html` 进行详细的网络诊断

## ⚠️ 常见问题

### 1. **代理不工作**
**原因**: Vue开发服务器代理配置错误
**解决**: 检查 `vue.config.js` 中的代理配置

### 2. **API路径错误**
**原因**: 环境配置文件中的路径不一致
**解决**: 确保所有配置都使用 `/api` 作为前端请求路径

### 3. **端口冲突**
**解决**: 运行启动脚本自动清理端口占用

### 4. **后端服务未启动**
**解决**: 确保后端服务在8191端口正常运行

## 📊 验证修复效果

修复完成后，应该能看到：

1. ✅ 前端服务在8081端口正常启动
2. ✅ 浏览器控制台显示API配置信息
3. ✅ 发送请求时显示详细的请求日志
4. ✅ 收到响应时显示详细的响应日志
5. ✅ 浏览器Network面板显示正常的网络活动
6. ✅ API测试工具能成功测试所有接口

## 🎯 关键修复点总结

1. **添加代理配置**: 在 `vue.config.js` 中添加正确的代理配置
2. **统一路径配置**: 所有配置使用 `/api` 作为前端请求路径
3. **修复环境配置**: 统一环境配置文件中的API路径
4. **添加调试日志**: 在API请求中添加详细的调试信息
5. **提供测试工具**: 创建API测试工具进行网络诊断

## 📞 如果仍有问题

如果按照以上方案修复后仍有问题，请：

1. 运行 `start-and-test.bat` 进行快速诊断
2. 使用 `api-test.html` 进行详细测试
3. 检查浏览器控制台的错误信息
4. 确认后端服务确实在8191端口运行
5. 检查是否有其他程序占用了相关端口

## 🔍 调试技巧

### 1. **查看控制台日志**
- 打开浏览器开发者工具
- 查看Console面板的API配置信息
- 观察请求和响应的详细日志

### 2. **使用Network面板**
- 查看Network面板的网络请求
- 检查请求URL和响应状态
- 分析请求头和响应头

### 3. **使用API测试工具**
- 运行 `api-test.html` 进行系统测试
- 分别测试代理配置和直接连接
- 查看详细的测试结果

通过以上修复，TMS项目应该能够正常建立前后端连接，API请求应该能够正常发送和接收。

---

**注意**: 本修复方案基于Vue CLI 4.x版本，如果使用其他版本可能需要相应调整配置。
