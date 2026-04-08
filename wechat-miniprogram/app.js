// app.js

// 引入认证和权限工具
const auth = require('./utils/auth');
const permission = require('./utils/permission');

App({
  globalData: {
    userInfo: null,
    isLogin: false,
    token: null,
    refreshToken: null,
    userRole: null,
    permissions: [],
    scene: null, // 小程序场景值

    // 后端API配置 - 统一使用模拟聚合服务地址
    baseUrl: 'http://localhost:8191/tms-api',

    // API版本和配置
    apiVersion: 'v1',
    timeout: 30000,
    retryCount: 3,

    // 模拟用户数据（保留用于开发测试）
    users: [
      { id: 'u001', username: 'customer', password: '123456', role: 'CUSTOMER', name: '张三', phone: '13800138001' },
      { id: 'u002', username: 'manager', password: '123456', role: 'CUSTOMER_MANAGER', name: '李经理', phone: '13800138002' },
      { id: 'u003', username: 'admin', password: '123456', role: 'ADMIN', name: '管理员', phone: '13800138003' }
    ],

    // 模拟订单数据（保留用于开发测试）
    orders: [],

    // 货物类型
    cargoTypes: ['电子产品', '服装鞋帽', '食品饮料', '家具建材', '其他']
  },

  onLaunch(options) {
    console.log('TMS小程序启动', options);

    // 保存场景值
    this.globalData.scene = options.scene;

    // 使用setTimeout确保页面注册完成后再执行初始化
    setTimeout(() => {
      try {
        // 初始化认证状态
        auth.initAuthState();

        // 验证场景访问权限
        if (!auth.validateSceneAccess(options.scene)) {
          console.warn('当前场景无访问权限:', options.scene);
        }

        // 初始化数据
        this.initData();
      } catch (error) {
        console.error('应用初始化失败:', error);
        // 即使初始化失败，也要确保基本功能可用
        this.globalData.isLogin = false;
      }
    }, 100);
  },

  onShow(options) {
    console.log('TMS小程序显示', options);

    // 更新场景值
    if (options && options.scene) {
      this.globalData.scene = options.scene;
    }

    // 检查认证状态
    auth.onAppShow();
  },

  onHide() {
    console.log('TMS小程序隐藏');

    // 保存认证状态
    auth.onAppHide();
  },

  // 初始化数据
  initData() {
    // 认证状态已在auth.initAuthState()中处理
    console.log('初始化应用数据');

    // 清除过期的权限缓存
    permission.clearPermissionCache();

    // 记录启动时间
    this.globalData.launchTime = Date.now();

    // 尝试从本地存储恢复登录状态
    this.restoreLoginState();

    // 初始化订单数据（保留作为备用，实际使用API获取）
    this.globalData.orders = [
      {
        id: 'O001',
        orderNo: 'TMS20250118001',
        status: 'PENDING',
        statusText: '待处理',
        userId: 'u001',
        senderName: '张三',
        senderPhone: '13800138001',
        senderAddress: '北京市朝阳区建国路88号',
        receiverName: '李四',
        receiverPhone: '13900139001',
        receiverAddress: '上海市浦东新区陆家嘴金融中心',
        cargoList: [{ name: '电子产品', weight: 2.5, volume: 0.8, quantity: 1 }],
        totalPrice: 156.50,
        createTime: '2025-01-18 10:30',
        trackingNo: 'TK001'
      },
      {
        id: 'O002',
        orderNo: 'TMS20250118002',
        status: 'SHIPPED',
        statusText: '运输中',
        userId: 'u001',
        senderName: '王五',
        senderPhone: '13800138003',
        senderAddress: '广州市天河区珠江新城',
        receiverName: '赵六',
        receiverPhone: '13900139002',
        receiverAddress: '深圳市南山区科技园',
        cargoList: [{ name: '服装', weight: 1.2, volume: 0.5, quantity: 3 }],
        totalPrice: 289.00,
        createTime: '2025-01-18 09:15',
        trackingNo: 'TK002'
      },
      {
        id: 'O003',
        orderNo: 'TMS20250117001',
        status: 'DELIVERED',
        statusText: '已送达',
        userId: 'u001',
        senderName: '刘七',
        senderPhone: '13800138004',
        senderAddress: '杭州市西湖区文三路',
        receiverName: '陈八',
        receiverPhone: '13900139003',
        receiverAddress: '南京市鼓楼区中山路',
        cargoList: [{ name: '家具配件', weight: 5.0, volume: 2.1, quantity: 2 }],
        totalPrice: 425.80,
        createTime: '2025-01-17 14:20',
        trackingNo: 'TK003'
      },
      {
        id: 'O004',
        orderNo: 'TMS20250117002',
        status: 'PENDING',
        statusText: '待处理',
        userId: 'u001',
        senderName: '孙九',
        senderPhone: '13800138005',
        senderAddress: '成都市锦江区春熙路',
        receiverName: '周十',
        receiverPhone: '13900139004',
        receiverAddress: '重庆市渝中区解放碑',
        cargoList: [{ name: '文具用品', weight: 0.8, volume: 0.3, quantity: 5 }],
        totalPrice: 198.30,
        createTime: '2025-01-17 16:45',
        trackingNo: ''
      },
      {
        id: 'O005',
        orderNo: 'TMS20250116001',
        status: 'SHIPPED',
        statusText: '运输中',
        userId: 'u001',
        senderName: '吴十一',
        senderPhone: '13800138006',
        senderAddress: '武汉市武昌区中南路',
        receiverName: '郑十二',
        receiverPhone: '13900139005',
        receiverAddress: '长沙市岳麓区橘子洲',
        cargoList: [{ name: '数码配件', weight: 1.5, volume: 0.6, quantity: 4 }],
        totalPrice: 356.70,
        createTime: '2025-01-16 11:30',
        trackingNo: 'TK005'
      },
      {
        id: 'O006',
        orderNo: 'TMS20250115001',
        status: 'DELIVERED',
        statusText: '已送达',
        userId: 'u002',
        senderName: '李经理',
        senderPhone: '13800138002',
        senderAddress: '天津市和平区南京路',
        receiverName: '客户A',
        receiverPhone: '13900139006',
        receiverAddress: '石家庄市长安区中山路',
        cargoList: [{ name: '办公用品', weight: 3.2, volume: 1.0, quantity: 6 }],
        totalPrice: 278.90,
        createTime: '2025-01-15 08:45',
        trackingNo: 'TK006'
      }
    ];
  },

  // 恢复登录状态
  restoreLoginState() {
    try {
      const userInfo = wx.getStorageSync('userInfo');
      const token = wx.getStorageSync('token');

      if (userInfo && token) {
        this.globalData.userInfo = userInfo;
        this.globalData.token = token;
        this.globalData.isLogin = true;
        console.log('已恢复登录状态:', userInfo);
      }
    } catch (error) {
      console.warn('恢复登录状态失败:', error);
    }
  },

  // 获取用户信息 - 使用真实API
  async getUserInfo(userId) {
    try {
      const realApi = require('./utils/realApi');
      const response = await realApi.getUserInfo(userId);

      if (response && response.data) {
        // 更新全局用户信息
        this.globalData.userInfo = { ...this.globalData.userInfo, ...response.data };
        wx.setStorageSync('userInfo', this.globalData.userInfo);
        return { success: true, data: response.data };
      } else {
        return { success: false, message: '获取用户信息失败' };
      }
    } catch (error) {
      console.error('获取用户信息API调用失败:', error);
      return { success: false, message: error.message || '获取用户信息失败' };
    }
  },

  // 登录 - 使用真实API
  async login(username, password) {
    try {
      const realApi = require('./utils/realApi');
      const response = await realApi.login({ username, password });

      if (response && response.data) {
        const user = response.data;
        this.globalData.userInfo = user;
        this.globalData.isLogin = true;
        this.globalData.token = user.token || response.token;

        // 保存到本地存储
        wx.setStorageSync('userInfo', user);
        wx.setStorageSync('token', this.globalData.token);

        return { success: true, data: user };
      } else {
        return { success: false, message: '登录失败，请检查用户名和密码' };
      }
    } catch (error) {
      console.error('登录API调用失败:', error);
      return { success: false, message: error.message || '登录失败，请检查网络连接' };
    }
  },

  // 退出登录
  logout() {
    this.globalData.userInfo = null;
    this.globalData.isLogin = false;
    this.globalData.token = null;

    // 清除本地存储
    wx.removeStorageSync('userInfo');
    wx.removeStorageSync('token');

    // 可选：调用后端登出API
    try {
      const realApi = require('./utils/realApi');
      realApi.logout().catch(err => console.warn('登出API调用失败:', err));
    } catch (error) {
      console.warn('登出API调用失败:', error);
    }
  },

  // 创建订单 - 使用真实API
  async createOrder(orderData) {
    try {
      const realApi = require('./utils/realApi');

      console.log('创建订单参数:', orderData);

      const response = await realApi.createOrder(orderData);

      // 兼容 Result 包装或直接数据
      const payload = (response && response.data) ? response.data : response;
      if (payload) {
        const order = {
          id: payload.id || payload.orderId || 'O' + Date.now(),
          orderNo: payload.orderNo || 'TMS' + new Date().toISOString().slice(0, 10).replace(/-/g, '') + Math.floor(Math.random() * 1000),
          status: payload.status || 'PENDING',
          statusText: payload.statusText || '待处理',
          createTime: payload.createTime || new Date().toLocaleString(),
          trackingNo: payload.trackingNo || '',
          ...orderData,
          ...payload
        };

        this.globalData.orders.unshift(order);
        return { success: true, data: order };
      } else {
        throw new Error('订单创建响应格式错误');
      }
    } catch (error) {
      console.error('订单创建API调用失败:', error);

      // 降级到模拟创建
      return this.createOrderFallback(orderData);
    }
  },

  // 模拟订单创建（降级方案）
  createOrderFallback(orderData) {
    const order = {
      id: 'O' + Date.now(),
      orderNo: 'TMS' + new Date().toISOString().slice(0, 10).replace(/-/g, '') + Math.floor(Math.random() * 1000),
      status: 'PENDING',
      statusText: '待处理',
      createTime: new Date().toLocaleString(),
      trackingNo: '',
      ...orderData
    };
    this.globalData.orders.unshift(order);
    return { success: true, data: order };
  },

  // 计算价格 - 使用真实API
  async calculatePrice(cargoList, senderAddress = '', receiverAddress = '') {
    try {
      const realApi = require('./utils/realApi');

      // 构建价格计算参数
      const params = {
        cargoList: cargoList,
        senderAddress: senderAddress,
        receiverAddress: receiverAddress,
        // 添加其他可能需要的参数
        orderType: 2, // 城际订单
        pickupType: 1  // 上门取件
      };

      console.log('价格计算参数:', params);

      const response = await realApi.calculatePrice(params);

      // 兼容 Result 包装或直接数据
      const payload = (response && response.data) ? response.data : response;
      if (payload) {
        const total = parseFloat(payload.totalPrice || payload.amount || payload.totalAmount || 0);
        return {
          success: true,
          data: {
            totalPrice: isNaN(total) ? 0 : total,
            details: payload.details || {
              baseAmount: payload.baseAmount,
              weightAmount: payload.weightAmount,
              distanceAmount: payload.distanceAmount
            }
          }
        };
      } else {
        throw new Error('价格计算响应格式错误');
      }
    } catch (error) {
      console.error('价格计算API调用失败:', error);

      // 降级到模拟计算
      return this.calculatePriceFallback(cargoList);
    }
  },

  // 模拟价格计算（降级方案）
  calculatePriceFallback(cargoList) {
    const totalWeight = cargoList.reduce((sum, item) => sum + (item.weight || 0), 0);
    const basePrice = 50;
    const weightPrice = totalWeight * 8;
    const totalPrice = basePrice + weightPrice;
    return {
      success: true,
      data: {
        totalPrice: Math.round(totalPrice),
        details: {
          basePrice: { name: '基础费用', amount: basePrice },
          weightPrice: { name: '重量费用', amount: weightPrice }
        }
      }
    };
  },

  // 更新订单状态 - 使用真实API
  async updateOrderStatus(orderId, status, description = '') {
    try {
      const realApi = require('./utils/realApi');

      const updateData = {
        status: this.convertStatusToBackend(status),
        description: description
      };

      console.log('更新订单状态参数:', { orderId, updateData });

      const response = await realApi.updateOrderStatus(orderId, updateData);

      if (response) {
        // 同时更新本地缓存
        const order = this.globalData.orders.find(o => o.id === orderId);
        if (order) {
          order.status = status;
          order.statusText = this.getStatusText(status);
          if (description.includes('快递单号')) {
            order.trackingNo = description.replace('快递单号：', '');
          }
        }

        return { success: true, data: order };
      } else {
        throw new Error('订单状态更新失败');
      }
    } catch (error) {
      console.error('订单状态更新API调用失败:', error);

      // 降级到模拟更新
      return this.updateOrderStatusFallback(orderId, status, description);
    }
  },

  // 模拟订单状态更新（降级方案）
  updateOrderStatusFallback(orderId, status, trackingNo) {
    const order = this.globalData.orders.find(o => o.id === orderId);
    if (order) {
      order.status = status;
      order.statusText = this.getStatusText(status);
      if (trackingNo) order.trackingNo = trackingNo;
      return { success: true, data: order };
    }
    return { success: false, message: '订单不存在' };
  },

  // 将前端状态转换为后端状态码
  convertStatusToBackend(frontendStatus) {
    const statusMap = {
      'PENDING': 1,      // 待处理
      'CONFIRMED': 2,    // 已确认
      'SHIPPED': 4,      // 运输中
      'DELIVERED': 7,    // 已送达
      'CANCELLED': 9     // 已取消
    };
    return statusMap[frontendStatus] || 1;
  },

  // 取消订单 - 使用真实API
  async cancelOrder(orderId, reason = '用户取消') {
    try {
      const realApi = require('./utils/realApi');

      console.log('取消订单参数:', { orderId, reason });

      const response = await realApi.cancelOrder(orderId, reason);

      if (response) {
        // 同时更新本地缓存
        const order = this.globalData.orders.find(o => o.id === orderId);
        if (order) {
          order.status = 'CANCELLED';
          order.statusText = '已取消';
        }

        return { success: true, data: order };
      } else {
        throw new Error('订单取消失败');
      }
    } catch (error) {
      console.error('订单取消API调用失败:', error);

      // 降级到模拟取消
      return this.cancelOrderFallback(orderId, reason);
    }
  },

  // 模拟订单取消（降级方案）
  cancelOrderFallback(orderId, reason) {
    const order = this.globalData.orders.find(o => o.id === orderId);
    if (order) {
      order.status = 'CANCELLED';
      order.statusText = '已取消';
      return { success: true, data: order };
    }
    return { success: false, message: '订单不存在' };
  },

  // 获取状态文本
  getStatusText(status) {
    const map = {
      'PENDING': '待处理',
      'CONFIRMED': '已确认',
      'SHIPPED': '运输中',
      'DELIVERED': '已送达',
      'CANCELLED': '已取消'
    };
    return map[status] || '未知';
  }
})
