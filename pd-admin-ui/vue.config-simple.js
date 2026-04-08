'use strict'
const path = require('path')
const defaultSettings = require('./src/settings.js')

function resolve(dir) {
  return path.join(__dirname, dir)
}

const name = defaultSettings.title || '品达TMS系统' // 标题
const port = process.env.port || process.env.npm_config_port || 3000

module.exports = {
  publicPath: process.env.NODE_ENV === "production" ? "/tms/" : "/",
  outputDir: 'dist',
  assetsDir: 'static',
  lintOnSave: process.env.NODE_ENV === 'development',
  productionSourceMap: false,
  
  devServer: {
    host: 'localhost',
    port: port,
    open: false,
    proxy: {
      '/tms-api': {
        target: `http://localhost:8191`,
        changeOrigin: true,
        pathRewrite: {
          '^/tms-api': ''
        },
        timeout: 30000
      }
    }
  },
  
  configureWebpack: {
    name: name,
    resolve: {
      alias: {
        '@': resolve('src')
      }
    }
  },
  
  chainWebpack(config) {
    config.plugins.delete('preload')
    config.plugins.delete('prefetch')
    
    // SVG图标处理
    config.module
      .rule('svg')
      .exclude.add(resolve('src/assets/icons'))
      .end()
    config.module
      .rule('icons')
      .test(/\.svg$/)
      .include.add(resolve('src/assets/icons'))
      .end()
      .use('svg-sprite-loader')
      .loader('svg-sprite-loader')
      .options({
        symbolId: 'icon-[name]'
      })
      .end()
  }
}
