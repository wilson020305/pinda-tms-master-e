'use strict'
const path = require('path')

function resolve(dir) {
  return path.join(__dirname, dir)
}

module.exports = {
  publicPath: '/',
  outputDir: 'dist',
  assetsDir: 'static',
  lintOnSave: false,
  devServer: {
    host: 'localhost',
    port: 3000,
    open: false,
    disableHostCheck: true,
    proxy: {
      '/api/authority/resource': {
        target: 'http://localhost:8764',
        changeOrigin: true,
        pathRewrite: {
          '^/api/authority': ''
        }
      },
      '/resource': {
        target: 'http://localhost:8202',
        changeOrigin: true,
        pathRewrite: {
          '^/resource': '/resource'
        }
      },
      '/api/resource': {
        target: 'http://localhost:8202',
        changeOrigin: true,
        pathRewrite: {
          '^/api/resource': '/resource'
        }
      },
      '/api/order': {
        target: 'http://localhost:8187',
        changeOrigin: true,
        pathRewrite: {
          '^/api/order': '/oms-api/order'
        }
      },
      '/api/anno': {
        target: 'http://localhost:8764',
        changeOrigin: true,
        pathRewrite: {
          '^/api/anno': '/anno'
        }
      },
      '/api/authority': {
        target: 'http://localhost:8764',
        changeOrigin: true,
        pathRewrite: {
          '^/api/authority': ''
        }
      },
      '/api/reconciliation': {
        target: 'http://localhost:8208',
        changeOrigin: true,
        pathRewrite: {
          '^/api/reconciliation': '/reconciliation-api/reconciliation'
        }
      },
      '/api/payable': {
        target: 'http://localhost:8213',
        changeOrigin: true,
        pathRewrite: {
          '^/api/payable': '/payable-api/payable'
        }
      },
      '/api/cargo': {
        target: 'http://localhost:8201',
        changeOrigin: true,
        pathRewrite: {
          '^/api/cargo': '/cargo-api/cargo'
        }
      },
      '/api/transport-order-manager': {
        target: 'http://localhost:8161',
        changeOrigin: true,
        pathRewrite: {
          '^/api/transport-order-manager': '/transport-order-manager'
        }
      },
      '/api/customer': {
        target: 'http://localhost:8186',
        changeOrigin: true,
        pathRewrite: {
          '^/api/customer': '/user-api/customer'
        }
      },
      '/api/partner': {
        target: 'http://localhost:8211',
        changeOrigin: true,
        pathRewrite: {
          '^/api/partner': '/partner-api/partner'
        }
      },
      '/api': {
        target: 'http://localhost:8191',
        changeOrigin: true,
        pathRewrite: {
          '^/api': '/tms-api'
        }
      }
    }
  },
  configureWebpack: {
    resolve: {
      alias: {
        '@': resolve('src')
      }
    }
  }
}
