const { defineConfig } = require('@vue/cli-service')

module.exports = defineConfig({
  // 基本配置
  publicPath: '/',
  outputDir: 'dist',
  assetsDir: 'static',
  
  // 开发服务器配置
  devServer: {
    host: '0.0.0.0',
    port: 8081,
    open: true,
    
    // 简化的代理配置
    proxy: {
      '/api': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api': '/tms-api'
        },
        logLevel: 'debug'
      }
    },
    
    // 基本CORS支持
    headers: {
      'Access-Control-Allow-Origin': '*',
      'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS',
      'Access-Control-Allow-Headers': 'Content-Type, Authorization'
    }
  },
  
  // 生产环境配置
  productionSourceMap: false,
  
  // 构建配置
  configureWebpack: {
    resolve: {
      alias: {
        '@': require('path').resolve(__dirname, 'src')
      }
    }
  }
})
