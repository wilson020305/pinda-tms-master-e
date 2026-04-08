import axios from 'axios'
import { Message, MessageBox } from 'element-ui'
import db from '@/utils/localstorage'
import envConfig from '@/config/env'
import { getToken } from '@/utils/auth'

// 创建独立的axios实例，避免与全局axios冲突
const axiosInstance = axios.create({
  timeout: 20000,
  headers: {
    'Content-Type': 'application/json;charset=utf-8'
  }
})

// 请求添加条件，如token
axiosInstance.interceptors.request.use(
  config => {
    // 验证码请求使用最小化请求头
    if (config.url && config.url.includes('/captcha')) {
      config.headers = {
        'Content-Type': 'application/json;charset=utf-8'
      }
      return config
    }
    
    // 其他请求的请求头处理
    const token = getToken()
    if (token && !config.headers['Authorization']) {
      config.headers['Authorization'] = `Bearer ${token}`
    }

    const headersSize = JSON.stringify(config.headers).length
    if (headersSize > 4000) { // 4KB限制
      console.warn('检测到请求头过大，正在清理:', headersSize)
      
      // 保留必要的头信息，清理其他可能过大的头
      const cleanHeaders = {
        'Content-Type': config.headers['Content-Type'] || 'application/json;charset=utf-8'
      }
      
      // 如果有Authorization头，检查长度
      if (config.headers['Authorization']) {
        const authHeader = config.headers['Authorization']
        if (authHeader.length > 1000) {
          console.warn('Authorization头过长，截取前1000字符')
          cleanHeaders['Authorization'] = authHeader.substring(0, 1000)
        } else {
          cleanHeaders['Authorization'] = authHeader
        }
      }
      
      config.headers = cleanHeaders
    }
    
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 接口返回处理
axiosInstance.interceptors.response.use(
  response => {
    // 验证码响应特殊处理
    if (response.config.url && response.config.url.includes('/captcha')) {
      // 验证码返回的是图片blob，不需要JSON解析
      return response
    }
    return response
  },
  error => {
    return Promise.reject(error)
  }
)

function extractMessage (payload) {
  if (!payload) return ''
  if (typeof payload === 'string') return payload
  if (Array.isArray(payload.errors) && payload.errors.length > 0) {
    const first = payload.errors[0]
    if (typeof first === 'string') return first
    if (first && first.defaultMessage) return first.defaultMessage
    if (first && first.message) return first.message
  }
  if (payload.msg) return payload.msg
  if (payload.message) return payload.message
  if (payload.error) return payload.error
  try {
    return JSON.stringify(payload)
  } catch (e) {
    return ''
  }
}

function handleError (error, reject) {
  if (error.code === 'ECONNABORTED') {
    Message({
      message: '请求超时'
    })
  } else if (error.response && error.response.data) {
    if (error.response.status === 431) {
      Message({
        message: '请求头过大，正在清理数据...',
        type: 'warning'
      })
      
      // 全面清理存储数据
      try {
        db.clear()
        sessionStorage.clear()
        document.cookie.split(";").forEach(function(c) { 
          document.cookie = c.replace(/^ +/, "").replace(/=.*/, "=;expires=" + new Date().toUTCString() + ";path=/"); 
        });
        
        // 延迟跳转，给用户看到清理提示
        setTimeout(() => {
          window.location.hash = '/login'
        }, 2000)
        
      } catch (e) {
        console.warn('清理存储数据失败:', e)
        window.location.hash = '/login'
      }
    } else {
      const backendMessage = extractMessage(error.response.data)
      if (backendMessage) {
        Message.error(backendMessage)
        error.message = backendMessage
      } else {
        Message.error(`请求失败(${error.response.status})`)
      }
    }
  } else if (error.message) {
    Message({
      message: error.message
    })
  }
  reject(error)
}

function handleSuccess (res, resolve) {
  // 验证码响应不需要JSON解析
  if (res.config.url && res.config.url.includes('/captcha')) {
    resolve(res)
    return
  }

  // 检查后端返回的错误状态
  if (res.data.isError || (res.data.code !== undefined && res.data.code !== 0 && res.data.code !== 200)) {
    // 未登录
    if (res.data.code === 40001) {
      MessageBox.alert(res.data.msg, '提醒', {
        confirmButtonText: '确定',
        callback: () => {
          window.location.hash = '/login'
        }
      })
    } else {
      Message.error(extractMessage(res.data) || '操作失败')
    }
  }
  resolve(res)
}

// http请求
const httpServer = (opts) => {
  // http默认配置
  const method = opts.method.toUpperCase()
          // baseURL
        // 开发环境： /api                   // 开发环境在 vue.config.js 中有 devServer.proxy 代理
        // 生产环境： /api                    // 生产环境也使用相对路径，由nginx等代理处理
        const isResourceApi = typeof opts.url === 'string' && opts.url.startsWith('/resource')
        const httpDefaultOpts = {
          method,
          // 优先使用环境配置，统一使用代理路径
          baseURL: isResourceApi ? '' : (envConfig.VUE_APP_BASE_API || '/api'),
    url: opts.url,
    responseType: opts.responseType || '',
    timeout: 20000,
    // 确保请求头不会过大
    headers: {
      'Content-Type': 'application/json;charset=utf-8'
    }
  }

  const dataRequest = ['PUT', 'POST', 'PATCH']
  if (dataRequest.includes(method)) {
    httpDefaultOpts.data = opts.data || {}
  } else {
    // 对于GET请求，只使用传入的数据，不添加额外参数
    httpDefaultOpts.params = opts.data || {}
  }

  // formData转换
  if (opts.formData) {
    httpDefaultOpts.transformRequest = [data => {
      const formData = new FormData()
      if (data) {
        Object.entries(data).forEach(item => {
          formData.append(item[0], item[1])
        })
      }
      return formData
    }]
  }

  // 验证码请求特殊处理
  if (opts.url && opts.url.includes('/captcha')) {
    httpDefaultOpts.headers = {
      'Content-Type': 'application/json;charset=utf-8'
    }
  }

  // 发起请求
  return new Promise((resolve, reject) => {
    axiosInstance(httpDefaultOpts)
      .then(res => {
        handleSuccess(res, resolve)
      })
      .catch(error => {
        handleError(error, reject)
      })
  })
}

export default httpServer
