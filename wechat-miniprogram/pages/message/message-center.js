// pages/message/message-center.js
const app = getApp();

Page({
  data: {
    messages: [],
    unreadCount: 0,
    activeTab: 'all', // all, system, order, promotion
    isLoading: false,
    isEmpty: false,
    filterTabs: [
      { key: 'all', name: '全部', count: 0 },
      { key: 'system', name: '系统消息', count: 0 },
      { key: 'order', name: '订单消息', count: 0 },
      { key: 'promotion', name: '活动推广', count: 0 }
    ]
  },

  onLoad() {
    console.log('消息中心页面加载');
    this.loadMessages();
  },

  onShow() {
    console.log('消息中心页面显示');
    this.loadMessages();
  },

  onPullDownRefresh() {
    console.log('下拉刷新');
    this.loadMessages();
  },

  onReachBottom() {
    console.log('触底加载更多');
    this.loadMoreMessages();
  },

  /**
   * 加载消息列表
   */
  async loadMessages() {
    this.setData({ isLoading: true });

    try {
      // 模拟数据，实际项目中应该调用真实API
      const mockMessages = [
        {
          id: 1,
          type: 'system',
          title: '系统维护通知',
          content: '系统将于今晚23:00-24:00进行维护升级，期间可能影响部分功能使用，敬请谅解。',
          time: '2024-01-10 14:30:00',
          isRead: false,
          avatar: '🔧'
        },
        {
          id: 2,
          type: 'order',
          title: '订单状态更新',
          content: '您的订单 TMS2024010001 已发货，预计明天送达。',
          time: '2024-01-10 13:20:00',
          isRead: false,
          avatar: '📦'
        },
        {
          id: 3,
          type: 'promotion',
          title: '新春活动开始啦！',
          content: '新春特惠活动正式开始，运费最高优惠50%，快来参与吧！',
          time: '2024-01-10 10:15:00',
          isRead: true,
          avatar: '🎉'
        },
        {
          id: 4,
          type: 'order',
          title: '配送完成',
          content: '您的订单 TMS2024010002 已成功配送，感谢您的使用！',
          time: '2024-01-09 16:45:00',
          isRead: true,
          avatar: '✅'
        }
      ];

      this.setData({
        messages: mockMessages,
        isEmpty: mockMessages.length === 0
      });
      
      this.updateTabCounts();
      this.updateUnreadCount();

    } catch (error) {
      console.error('加载消息失败:', error);
      wx.showToast({
        title: '加载失败',
        icon: 'none'
      });
    } finally {
      this.setData({ isLoading: false });
      wx.stopPullDownRefresh();
    }
  },

  /**
   * 加载更多消息
   */
  async loadMoreMessages() {
    // 实际项目中实现分页加载
    console.log('加载更多消息');
  },

  /**
   * 切换标签页
   */
  switchTab(e) {
    const { tab } = e.currentTarget.dataset;
    this.setData({ activeTab: tab });
  },

  /**
   * 点击消息项
   */
  onMessageTap(e) {
    const { message } = e.currentTarget.dataset;
    
    // 标记为已读
    if (!message.isRead) {
      this.markAsRead(message.id);
    }

    // 根据消息类型跳转到不同页面
    switch (message.type) {
      case 'order':
        // 跳转到订单详情
        wx.navigateTo({
          url: `/pages/order/order-list`
        });
        break;
      case 'system':
        // 显示系统消息详情
        this.showMessageDetail(message);
        break;
      case 'promotion':
        // 显示活动详情
        this.showMessageDetail(message);
        break;
      default:
        this.showMessageDetail(message);
    }
  },

  /**
   * 显示消息详情
   */
  showMessageDetail(message) {
    wx.showModal({
      title: message.title,
      content: message.content,
      showCancel: false,
      confirmText: '我知道了'
    });
  },

  /**
   * 标记消息为已读
   */
  markAsRead(messageId) {
    const messages = this.data.messages.map(msg => {
      if (msg.id === messageId) {
        return { ...msg, isRead: true };
      }
      return msg;
    });

    this.setData({ messages });
    this.updateUnreadCount();
  },

  /**
   * 标记所有消息为已读
   */
  markAllAsRead() {
    wx.showModal({
      title: '确认操作',
      content: '确定要标记所有消息为已读吗？',
      success: (res) => {
        if (res.confirm) {
          const messages = this.data.messages.map(msg => ({
            ...msg,
            isRead: true
          }));

          this.setData({ messages });
          this.updateUnreadCount();

          wx.showToast({
            title: '已全部标记为已读',
            icon: 'success'
          });
        }
      }
    });
  },

  /**
   * 删除消息
   */
  deleteMessage(e) {
    const { messageId } = e.currentTarget.dataset;
    
    wx.showModal({
      title: '确认删除',
      content: '确定要删除这条消息吗？',
      success: (res) => {
        if (res.confirm) {
          const messages = this.data.messages.filter(msg => msg.id !== messageId);
          this.setData({ 
            messages,
            isEmpty: messages.length === 0
          });
          
          this.updateTabCounts();
          this.updateUnreadCount();

          wx.showToast({
            title: '删除成功',
            icon: 'success'
          });
        }
      }
    });
  },

  /**
   * 更新标签页计数
   */
  updateTabCounts() {
    const { messages } = this.data;
    const filterTabs = this.data.filterTabs.map(tab => {
      let count = 0;
      if (tab.key === 'all') {
        count = messages.length;
      } else {
        count = messages.filter(msg => msg.type === tab.key).length;
      }
      return { ...tab, count };
    });

    this.setData({ filterTabs });
  },

  /**
   * 更新未读计数
   */
  updateUnreadCount() {
    const unreadCount = this.data.messages.filter(msg => !msg.isRead).length;
    this.setData({ unreadCount });
  },

  /**
   * 获取过滤后的消息列表
   */
  getFilteredMessages() {
    const { messages, activeTab } = this.data;
    if (activeTab === 'all') {
      return messages;
    }
    return messages.filter(msg => msg.type === activeTab);
  },

  /**
   * 跳转到通知设置
   */
  navigateToSettings() {
    wx.navigateTo({
      url: '/pages/message/notification-settings'
    });
  },

  /**
   * 页面分享
   */
  onShareAppMessage() {
    return {
      title: 'TMS消息中心',
      desc: '查看最新的系统消息和订单动态',
      path: '/pages/message/message-center'
    };
  }
});
