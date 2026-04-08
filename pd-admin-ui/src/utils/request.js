import axios from 'axios'
import { Notification, MessageBox, Message } from 'element-ui'
import store from '@/store'
import { getToken } from '@/utils/auth'
import errorCode from '@/utils/errorCode'
import envConfig from '@/config/env'
import { trackApiResult } from '@/utils/analytics'

axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
// 创建axios实例
const service = axios.create({
  // axios中请求配置有baseURL选项，表示请求URL公共部分
  // 优先使用环境配置，如果没有则使用默认值
  baseURL: envConfig.VUE_APP_BASE_API || process.env.VUE_APP_BASE_API || '/api',
  // 超时
  timeout: 120000
})

// request拦截器
service.interceptors.request.use(config => {
  config.metadata = config.metadata || {}
  config.metadata.startTime = Date.now()
  // 检查请求头大小，避免431错误
  const headersSize = JSON.stringify(config.headers).length
  if (headersSize > 8000) { // 8KB限制
    console.warn('请求头过大，正在清理并重试:', headersSize)
    // 清理可能过大的头信息
    config.headers = {
      'Content-Type': 'application/json;charset=utf-8'
    }
  }
  
  // 是否需要设置 token
  const isToken = (config.headers || {}).isToken === false
  if (getToken() && !isToken) {
    const token = getToken()
    // 限制token长度，避免请求头过大
    if (token && token.length > 1000) {
      console.warn('Token过长，截取前1000字符')
      config.headers['Authorization'] = 'Bearer ' + token.substring(0, 1000)
    } else {
      config.headers['Authorization'] = 'Bearer ' + token
    }
  }
  // get请求映射params参数
  if (config.method === 'get' && config.params) {
    let url = config.url + '?';
    for (const propName of Object.keys(config.params)) {
      const value = config.params[propName];
      var part = encodeURIComponent(propName) + "=";
      if (value !== null && typeof(value) !== "undefined") {
        if (typeof value === 'object') {
          for (const key of Object.keys(value)) {
            let params = propName + '[' + key + ']';
            var subPart = encodeURIComponent(params) + "=";
            url += subPart + encodeURIComponent(value[key]) + "&";
          }
        } else {
          url += part + encodeURIComponent(value) + "&";
        }
      }
    }
    url = url.slice(0, -1);
    config.params = {};
    config.url = url;
  }
  const filterValue = ["null",null,undefined,"undefined"]
  // 处理地址携带参数
  if (config.params) {
    const params = JSON.parse(JSON.stringify(config.params))
    for (const key of Object.keys(params)) {
      if (filterValue.includes(params[key])) {
        delete params[key]
      }
    }
    config.params = params
  }
  if (config.data) {
    // 处理FormData表单格式
    if (Object.prototype.toString.call(config.data) === "[object FormData]") {
      const newFormData = new FormData()
      for (const key of config.data.keys()) {
        if (filterValue.includes(config.data.get(key)) === false) {
          newFormData.append(key,config.data.get(key))
        }
      }
      config.data = newFormData
    }
    // 处理URLSearchParams表单格式
    else if (Object.prototype.toString.call(config.data) === "[object URLSearchParams]") {
      const newURLSearchParams = new URLSearchParams()
      for (const key of config.data.keys()) {
        if (filterValue.includes(config.data.get(key)) === false) {
          newURLSearchParams.append(key,config.data.get(key))
        }
      }
      config.data = newURLSearchParams
    }
    // 处理普通JSON对象 - 过滤空值
    else if (typeof config.data === 'object' && config.data !== null && !Array.isArray(config.data)) {
      const cleanData = {}
      for (const key of Object.keys(config.data)) {
        if (!filterValue.includes(config.data[key])) {
          cleanData[key] = config.data[key]
        }
      }
      config.data = cleanData
    }
  }
  return config
}, error => {
    console.log(error)
    Promise.reject(error)
})

// 响应拦截器
service.interceptors.response.use(res => {
    // 统一成功判断：兼容 code===200、code===0、success===true
    const raw = res.data || {}
    const code = (raw.code !== undefined ? raw.code : 200)
    const success = (raw.success === true) || (code === 200) || (code === 0)
    const msg = raw.message || raw.msg || errorCode[code] || errorCode['default']
    const startTime = res?.config?.metadata?.startTime
    const latencyMs = typeof startTime === 'number' ? (Date.now() - startTime) : undefined
    trackApiResult({
      url: res?.config?.url,
      method: res?.config?.method,
      httpStatus: res?.status,
      bizCode: code,
      success,
      latencyMs,
      errorCode: success ? undefined : String(code),
      errorMsg: success ? undefined : msg
    })
    if (code === 401) {
      MessageBox.confirm('登录状态已过期，您可以继续留在该页面，或者重新登录', '系统提示', {
          confirmButtonText: '重新登录',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(() => {
        store.dispatch('LogOut').then(() => {
          location.href = '/tms/index';
        })
      })
      return Promise.reject('无效的会话，或者会话已过期，请重新登录。')
    } else if (code === 500) {
      Message({
        message: msg,
        type: 'error'
      })
      return Promise.reject(new Error(msg))
    } else if (code === 601) {
      Message({
        message: msg,
        type: 'warning'
      })
      return Promise.reject(new Error(msg))
    } else if (!success) {
      Notification.error({
        title: msg
      })
      return Promise.reject(msg || 'error')
    } else {
      return raw
    }
  },
  error => {
    console.log('err' + error)
    let { message } = error;
    const startTime = error?.config?.metadata?.startTime
    const latencyMs = typeof startTime === 'number' ? (Date.now() - startTime) : undefined
    trackApiResult({
      url: error?.config?.url,
      method: error?.config?.method,
      httpStatus: error?.response?.status,
      bizCode: error?.response?.data?.code,
      success: false,
      latencyMs,
      errorCode: error?.response?.status ? String(error.response.status) : 'network_error',
      errorMsg: message
    })
    
    // 专门处理431错误 - 请求头过大
    if (error.response && error.response.status === 431) {
      message = "请求头过大，正在清理数据并重试...";
      console.warn('检测到431错误，清理存储数据')
      
      // 清理所有存储数据
      try {
        localStorage.clear()
        sessionStorage.clear()
        document.cookie.split(";").forEach(function(c) { 
          document.cookie = c.replace(/^ +/, "").replace(/=.*/, "=;expires=" + new Date().toUTCString() + ";path=/"); 
        });
      } catch (e) {
        console.warn('清理存储数据失败:', e)
      }
      
      // 显示特殊提示
      Message({
        message: "检测到请求头过大，已清理数据，请重新操作",
        type: 'warning',
        duration: 3 * 1000
      })
      
      return Promise.reject(new Error('请求头过大，已清理数据'))
    }
    
    if (message == "Network Error") {
      message = "后端接口连接异常";
    } else if (message.includes("timeout")) {
      message = "系统接口请求超时";
    } else if (message.includes("Request failed with status code")) {
      message = "系统接口" + message.substr(message.length - 3) + "异常";
    }
    
    Message({
      message: message,
      type: 'error',
      duration: 5 * 1000
    })
    return Promise.reject(error)
  }
)

export default service
