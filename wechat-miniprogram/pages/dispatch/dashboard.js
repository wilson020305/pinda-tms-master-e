// pages/dispatch/dashboard.js
const app = getApp();

Page({
  data: {
    statistics: {
      totalTasks: 0,
      runningTasks: 0,
      completedTasks: 0,
      failedTasks: 0,
      todayTasks: 0,
      avgOptimizationScore: 0,
      totalCostSaved: 0,
      totalDistanceSaved: 0
    },
    
    realtimeTasks: [],
    algorithmPerformance: [],
    
    isLoading: true,
    refreshing: false,
    
    // 图表配置
    chartOptions: {
      width: 300,
      height: 200,
      backgroundColor: '#ffffff',
      color: ['#667eea', '#764ba2', '#f093fb', '#f5576c']
    },
    
    // 时间范围选项
    timeRangeOptions: [
      { value: 1, text: '今天' },
      { value: 7, text: '最近7天' },
      { value: 30, text: '最近30天' }
    ],
    selectedTimeRange: 7
  },

  onLoad() {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    this.loadDashboardData();
    this.startAutoRefresh();
  },

  onShow() {
    // 页面显示时刷新数据
    this.loadDashboardData();
  },

  onPullDownRefresh() {
    this.refreshDashboard();
  },

  onUnload() {
    // 清除定时器
    if (this.refreshTimer) {
      clearInterval(this.refreshTimer);
    }
  },

  // 加载仪表板数据
  async loadDashboardData() {
    this.setData({ isLoading: true });
    
    try {
      // 并行加载多个数据源
      const [statistics, realtimeTasks, algorithmPerformance] = await Promise.all([
        this.loadStatistics(),
        this.loadRealtimeTasks(),
        this.loadAlgorithmPerformance()
      ]);
      
      this.setData({
        statistics: statistics || this.data.statistics,
        realtimeTasks: realtimeTasks || [],
        algorithmPerformance: algorithmPerformance || [],
        isLoading: false
      });
      
    } catch (error) {
      console.error('加载仪表板数据失败:', error);
      this.loadMockData();
    }
    
    wx.stopPullDownRefresh();
  },

  // 加载统计数据
  async loadStatistics() {
    try {
      const request = require('../../utils/request');
      const response = await request.get('/dispatch/statistics');
      return response.data;
    } catch (error) {
      console.error('加载统计数据失败:', error);
      throw error;
    }
  },

  // 加载实时任务状态
  async loadRealtimeTasks() {
    try {
      const request = require('../../utils/request');
      const response = await request.get('/dispatch/realtime/status');
      return response.data;
    } catch (error) {
      console.error('加载实时任务状态失败:', error);
      throw error;
    }
  },

  // 加载算法性能数据
  async loadAlgorithmPerformance() {
    try {
      const request = require('../../utils/request');
      const response = await request.get('/dispatch/algorithm/performance', {
        days: this.data.selectedTimeRange
      });
      return response.data;
    } catch (error) {
      console.error('加载算法性能数据失败:', error);
      throw error;
    }
  },

  // 加载模拟数据
  loadMockData() {
    const mockStatistics = {
      totalTasks: 1250,
      runningTasks: 15,
      completedTasks: 1180,
      failedTasks: 55,
      todayTasks: 45,
      avgOptimizationScore: 92.5,
      totalCostSaved: 125000,
      totalDistanceSaved: 8500
    };
    
    const mockRealtimeTasks = [
      {
        id: 1,
        taskCode: 'TASK20250114001',
        taskName: '北京市区日常配送调度',
        status: 'PROCESSING',
        statusText: '处理中',
        progress: 65,
        orderCount: 150,
        vehicleCount: 12,
        algorithmType: 'Genetic VRP',
        startTime: '2025-01-14 06:00:00',
        estimatedEndTime: '2025-01-14 06:08:30'
      },
      {
        id: 2,
        taskCode: 'TASK20250114002',
        taskName: '紧急医疗物资配送',
        status: 'COMPLETED',
        statusText: '已完成',
        progress: 100,
        orderCount: 25,
        vehicleCount: 5,
        algorithmType: 'Enhanced A*',
        startTime: '2025-01-14 14:30:00',
        endTime: '2025-01-14 14:35:15',
        optimizationScore: 88.0
      }
    ];
    
    const mockAlgorithmPerformance = [
      { algorithm: 'Genetic VRP', avgScore: 92.5, usageCount: 45, avgTime: 45.2 },
      { algorithm: 'Enhanced A*', avgScore: 88.0, usageCount: 32, avgTime: 2.5 },
      { algorithm: 'Ant Colony VRP', avgScore: 89.3, usageCount: 28, avgTime: 38.7 }
    ];
    
    this.setData({
      statistics: mockStatistics,
      realtimeTasks: mockRealtimeTasks,
      algorithmPerformance: mockAlgorithmPerformance,
      isLoading: false
    });
  },

  // 刷新仪表板
  async refreshDashboard() {
    this.setData({ refreshing: true });
    await this.loadDashboardData();
    this.setData({ refreshing: false });
  },

  // 开始自动刷新
  startAutoRefresh() {
    // 每30秒自动刷新一次
    this.refreshTimer = setInterval(() => {
      this.loadRealtimeTasks().then(realtimeTasks => {
        this.setData({ realtimeTasks: realtimeTasks || this.data.realtimeTasks });
      }).catch(error => {
        console.error('自动刷新失败:', error);
      });
    }, 30000);
  },

  // 时间范围变更
  onTimeRangeChange(e) {
    const index = e.detail.value;
    const selectedRange = this.data.timeRangeOptions[index].value;
    
    this.setData({ selectedTimeRange: selectedRange });
    this.loadAlgorithmPerformance().then(data => {
      this.setData({ algorithmPerformance: data || this.data.algorithmPerformance });
    });
  },

  // 查看任务详情
  viewTaskDetail(e) {
    const taskId = e.currentTarget.dataset.id;
    wx.navigateTo({
      url: `/pages/dispatch/task-detail?id=${taskId}`
    });
  },

  // 创建新任务
  createNewTask() {
    wx.navigateTo({
      url: '/pages/dispatch/create-task'
    });
  },

  // 查看任务列表
  viewTaskList() {
    wx.navigateTo({
      url: '/pages/dispatch/task-list'
    });
  },

  // 查看算法管理
  viewAlgorithmManagement() {
    wx.navigateTo({
      url: '/pages/dispatch/algorithm-management'
    });
  },

  // 查看性能分析
  viewPerformanceAnalysis() {
    wx.navigateTo({
      url: '/pages/dispatch/performance-analysis'
    });
  },

  // 停止任务
  async stopTask(e) {
    const { id, name } = e.currentTarget.dataset;
    
    wx.showModal({
      title: '确认停止',
      content: `确定要停止任务"${name}"吗？`,
      success: async (res) => {
        if (res.confirm) {
          try {
            const request = require('../../utils/request');
            await request.put(`/dispatch/task/${id}/cancel`, {
              reason: '用户手动停止'
            });
            
            wx.showToast({ title: '任务已停止', icon: 'success' });
            this.loadRealtimeTasks();
          } catch (error) {
            console.error('停止任务失败:', error);
            wx.showToast({ title: '停止失败', icon: 'none' });
          }
        }
      }
    });
  },

  // 重试任务
  async retryTask(e) {
    const { id, name } = e.currentTarget.dataset;
    
    wx.showModal({
      title: '确认重试',
      content: `确定要重新执行任务"${name}"吗？`,
      success: async (res) => {
        if (res.confirm) {
          try {
            const request = require('../../utils/request');
            await request.post(`/dispatch/task/${id}/retry`);
            
            wx.showToast({ title: '任务已重新提交', icon: 'success' });
            this.loadRealtimeTasks();
          } catch (error) {
            console.error('重试任务失败:', error);
            wx.showToast({ title: '重试失败', icon: 'none' });
          }
        }
      }
    });
  },

  // 格式化数字
  formatNumber(num) {
    if (num >= 10000) {
      return (num / 10000).toFixed(1) + '万';
    } else if (num >= 1000) {
      return (num / 1000).toFixed(1) + 'K';
    }
    return num.toString();
  },

  // 格式化时间
  formatDuration(seconds) {
    if (seconds < 60) {
      return seconds + '秒';
    } else if (seconds < 3600) {
      return Math.floor(seconds / 60) + '分钟';
    } else {
      return Math.floor(seconds / 3600) + '小时';
    }
  },

  // 获取状态颜色
  getStatusColor(status) {
    const colorMap = {
      'PENDING': '#f39c12',
      'PROCESSING': '#3498db',
      'COMPLETED': '#27ae60',
      'FAILED': '#e74c3c',
      'CANCELLED': '#95a5a6'
    };
    return colorMap[status] || '#95a5a6';
  },

  // 获取算法颜色
  getAlgorithmColor(algorithm) {
    const colorMap = {
      'Genetic VRP': '#667eea',
      'Enhanced A*': '#764ba2',
      'Ant Colony VRP': '#f093fb',
      'NSGA-II Multi-Objective': '#f5576c'
    };
    return colorMap[algorithm] || '#95a5a6';
  }
});
