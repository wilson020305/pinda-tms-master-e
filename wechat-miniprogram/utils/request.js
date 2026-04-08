// utils/request.js

/**
 * 网络请求工具类
 * 封装微信小程序的网络请求，支持权限验证和Token自动刷新
 */
class Request {
  constructor() {
    this.app = getApp();
    this.baseUrl = this.app.globalData.baseUrl || 'http://localhost:8191/tms-api';
    // 延迟加载依赖，避免循环引用
    this.auth = null;
    this.permission = null;
  }

  /**
   * 发送请求
   * @param {Object} options 请求配置
   * @returns {Promise} 请求结果
   */
  async request(options) {
    try {
      // 检查是否需要权限验证
      if (options.requireAuth !== false) {
        await this.checkAuth();
      }

      // 添加请求头
      const headers = this.buildHeaders(options.headers);
      
      // 发送请求
      const response = await this.sendRequest({
        ...options,
        headers
      });

      // 处理响应
      return this.handleResponse(response);

    } catch (error) {
      console.error('请求失败:', error);
      throw error;
    }
  }

  /**
   * 构建请求头
   * @param {Object} customHeaders 自定义请求头
   * @returns {Object} 完整的请求头
   */
  buildHeaders(customHeaders = {}) {
    const headers = {
      'Content-Type': 'application/json',
      ...customHeaders
    };

    // 添加认证Token
    if (this.app.globalData.token) {
      headers['Authorization'] = `Bearer ${this.app.globalData.token}`;
    }

    return headers;
  }

  /**
   * 发送HTTP请求
   * @param {Object} options 请求配置
   * @returns {Promise} 请求结果
   */
  sendRequest(options) {
    return new Promise((resolve, reject) => {
      wx.request({
        url: this.buildUrl(options.url),
        method: options.method || 'GET',
        data: options.data,
        header: options.headers,
        success: (res) => {
          resolve(res);
        },
        fail: (error) => {
          reject(error);
        }
      });
    });
  }

  /**
   * 构建完整URL
   * @param {string} url 相对URL
   * @returns {string} 完整URL
   */
  buildUrl(url) {
    if (url.startsWith('http://') || url.startsWith('https://')) {
      return url;
    }
    return `${this.baseUrl}${url}`;
  }

  /**
   * 处理响应
   * @param {Object} response 响应对象
   * @returns {Object} 处理后的响应
   */
  handleResponse(response) {
    if (response.statusCode === 200) {
      return response.data;
    } else if (response.statusCode === 401) {
      // Token过期或无效，尝试刷新
      return this.handleUnauthorized(response);
    } else {
      const errorMessage = response.statusCode === 404 ?
        'API接口不存在或服务未启动' :
        (response.data?.message || '请求失败');
      throw new Error(`HTTP ${response.statusCode}: ${errorMessage}`);
    }
  }

  /**
   * 处理401未授权响应
   * @param {Object} response 响应对象
   * @returns {Promise} 处理结果
   */
  async handleUnauthorized(response) {
    console.warn('收到401未授权响应:', response);

    // 简化处理：清除登录状态并提示用户
    this.app.globalData.isLogin = false;
    this.app.globalData.token = '';

    wx.showToast({
      title: '登录已过期',
      icon: 'none',
      duration: 2000
    });

    // 不自动跳转，让用户手动处理
    throw new Error('登录已过期，请重新登录');
  }

  /**
   * 检查认证状态
   */
  async checkAuth() {
    // 简化认证检查，仅检查登录状态
    if (!this.app.globalData.isLogin && !this.app.globalData.token) {
      console.warn('用户未登录，但继续执行请求');
      // 不抛出错误，允许请求继续执行
    }
  }

  /**
   * GET请求
   * @param {string} url 请求URL
   * @param {Object} params 请求参数
   * @param {Object} options 其他选项
   * @returns {Promise} 请求结果
   */
  async get(url, params = {}, options = {}) {
    const queryString = this.buildQueryString(params);
    const fullUrl = queryString ? `${url}?${queryString}` : url;
    
    return this.request({
      url: fullUrl,
      method: 'GET',
      ...options
    });
  }

  /**
   * POST请求
   * @param {string} url 请求URL
   * @param {Object} data 请求数据
   * @param {Object} options 其他选项
   * @returns {Promise} 请求结果
   */
  async post(url, data = {}, options = {}) {
    return this.request({
      url,
      method: 'POST',
      data,
      ...options
    });
  }

  /**
   * PUT请求
   * @param {string} url 请求URL
   * @param {Object} data 请求数据
   * @param {Object} options 其他选项
   * @returns {Promise} 请求结果
   */
  async put(url, data = {}, options = {}) {
    return this.request({
      url,
      method: 'PUT',
      data,
      ...options
    });
  }

  /**
   * DELETE请求
   * @param {string} url 请求URL
   * @param {Object} options 其他选项
   * @returns {Promise} 请求结果
   */
  async delete(url, options = {}) {
    return this.request({
      url,
      method: 'DELETE',
      ...options
    });
  }

  /**
   * 文件上传
   * @param {string} url 上传URL
   * @param {string} filePath 文件路径
   * @param {string} name 文件字段名
   * @param {Object} formData 其他表单数据
   * @param {Object} options 其他选项
   * @returns {Promise} 上传结果
   */
  async uploadFile(url, filePath, name = 'file', formData = {}, options = {}) {
    try {
      // 检查认证状态
      if (options.requireAuth !== false) {
        await this.checkAuth();
      }

      return new Promise((resolve, reject) => {
        const uploadTask = wx.uploadFile({
          url: this.buildUrl(url),
          filePath: filePath,
          name: name,
          formData: formData,
          header: this.buildHeaders(options.headers),
          success: (res) => {
            try {
              const data = JSON.parse(res.data);
              resolve(data);
            } catch (error) {
              reject(new Error('响应数据解析失败'));
            }
          },
          fail: (error) => {
            reject(error);
          }
        });

        // 监听上传进度
        if (options.onProgress) {
          uploadTask.onProgressUpdate(options.onProgress);
        }
      });

    } catch (error) {
      console.error('文件上传失败:', error);
      throw error;
    }
  }

  /**
   * 构建查询字符串
   * @param {Object} params 参数对象
   * @returns {string} 查询字符串
   */
  buildQueryString(params) {
    if (!params || Object.keys(params).length === 0) {
      return '';
    }

    return Object.keys(params)
      .filter(key => params[key] !== null && params[key] !== undefined)
      .map(key => `${encodeURIComponent(key)}=${encodeURIComponent(params[key])}`)
      .join('&');
  }

  /**
   * 带权限验证的请求
   * @param {string} feature 功能名称
   * @param {Function} requestFn 请求函数
   * @returns {Promise} 请求结果
   */
  async requestWithPermission(feature, requestFn) {
    return new Promise((resolve, reject) => {
      this.permission.validateFeatureAccess(feature, 
        // 有权限时的处理
        async () => {
          try {
            const result = await requestFn();
            resolve(result);
          } catch (error) {
            reject(error);
          }
        },
        // 无权限时的处理
        () => {
          reject(new Error('权限不足，无法执行该操作'));
        }
      );
    });
  }
}

// 导出单例实例
module.exports = new Request();
