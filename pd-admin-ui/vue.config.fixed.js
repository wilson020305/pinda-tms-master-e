'use strict'
const path = require('path')

function resolve(dir) {
  return path.join(__dirname, dir)
}

module.exports = {
  // 开发服务器配置
  devServer: {
    port: 8080,
    host: '0.0.0.0',
    open: true,
    allowedHosts: ['all'],
    
    // 🚀 简化后的代理配置 - 只需要两个后端服务
    proxy: {
      
      // 📊 聚合服务API (8191端口) - 处理权限、用户、客户、报表等
      '/api/authority': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api/authority': '/authority'  // 去掉tms-api前缀
        },
        logLevel: 'debug'
      },
      
      '/api/customer': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api/customer': '/customer'
        },
        logLevel: 'debug'
      },
      
      '/api/report': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api/report': '/report'
        },
        logLevel: 'debug'
      },
      
      '/api/dashboard': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api/dashboard': '/anno/dashboard'
        },
        logLevel: 'debug'
      },
      
      // 🏢 Web管理服务API (8161端口) - 处理订单、运单、业务等
      '/api/order': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/order': '/order-manager/order'
        },
        logLevel: 'debug'
      },
      
      '/api/transport-order': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/transport-order': '/transport-order-manager'
        },
        logLevel: 'debug'
      },
      
      '/api/cargo': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/cargo': '/order-manager/cargo'
        },
        logLevel: 'debug'
      },
      
      '/api/user-center': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/user-center': '/userCenter'
        },
        logLevel: 'debug'
      },
      
      '/api/business': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/business': '/business-hall'
        },
        logLevel: 'debug'
      },
      
      '/api/agency': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/agency': '/agency'
        },
        logLevel: 'debug'
      },
      
      '/api/driver-job': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/driver-job': '/driver-job-manager'
        },
        logLevel: 'debug'
      },
      
      '/api/pickup-dispatch': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/pickup-dispatch': '/pickup-dispatch-task-manager'
        },
        logLevel: 'debug'
      },
      
      '/api/transport-location': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/transport-location': '/transfor-center'
        },
        logLevel: 'debug'
      },
      
      // 🔧 测试和健康检查API
      '/api/test': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/test': '/test'
        },
        logLevel: 'debug'
      }
    }
  },

  // 其他配置保持不变
  publicPath: '/',
  outputDir: 'dist',
  assetsDir: 'static',
  
  configureWebpack: {
    resolve: {
      alias: {
        '@': resolve('src')
      }
    }
  },

  chainWebpack(config) {
    config.plugins.delete('preload') 
    config.plugins.delete('prefetch') 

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

    config
      .when(process.env.NODE_ENV !== 'development',
        config => {
          config
            .plugin('ScriptExtHtmlWebpackPlugin')
            .after('html')
            .use('script-ext-html-webpack-plugin', [{
              inline: /runtime\..*\.js$/
            }])
            .end()
          config
            .optimization.splitChunks({
              chunks: 'all',
              cacheGroups: {
                libs: {
                  name: 'chunk-libs',
                  test: /[\\/]node_modules[\\/]/,
                  priority: 10,
                  chunks: 'initial' 
                },
                elementUI: {
                  name: 'chunk-elementUI', 
                  priority: 20, 
                  test: /[\\/]node_modules[\\/]_?element-ui(.*)/ 
                },
                commons: {
                  name: 'chunk-commons',
                  test: resolve('src/components'), 
                  minChunks: 3, 
                  priority: 5,
                  reuseExistingChunk: true
                }
              }
            })
          config.optimization.runtimeChunk('single')
        }
      )
  }
}


