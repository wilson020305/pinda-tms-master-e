// pages/message/notification-settings.js
const app = getApp();

Page({
  data: {
    settings: {
      systemNotice: true,
      orderUpdates: true,
      promotions: false,
      soundEnabled: true,
      vibrationEnabled: true,
      nightMode: false
    },
    timeSettings: {
      startTime: '09:00',
      endTime: '21:00'
    }
  },

  onLoad() {
    console.log('通知设置页面加载');
    this.loadSettings();
  },

  onShow() {
    console.log('通知设置页面显示');
  },

  /**
   * 加载设置
   */
  loadSettings() {
    try {
      const settings = wx.getStorageSync('notificationSettings');
      const timeSettings = wx.getStorageSync('notificationTimeSettings');
      
      if (settings) {
        this.setData({ settings });
      }
      
      if (timeSettings) {
        this.setData({ timeSettings });
      }
    } catch (error) {
      console.error('加载设置失败:', error);
    }
  },

  /**
   * 保存设置
   */
  saveSettings() {
    try {
      wx.setStorageSync('notificationSettings', this.data.settings);
      wx.setStorageSync('notificationTimeSettings', this.data.timeSettings);
      
      wx.showToast({
        title: '设置已保存',
        icon: 'success'
      });
    } catch (error) {
      console.error('保存设置失败:', error);
      wx.showToast({
        title: '保存失败',
        icon: 'none'
      });
    }
  },

  /**
   * 切换通知类型开关
   */
  toggleNotification(e) {
    const { type } = e.currentTarget.dataset;
    const { value } = e.detail;
    
    this.setData({
      [`settings.${type}`]: value
    });
    
    this.saveSettings();
    
    // 如果关闭了所有通知，给出提示
    if (!value && type === 'systemNotice') {
      wx.showModal({
        title: '提示',
        content: '关闭系统通知可能会错过重要信息，确定要关闭吗？',
        cancelText: '取消',
        confirmText: '确定',
        success: (res) => {
          if (!res.confirm) {
            // 用户取消，恢复开关状态
            this.setData({
              [`settings.${type}`]: true
            });
            this.saveSettings();
          }
        }
      });
    }
  },

  /**
   * 设置免打扰时间
   */
  setQuietTime(e) {
    const { type } = e.currentTarget.dataset;
    const { value } = e.detail;
    
    this.setData({
      [`timeSettings.${type}`]: value
    });
    
    this.saveSettings();
  },

  /**
   * 测试通知
   */
  testNotification() {
    wx.showModal({
      title: '测试通知',
      content: '这是一条测试通知，用于验证您的通知设置是否正常工作。',
      showCancel: false,
      confirmText: '我知道了',
      success: () => {
        wx.showToast({
          title: '测试通知已发送',
          icon: 'success'
        });
      }
    });
  },

  /**
   * 清空所有通知
   */
  clearAllNotifications() {
    wx.showModal({
      title: '确认清空',
      content: '确定要清空所有通知记录吗？此操作不可恢复。',
      confirmText: '清空',
      confirmColor: '#ff4757',
      success: (res) => {
        if (res.confirm) {
          // 实际项目中这里应该调用API清空通知
          wx.showToast({
            title: '通知已清空',
            icon: 'success'
          });
        }
      }
    });
  },

  /**
   * 重置设置
   */
  resetSettings() {
    wx.showModal({
      title: '重置设置',
      content: '确定要重置所有通知设置为默认值吗？',
      confirmText: '重置',
      confirmColor: '#ff4757',
      success: (res) => {
        if (res.confirm) {
          const defaultSettings = {
            systemNotice: true,
            orderUpdates: true,
            promotions: false,
            soundEnabled: true,
            vibrationEnabled: true,
            nightMode: false
          };
          
          const defaultTimeSettings = {
            startTime: '09:00',
            endTime: '21:00'
          };
          
          this.setData({
            settings: defaultSettings,
            timeSettings: defaultTimeSettings
          });
          
          this.saveSettings();
          
          wx.showToast({
            title: '设置已重置',
            icon: 'success'
          });
        }
      }
    });
  },

  /**
   * 跳转到系统设置
   */
  openSystemSettings() {
    wx.showModal({
      title: '系统通知设置',
      content: '需要在手机系统设置中开启通知权限，现在前往设置吗？',
      confirmText: '去设置',
      success: (res) => {
        if (res.confirm) {
          wx.openSetting({
            success: (settingRes) => {
              console.log('系统设置结果:', settingRes);
            },
            fail: (error) => {
              console.error('打开系统设置失败:', error);
              wx.showToast({
                title: '打开设置失败',
                icon: 'none'
              });
            }
          });
        }
      }
    });
  },

  /**
   * 页面分享
   */
  onShareAppMessage() {
    return {
      title: 'TMS通知设置',
      desc: '管理您的消息通知偏好',
      path: '/pages/message/notification-settings'
    };
  }
});
