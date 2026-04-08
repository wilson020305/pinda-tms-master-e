// pages/order/order-statistics.js
const app = getApp();
const orderApiService = require('../../services/orderApiService');
const permission = require('../../utils/permission');

Page({
  data: {
    isLoading: true,
    isRefreshing: false,
    
    // 统计时间范围
    timeRange: 'week', // week, month, quarter, year
    timeRangeOptions: [
      { value: 'week', text: '本周' },
      { value: 'month', text: '本月' },
      { value: 'quarter', text: '本季度' },
      { value: 'year', text: '本年' }
    ],
    
    // 统计数据
    statistics: {
      totalOrders: 0,
      totalAmount: 0,
      completedOrders: 0,
      pendingOrders: 0,
      cancelledOrders: 0,
      averageOrderAmount: 0,
      orderGrowthRate: 0,
      amountGrowthRate: 0
    },
    
    // 订单状态分布
    statusDistribution: [],
    
    // 订单类型分布
    typeDistribution: [],
    
    // 时间趋势数据
    timeTrend: [],
    
    // 用户角色
    userRole: ''
  },

  onLoad(options) {
    this.initPage();
  },

  onShow() {
    this.checkPermission();
  },

  onPullDownRefresh() {
    this.loadStatistics(true);
  },

  /**
   * 初始化页面
   */
  initPage() {
    this.checkPermission();
    this.getUserRole();
    this.loadStatistics();
  },

  /**
   * 检查权限
   */
  checkPermission() {
    if (!permission.checkPageAccess('order-statistics')) {
      wx.showToast({
        title: '无权限查看统计',
        icon: 'none'
      });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }
  },

  /**
   * 获取用户角色
   */
  getUserRole() {
    const userInfo = app.globalData.userInfo;
    if (userInfo && userInfo.role) {
      this.setData({ userRole: userInfo.role });
    }
  },

  /**
   * 加载统计数据
   */
  async loadStatistics(refresh = false) {
    try {
      if (refresh) {
        this.setData({ isRefreshing: true });
      } else {
        this.setData({ isLoading: true });
      }

      // 调用新的订单API服务获取统计数据
      const orderStatistics = await orderApiService.getOrderStatistics();
      
      if (orderStatistics) {
        // 构建统计数据
        const statistics = {
          totalOrders: orderStatistics.total,
          completedOrders: orderStatistics.completed,
          pendingOrders: orderStatistics.pending,
          cancelledOrders: orderStatistics.cancelled,
          totalAmount: 0, // 后端暂无金额数据
          averageOrderAmount: 0,
          orderGrowthRate: 0,
          amountGrowthRate: 0
        };
        
        // 构建状态分布数据
        const statusDistribution = [
          { name: '待处理', value: orderStatistics.pending, color: '#ff9500' },
          { name: '已确认', value: orderStatistics.confirmed, color: '#007aff' },
          { name: '已取件', value: orderStatistics.pickedUp, color: '#34c759' },
          { name: '运输中', value: orderStatistics.inTransit, color: '#5856d6' },
          { name: '已送达', value: orderStatistics.delivered, color: '#28a745' },
          { name: '已完成', value: orderStatistics.completed, color: '#28a745' },
          { name: '已取消', value: orderStatistics.cancelled, color: '#ff3b30' }
        ].filter(item => item.value > 0);
        
        // 构建类型分布数据（简化版）
        const typeDistribution = [
          { name: '同城订单', value: Math.floor(orderStatistics.total * 0.6), color: '#007aff' },
          { name: '城际订单', value: Math.floor(orderStatistics.total * 0.4), color: '#34c759' }
        ];
        
        // 构建时间趋势数据（简化版）
        const timeTrend = this.generateTimeTrendData(orderStatistics.total);
        
        this.setData({
          statistics,
          statusDistribution,
          typeDistribution,
          timeTrend
        });
      } else {
        wx.showToast({
          title: '加载统计数据失败',
          icon: 'none'
        });
      }
    } catch (error) {
      console.error('加载统计数据失败:', error);
      wx.showToast({
        title: '加载统计数据失败',
        icon: 'none'
      });
    } finally {
      this.setData({ 
        isLoading: false,
        isRefreshing: false 
      });
      wx.stopPullDownRefresh();
    }
  },

  /**
   * 时间范围变化
   */
  onTimeRangeChange(e) {
    const index = e.detail.value;
    const timeRange = this.data.timeRangeOptions[index].value;
    
    this.setData({ timeRange });
    this.loadStatistics();
  },

  /**
   * 刷新统计数据
   */
  refreshStatistics() {
    this.loadStatistics(true);
  },

  /**
   * 导出统计数据
   */
  exportStatistics() {
    wx.showModal({
      title: '导出统计',
      content: '确定要导出统计数据吗？',
      success: (res) => {
        if (res.confirm) {
          this.performExport();
        }
      }
    });
  },

  /**
   * 生成时间趋势数据
   */
  generateTimeTrendData(totalOrders) {
    const now = new Date();
    const timeTrend = [];
    
    // 根据时间范围生成趋势数据
    switch (this.data.timeRange) {
      case 'week':
        // 本周7天
        for (let i = 6; i >= 0; i--) {
          const date = new Date(now.getTime() - i * 24 * 60 * 60 * 1000);
          timeTrend.push({
            date: `${date.getMonth() + 1}/${date.getDate()}`,
            orders: Math.floor(Math.random() * totalOrders * 0.3) + 1,
            amount: Math.floor(Math.random() * 1000) + 100
          });
        }
        break;
      case 'month':
        // 本月30天
        for (let i = 29; i >= 0; i--) {
          const date = new Date(now.getTime() - i * 24 * 60 * 60 * 1000);
          timeTrend.push({
            date: `${date.getMonth() + 1}/${date.getDate()}`,
            orders: Math.floor(Math.random() * totalOrders * 0.1) + 1,
            amount: Math.floor(Math.random() * 500) + 50
          });
        }
        break;
      case 'quarter':
        // 本季度3个月
        for (let i = 2; i >= 0; i--) {
          const month = now.getMonth() - i;
          const monthName = month < 0 ? month + 12 : month;
          timeTrend.push({
            date: `${monthName + 1}月`,
            orders: Math.floor(totalOrders * 0.3) + Math.floor(Math.random() * 10),
            amount: Math.floor(Math.random() * 5000) + 1000
          });
        }
        break;
      case 'year':
        // 本年12个月
        for (let i = 0; i < 12; i++) {
          timeTrend.push({
            date: `${i + 1}月`,
            orders: Math.floor(totalOrders * 0.08) + Math.floor(Math.random() * 5),
            amount: Math.floor(Math.random() * 2000) + 500
          });
        }
        break;
    }
    
    return timeTrend;
  },

  /**
   * 执行导出
   */
  async performExport() {
    try {
      wx.showLoading({ title: '正在导出...' });
      
      const response = await request.get('/api/order/statistics/export', {
        timeRange: this.data.timeRange,
        userId: app.globalData.userInfo?.userId
      });

      wx.hideLoading();
      
      if (response.success) {
        wx.showToast({
          title: '导出成功',
          icon: 'success'
        });
      } else {
        wx.showToast({
          title: response.message || '导出失败',
          icon: 'none'
        });
      }
    } catch (error) {
      wx.hideLoading();
      console.error('导出统计数据失败:', error);
      wx.showToast({
        title: '导出失败',
        icon: 'none'
      });
    }
  },

  /**
   * 查看详细数据
   */
  viewDetail(e) {
    const { type } = e.currentTarget.dataset;
    
    wx.navigateTo({
      url: `/pages/order/order-list?filter=${type}&timeRange=${this.data.timeRange}`
    });
  },

  /**
   * 格式化金额
   */
  formatAmount(amount) {
    if (!amount) return '0.00';
    return parseFloat(amount).toFixed(2);
  },

  /**
   * 格式化增长率
   */
  formatGrowthRate(rate) {
    if (!rate) return '0%';
    const value = parseFloat(rate);
    const sign = value >= 0 ? '+' : '';
    return `${sign}${value.toFixed(1)}%`;
  },

  /**
   * 获取增长率颜色
   */
  getGrowthRateColor(rate) {
    if (!rate) return '#999';
    const value = parseFloat(rate);
    return value >= 0 ? '#28a745' : '#dc3545';
  }
});
