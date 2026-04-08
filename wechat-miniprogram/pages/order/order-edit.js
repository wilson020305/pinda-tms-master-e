// pages/order/order-edit.js
const app = getApp();
const request = require('../../utils/request');
const permission = require('../../utils/permission');

Page({
  data: {
    orderId: '',
    orderInfo: null,
    isLoading: true,
    isSaving: false,
    formData: {
      senderAddress: { contactName: '', contactPhone: '', detailAddress: '' },
      receiverAddress: { contactName: '', contactPhone: '', detailAddress: '' },
      cargo: { name: '', type: 'general', weight: '', quantity: '' },
      orderType: 'normal',
      pickupType: 'self',
      paymentMethod: 'prepaid'
    },
    userRole: ''
  },

  onLoad(options) {
    if (options.id) {
      this.setData({ orderId: options.id });
      this.initPage();
    }
  },

  initPage() {
    this.checkPermission();
    this.loadOrderDetail();
  },

  checkPermission() {
    if (!permission.checkPageAccess('order-edit')) {
      wx.showToast({ title: '无权限编辑订单', icon: 'none' });
      setTimeout(() => wx.navigateBack(), 1500);
    }
  },

  async loadOrderDetail() {
    try {
      const response = await request.get(`/api/order/detail/${this.data.orderId}`);
      if (response.success) {
        this.setData({ orderInfo: response.body });
        this.fillFormData(response.body);
      }
    } catch (error) {
      console.error('加载订单详情失败:', error);
    } finally {
      this.setData({ isLoading: false });
    }
  },

  fillFormData(orderInfo) {
    const formData = {
      senderAddress: orderInfo.senderAddress || {},
      receiverAddress: orderInfo.receiverAddress || {},
      cargo: orderInfo.cargo || {},
      orderType: orderInfo.orderType || 'normal',
      pickupType: orderInfo.pickupType || 'self',
      paymentMethod: orderInfo.paymentMethod || 'prepaid'
    };
    this.setData({ formData });
  },

  onInputChange(e) {
    const { field, subField } = e.currentTarget.dataset;
    const { value } = e.detail;
    
    if (subField) {
      this.setData({ [`formData.${field}.${subField}`]: value });
    } else {
      this.setData({ [`formData.${field}`]: value });
    }
  },

  async saveOrder() {
    if (this.data.isSaving) return;
    
    try {
      this.setData({ isSaving: true });
      const response = await request.put(`/api/order/update/${this.data.orderId}`, this.data.formData);
      
      if (response.success) {
        wx.showToast({ title: '订单更新成功', icon: 'success' });
        setTimeout(() => wx.navigateBack(), 1500);
      }
    } catch (error) {
      wx.showToast({ title: '订单更新失败', icon: 'none' });
    } finally {
      this.setData({ isSaving: false });
    }
  },

  goBack() {
    wx.navigateBack();
  }
});
