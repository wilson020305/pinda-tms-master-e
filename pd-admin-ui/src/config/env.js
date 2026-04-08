// 环境配置文件 - 替代.env.development
// 参考SAAS项目的成功配置

const env = {
    // 开发环境
  development: {
    // API基础路径 - 使用代理路径，与vue.config.js中的代理配置一致
    VUE_APP_BASE_API: '/api',

    // 开发环境请求域名前缀 - 修复端口为8080
    VUE_APP_DEV_REQUEST_DOMAIN_PREFIX: 'http://localhost:8080',

    // 生产环境请求域名前缀
    VUE_APP_PROD_REQUEST_DOMAIN_PREFIX: 'http://localhost:8191',

    // 应用标题
    VUE_APP_TITLE: 'TMS运输管理系统',

    // 是否启用Mock数据
    VUE_APP_USE_MOCK: false,

    // 后端服务地址
    BACKEND_URL: 'http://localhost:8191',

    // 前端服务地址 - 修复端口为8080
    FRONTEND_URL: 'http://localhost:8080',

    VUE_APP_ANALYTICS_ENDPOINT: ''
  },
  
  // 生产环境
  production: {
    VUE_APP_BASE_API: '/api', // 生产环境也使用相对路径，由nginx等代理处理
    VUE_APP_DEV_REQUEST_DOMAIN_PREFIX: '',
    VUE_APP_PROD_REQUEST_DOMAIN_PREFIX: '',
    VUE_APP_TITLE: 'TMS运输管理系统',
    VUE_APP_USE_MOCK: false,
    BACKEND_URL: 'http://localhost:8191',
    FRONTEND_URL: 'http://localhost:8081',

    VUE_APP_ANALYTICS_ENDPOINT: ''
  }
}

// 获取当前环境
const currentEnv = process.env.NODE_ENV || 'development'

// 导出当前环境配置
export default env[currentEnv]

// 导出所有环境配置
export { env }

// 设置全局环境变量（模拟.env文件的效果）
if (typeof window !== 'undefined') {
  window.VUE_APP_BASE_API = env[currentEnv].VUE_APP_BASE_API
  window.VUE_APP_DEV_REQUEST_DOMAIN_PREFIX = env[currentEnv].VUE_APP_DEV_REQUEST_DOMAIN_PREFIX
  window.VUE_APP_PROD_REQUEST_DOMAIN_PREFIX = env[currentEnv].VUE_APP_PROD_REQUEST_DOMAIN_PREFIX
  window.VUE_APP_TITLE = env[currentEnv].VUE_APP_TITLE
  window.VUE_APP_USE_MOCK = env[currentEnv].VUE_APP_USE_MOCK
  window.BACKEND_URL = env[currentEnv].BACKEND_URL
  window.FRONTEND_URL = env[currentEnv].FRONTEND_URL
  window.VUE_APP_ANALYTICS_ENDPOINT = env[currentEnv].VUE_APP_ANALYTICS_ENDPOINT
}
