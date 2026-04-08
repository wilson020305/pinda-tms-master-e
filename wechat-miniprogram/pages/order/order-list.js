// pages/order/order-list.js

const app = getApp();
const orderApiService = require('../../services/orderApiService');
const permission = require('../../utils/permission');

Page({
  data: {
    // 搜索关键词
    searchKeyword: '',

    // 订单列表
    orders: [],
    filteredOrders: [],

    // 当前状态筛选
    currentStatus: 'all',

    // 状态统计
    statusCounts: {
      all: 0,
      pending: 0,
      confirmed: 0,
      in_transit: 0,
      delivered: 0,
      completed: 0
    },

    // 筛选选项
    filterOptions: {
      startDate: '',
      endDate: '',
      minAmount: '',
      maxAmount: ''
    },

    // 弹窗状态
    showFilterModal: false,
    showStatusModal: false,

    // 状态更新相关
    selectedOrder: null,
    availableStatuses: [
      { label: '已确认', value: 'confirmed' },
      { label: '运输中', value: 'in_transit' },
      { label: '已送达', value: 'delivered' },
      { label: '已完成', value: 'completed' }
    ],
    newStatusIndex: 0,
    needTrackingNumber: false,
    trackingNumber: '',
    statusRemark: '',

    // 分页信息
    pagination: {
      current: 1,
      size: 20,
      total: 0,
      hasMore: false
    },

    // 页面状态
    isLoading: false,

    // 用户角色和权限
    userRole: '',
    canCreateOrder: false,
    canUpdateStatus: false,
    canCancelOrder: false,
    canEditOrder: false,
    canViewStatistics: false
  },

  onLoad(options) {
    console.log('订单列表页面加载');
    this.initPage();

    // 如果有传入状态参数，设置默认筛选
    if (options.status) {
      this.setData({
        currentStatus: options.status
      });
    }
  },

  onShow() {
    // 检查权限
    this.checkPermissions();
    // 加载订单列表
    this.loadOrders();
  },

  onPullDownRefresh() {
    this.refreshOrders();
  },

  onReachBottom() {
    this.loadMoreOrders();
  },

  /**
   * 初始化页面
   */
  initPage() {
    // 获取用户信息和角色
    const userInfo = app.globalData.userInfo || {};
    this.setData({
      userRole: userInfo.role || 'CUSTOMER'
    });
  },

  /**
   * 检查权限
   */
  checkPermissions() {
    const userRole = this.data.userRole;

    this.setData({
      canCreateOrder: permission.validateFeatureAccess('create_order'),
      canUpdateStatus: userRole === 'CUSTOMER_MANAGER',
      canCancelOrder: permission.validateFeatureAccess('cancel_order'),
      canEditOrder: permission.validateFeatureAccess('edit_order'),
      canViewStatistics: permission.validateFeatureAccess('view_statistics')
    });
  },

  /**
   * 搜索输入变化
   */
  onSearchInput(e) {
    this.setData({
      searchKeyword: e.detail.value
    });
  },

  /**
   * 搜索订单
   */
  searchOrders() {
    this.setData({
      'pagination.current': 1
    });
    this.loadOrders();
  },

  /**
   * 切换状态筛选
   */
  switchStatus(e) {
    const status = e.currentTarget.dataset.status;
    this.setData({
      currentStatus: status,
      'pagination.current': 1
    });
    this.loadOrders();
  },

  /**
   * 加载订单列表
   */
  async loadOrders(refresh = true) {
    if (this.data.isLoading) return;

    this.setData({
      isLoading: true
    });

    try {
      const params = {
        page: refresh ? 1 : this.data.pagination.current,
        size: this.data.pagination.size,
        status: this.data.currentStatus === 'all' ? '' : this.data.currentStatus,
        keyword: this.data.searchKeyword,
        startDate: this.data.filterOptions.startDate,
        endDate: this.data.filterOptions.endDate,
        minAmount: this.data.filterOptions.minAmount,
        maxAmount: this.data.filterOptions.maxAmount
      };

      const result = await orderApiService.getOrderList(params);

      if (result.success) {
        const orders = this.formatOrderList(result.data.records || []);
        const statusCounts = result.data.statusCounts || {};

        this.setData({
          orders: refresh ? orders : [...this.data.orders, ...orders],
          filteredOrders: refresh ? orders : [...this.data.orders, ...orders],
          statusCounts,
          'pagination.current': result.data.current || 1,
          'pagination.total': result.data.total || 0,
          'pagination.hasMore': result.data.hasNext || false
        });

      } else {
        wx.showToast({
          title: result.message || '加载失败',
          icon: 'none'
        });
      }
    } catch (error) {
      console.error('加载订单列表失败:', error);
      wx.showToast({
        title: '网络错误，请重试',
        icon: 'none'
      });
    } finally {
      this.setData({
        isLoading: false
      });

      if (refresh) {
        wx.stopPullDownRefresh();
      }
    }
  },

  /**
   * 刷新订单列表
   */
  refreshOrders() {
    this.loadOrders(true);
  },

  /**
   * 加载更多订单
   */
  loadMoreOrders() {
    if (this.data.pagination.hasMore && !this.data.isLoading) {
      this.setData({
        'pagination.current': this.data.pagination.current + 1
      });
      this.loadOrders(false);
    }
  },

  /**
   * 格式化订单列表
   */
  formatOrderList(orders) {
    return orders.map(order => ({
      ...order,
      statusClass: this.getStatusClass(order.status),
      statusText: this.getStatusText(order.status),
      progressPercent: this.getProgressPercent(order.status),
      cargoSummary: this.getCargoSummary(order.cargoList || []),
      contactPhone: order.senderPhone || order.receiverPhone,
      canUpdateStatus: this.data.userRole === 'CUSTOMER_MANAGER' && order.status !== 'completed' && order.status !== 'cancelled'
    }));
  },

  /**
   * 获取状态样式类
   */
  getStatusClass(status) {
    const statusMap = {
      0: 'pending',
      1: 'confirmed',
      2: 'in_transit',
      3: 'delivered',
      4: 'completed',
      5: 'cancelled'
    };
    return statusMap[status] || 'pending';
  },

  /**
   * 获取状态文本
   */
  getStatusText(status) {
    const statusMap = {
      0: '待确认',
      1: '已确认',
      2: '运输中',
      3: '已送达',
      4: '已完成',
      5: '已取消'
    };
    return statusMap[status] || '未知状态';
  },

  /**
   * 获取进度百分比
   */
  getProgressPercent(status) {
    const progressMap = {
      0: 0,
      1: 25,
      2: 50,
      3: 75,
      4: 100,
      5: 0
    };
    return progressMap[status] || 0;
  },

  /**
   * 获取货物汇总信息
   */
  getCargoSummary(cargoList) {
    if (!cargoList || cargoList.length === 0) {
      return '暂无货物信息';
    }

    if (cargoList.length === 1) {
      const cargo = cargoList[0];
      return `${cargo.name} ${cargo.weight}kg ${cargo.quantity}件`;
    }

    const totalWeight = cargoList.reduce((sum, cargo) => sum + (parseFloat(cargo.weight) || 0), 0);
    const totalQuantity = cargoList.reduce((sum, cargo) => sum + (parseInt(cargo.quantity) || 0), 0);

    return `${cargoList.length}种货物 ${totalWeight}kg ${totalQuantity}件`;
  },

  /**
   * 显示筛选弹窗
   */
  showFilterModal() {
    this.setData({
      showFilterModal: true
    });
  },

  /**
   * 隐藏筛选弹窗
   */
  hideFilterModal() {
    this.setData({
      showFilterModal: false
    });
  },

  /**
   * 筛选日期变化
   */
  onStartDateChange(e) {
    this.setData({
      'filterOptions.startDate': e.detail.value
    });
  },

  onEndDateChange(e) {
    this.setData({
      'filterOptions.endDate': e.detail.value
    });
  },

  /**
   * 筛选金额变化
   */
  onMinAmountChange(e) {
    this.setData({
      'filterOptions.minAmount': e.detail.value
    });
  },

  onMaxAmountChange(e) {
    this.setData({
      'filterOptions.maxAmount': e.detail.value
    });
  },

  /**
   * 重置筛选条件
   */
  resetFilter() {
    this.setData({
      filterOptions: {
        startDate: '',
        endDate: '',
        minAmount: '',
        maxAmount: ''
      }
    });
  },

  /**
   * 应用筛选条件
   */
  applyFilter() {
    this.hideFilterModal();
    this.setData({
      'pagination.current': 1
    });
    this.loadOrders();
  },

  /**
   * 查看物流跟踪
   */
  viewTracking(e) {
    const orderId = e.currentTarget.dataset.orderId;
    wx.navigateTo({
      url: `/pages/order/order-tracking?orderId=${orderId}`
    });
  },

  /**
   * 联系客户
   */
  contactCustomer(e) {
    const phone = e.currentTarget.dataset.phone;
    if (phone) {
      wx.makePhoneCall({
        phoneNumber: phone,
        fail: () => {
          wx.showToast({
            title: '拨号失败',
            icon: 'none'
          });
        }
      });
    } else {
      wx.showToast({
        title: '电话号码不可用',
        icon: 'none'
      });
    }
  },

  /**
   * 显示状态更新弹窗
   */
  showStatusUpdateModal(e) {
    const order = e.currentTarget.dataset.order;
    this.setData({
      selectedOrder: order,
      showStatusModal: true,
      newStatusIndex: 0,
      needTrackingNumber: false,
      trackingNumber: '',
      statusRemark: ''
    });
  },

  /**
   * 隐藏状态更新弹窗
   */
  hideStatusModal() {
    this.setData({
      showStatusModal: false,
      selectedOrder: null
    });
  },

  /**
   * 状态选择变化
   */
  onStatusChange(e) {
    const index = parseInt(e.detail.value);
    const selectedStatus = this.data.availableStatuses[index];

    this.setData({
      newStatusIndex: index,
      needTrackingNumber: selectedStatus.value === 'in_transit'
    });
  },

  /**
   * 快递单号输入
   */
  onTrackingNumberChange(e) {
    this.setData({
      trackingNumber: e.detail.value
    });
  },

  /**
   * 状态备注输入
   */
  onStatusRemarkChange(e) {
    this.setData({
      statusRemark: e.detail.value
    });
  },

  /**
   * 确认状态更新
   */
  async confirmStatusUpdate() {
    const { selectedOrder, newStatusIndex, availableStatuses, trackingNumber, statusRemark, needTrackingNumber } = this.data;

    if (!selectedOrder) return;

    const newStatus = availableStatuses[newStatusIndex];

    // 验证必填项
    if (needTrackingNumber && !trackingNumber.trim()) {
      wx.showToast({
        title: '请输入快递单号',
        icon: 'none'
      });
      return;
    }

    try {
      wx.showLoading({
        title: '更新中...'
      });

      const params = {
        orderId: selectedOrder.id,
        status: newStatus.value,
        trackingNumber: trackingNumber.trim(),
        remark: statusRemark.trim()
      };

      const result = await orderApiService.updateOrderStatus(params);

      if (result.success) {
        wx.showToast({
          title: '状态更新成功',
          icon: 'success'
        });

        this.hideStatusModal();
        this.loadOrders();

      } else {
        wx.showToast({
          title: result.message || '更新失败',
          icon: 'none'
        });
      }
    } catch (error) {
      console.error('更新订单状态失败:', error);
      wx.showToast({
        title: '网络错误，请重试',
        icon: 'none'
      });
    } finally {
      wx.hideLoading();
    }
  },

  /**
   * 显示订单操作菜单
   */
  showOrderActions(e) {
    const order = e.currentTarget.dataset.order;
    const actions = ['查看详情', '物流跟踪'];

    if (this.data.canEditOrder && order.status === 'pending') {
      actions.push('编辑订单');
    }

    if (this.data.canCancelOrder && order.status === 'pending') {
      actions.push('取消订单');
    }

    wx.showActionSheet({
      itemList: actions,
      success: (res) => {
        const action = actions[res.tapIndex];
        switch (action) {
          case '查看详情':
            this.navigateToOrderDetail(order.id);
            break;
          case '物流跟踪':
            this.viewTracking({ currentTarget: { dataset: { orderId: order.id } } });
            break;
          case '编辑订单':
            this.editOrder(order.id);
            break;
          case '取消订单':
            this.cancelOrder(order.id);
            break;
        }
      }
    });
  },

  /**
   * 导航到订单详情
   */
  navigateToOrderDetail(e) {
    const orderId = typeof e === 'string' ? e : e.currentTarget.dataset.orderId;
    wx.navigateTo({
      url: `/pages/order/order-detail?id=${orderId}`
    });
  },

  /**
   * 导航到创建订单
   */
  navigateToCreateOrder() {
    wx.navigateTo({
      url: '/pages/order/create-order'
    });
  },

  /**
   * 编辑订单
   */
  editOrder(orderId) {
    wx.navigateTo({
      url: `/pages/order/order-edit?id=${orderId}`
    });
  },

  /**
   * 取消订单
   */
  async cancelOrder(orderId) {
    const result = await new Promise((resolve) => {
      wx.showModal({
        title: '确认取消',
        content: '确定要取消这个订单吗？',
        success: resolve
      });
    });

    if (!result.confirm) return;

    try {
      wx.showLoading({
        title: '取消中...'
      });

      const apiResult = await orderApiService.cancelOrder(orderId);

      if (apiResult.success) {
        wx.showToast({
          title: '订单已取消',
          icon: 'success'
        });

        this.loadOrders();

      } else {
        wx.showToast({
          title: apiResult.message || '取消失败',
          icon: 'none'
        });
      }
    } catch (error) {
      console.error('取消订单失败:', error);
      wx.showToast({
        title: '网络错误，请重试',
        icon: 'none'
      });
    } finally {
      wx.hideLoading();
    }
  },

  /**
   * 页面分享
   */
  onShareAppMessage() {
    return {
      title: '订单管理',
      path: '/pages/order/order-list'
    };
  },

  /**
   * 设置页面标题
   */
  onReady() {
    wx.setNavigationBarTitle({
      title: '我的订单'
    });
  }
});