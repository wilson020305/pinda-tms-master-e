// pages/address/address-edit.js

const app = getApp();
const request = require('../../utils/request');
const permission = require('../../utils/permission');

Page({
  data: {
    // 地址ID（编辑时使用）
    addressId: '',
    // 是否为编辑模式
    isEdit: false,
    // 表单数据
    formData: {
      contactName: '',
      contactPhone: '',
      provinceId: '',
      cityId: '',
      countyId: '',
      provinceName: '',
      cityName: '',
      countyName: '',
      detailAddress: '',
      fullAddress: '',
      type: 'sender', // sender 或 receiver
      isDefault: false,
      latitude: null,
      longitude: null
    },
    // 地址类型选项
    typeOptions: [
      { value: 'sender', text: '发货地址' },
      { value: 'receiver', text: '收货地址' }
    ],
    // 选中的类型索引和文本
    selectedTypeIndex: 0,
    selectedTypeText: '发货地址',
    // 页面状态
    isLoading: true,
    isSaving: false,
    // 表单验证状态
    formValidation: {
      contactName: { valid: true, error: '' },
      contactPhone: { valid: true, error: '' },
      provinceId: { valid: true, error: '' },
      cityId: { valid: true, error: '' },
      countyId: { valid: true, error: '' },
      detailAddress: { valid: true, error: '' }
    },
    // 地址选择器状态
    showAddressPicker: false
  },

  onLoad(options) {
    console.log('地址编辑页面加载', options);
    
    if (options.id) {
      // 编辑模式
      this.setData({
        addressId: options.id,
        isEdit: true
      });
      this.loadAddressDetail();
    } else {
      // 新增模式
      this.initNewAddress();
    }
  },

  onShow() {
    // 检查权限
    this.checkPermission();
  },

  /**
   * 初始化页面
   */
  initPage() {
    // 设置导航栏标题
    wx.setNavigationBarTitle({
      title: this.data.isEdit ? '编辑地址' : '新增地址'
    });
    
    this.setData({ isLoading: false });
  },

  /**
   * 检查页面访问权限
   */
  checkPermission() {
    permission.validateFeatureAccess('manage_address', 
      () => {
        console.log('有权限访问地址管理功能');
      },
      () => {
        wx.showToast({
          title: '权限不足',
          icon: 'none'
        });
        wx.navigateBack();
      }
    );
  },

  /**
   * 初始化新地址
   */
  initNewAddress() {
    const userInfo = app.globalData.userInfo;

    this.setData({
      'formData.contactName': userInfo?.nickName || '',
      'formData.contactPhone': userInfo?.phone || '',
      'formData.type': 'sender',
      selectedTypeIndex: 0,
      selectedTypeText: '发货地址'
    });

    this.initPage();
  },

  /**
   * 加载地址详情
   */
  async loadAddressDetail() {
    try {
      this.setData({ isLoading: true });
      
      // 尝试从后端获取
      const response = await request.get(`/api/address/detail/${this.data.addressId}`);
      
      if (response.success && response.body) {
        const addressData = response.body;
        this.updateFormDataAndType(addressData);
      } else {
        // 从本地存储获取
        this.loadAddressFromLocal();
      }
      
    } catch (error) {
      console.error('加载地址详情失败:', error);
      // 从本地存储获取
      this.loadAddressFromLocal();
    } finally {
      this.initPage();
    }
  },

  /**
   * 更新表单数据和类型选择
   */
  updateFormDataAndType(addressData) {
    const typeIndex = this.data.typeOptions.findIndex(option => option.value === addressData.type);
    const typeText = typeIndex >= 0 ? this.data.typeOptions[typeIndex].text : '发货地址';

    this.setData({
      formData: { ...addressData },
      selectedTypeIndex: Math.max(0, typeIndex),
      selectedTypeText: typeText
    });
  },

  /**
   * 从本地存储加载地址
   */
  loadAddressFromLocal() {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      const address = localAddresses.find(addr => addr.id === this.data.addressId);
      
      if (address) {
        this.updateFormDataAndType(address);
        console.log('从本地存储加载地址成功');
      } else {
        throw new Error('本地未找到地址信息');
      }
      
    } catch (error) {
      console.error('从本地加载地址失败:', error);
      wx.showToast({
        title: '地址信息不存在',
        icon: 'none'
      });
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
    }
  },

  /**
   * 表单输入事件处理
   */
  onInputChange(e) {
    const { field } = e.currentTarget.dataset;
    const { value } = e.detail;
    
    this.setData({
      [`formData.${field}`]: value
    });
    
    // 清除验证错误
    this.clearValidationError(field);
  },

  /**
   * 地址类型变更
   */
  onTypeChange(e) {
    const index = e.detail.value;
    const typeOption = this.data.typeOptions[index];

    this.setData({
      selectedTypeIndex: index,
      selectedTypeText: typeOption.text,
      'formData.type': typeOption.value
    });
  },

  /**
   * 默认地址开关变更
   */
  onDefaultChange(e) {
    this.setData({
      'formData.isDefault': e.detail.value
    });
  },

  /**
   * 选择地址
   */
  selectAddress() {
    this.setData({
      showAddressPicker: true
    });
  },

  /**
   * 地址选择器确认
   */
  onAddressConfirm(e) {
    const { address } = e.detail;
    
    this.setData({
      'formData.provinceId': address.provinceId,
      'formData.cityId': address.cityId,
      'formData.countyId': address.countyId,
      'formData.provinceName': address.provinceName,
      'formData.cityName': address.cityName,
      'formData.countyName': address.countyName,
      'formData.fullAddress': address.fullAddress,
      'formData.latitude': address.latitude,
      'formData.longitude': address.longitude,
      showAddressPicker: false
    });
  },

  /**
   * 地址选择器取消
   */
  onAddressCancel() {
    this.setData({
      showAddressPicker: false
    });
  },

  /**
   * 清除验证错误
   */
  clearValidationError(field) {
    this.setData({
      [`formValidation.${field}.valid`]: true,
      [`formValidation.${field}.error`]: ''
    });
  },

  /**
   * 验证表单
   */
  validateForm() {
    let isValid = true;
    const validation = { ...this.data.formValidation };
    
    // 验证联系人姓名
    if (!this.data.formData.contactName.trim()) {
      validation.contactName = { valid: false, error: '联系人姓名不能为空' };
      isValid = false;
    }
    
    // 验证联系电话
    if (!this.data.formData.contactPhone.trim()) {
      validation.contactPhone = { valid: false, error: '联系电话不能为空' };
      isValid = false;
    } else if (!/^1[3-9]\d{9}$/.test(this.data.formData.contactPhone)) {
      validation.contactPhone = { valid: false, error: '联系电话格式不正确' };
      isValid = false;
    }
    
    // 验证省市区
    if (!this.data.formData.provinceId || !this.data.formData.cityId || !this.data.formData.countyId) {
      validation.provinceId = { valid: false, error: '请选择完整的省市区' };
      isValid = false;
    }
    
    // 验证详细地址
    if (!this.data.formData.detailAddress.trim()) {
      validation.detailAddress = { valid: false, error: '详细地址不能为空' };
      isValid = false;
    }
    
    this.setData({ formValidation: validation });
    return isValid;
  },

  /**
   * 保存地址
   */
  async saveAddress() {
    if (this.data.isSaving) return;
    
    // 验证表单
    if (!this.validateForm()) {
      wx.showToast({
        title: '请完善地址信息',
        icon: 'none'
      });
      return;
    }
    
    try {
      this.setData({ isSaving: true });
      
      // 构建地址数据
      const addressData = this.buildAddressData();
      
      if (this.data.isEdit) {
        // 更新地址
        await this.updateAddress(addressData);
      } else {
        // 新增地址
        await this.createAddress(addressData);
      }
      
      wx.showToast({
        title: this.data.isEdit ? '更新成功' : '添加成功',
        icon: 'success'
      });
      
      // 返回上一页
      setTimeout(() => {
        wx.navigateBack();
      }, 1500);
      
    } catch (error) {
      console.error('保存地址失败:', error);
      wx.showToast({
        title: '保存失败',
        icon: 'none'
      });
    } finally {
      this.setData({ isSaving: false });
    }
  },

  /**
   * 构建地址数据
   */
  buildAddressData() {
    const { formData } = this.data;
    
    return {
      contactName: formData.contactName.trim(),
      contactPhone: formData.contactPhone.trim(),
      provinceId: formData.provinceId,
      cityId: formData.cityId,
      countyId: formData.countyId,
      provinceName: formData.provinceName,
      cityName: formData.cityName,
      countyName: formData.countyName,
      detailAddress: formData.detailAddress.trim(),
      fullAddress: formData.fullAddress,
      type: formData.type,
      isDefault: formData.isDefault,
      latitude: formData.latitude,
      longitude: formData.longitude,
      userId: app.globalData.userInfo?.userId
    };
  },

  /**
   * 创建新地址
   */
  async createAddress(addressData) {
    try {
      // 尝试保存到后端
      const response = await request.post('/api/address/create', addressData);
      
      if (response.success && response.body) {
        console.log('地址创建成功');
        // 生成本地ID
        addressData.id = response.body.id || Date.now().toString();
      } else {
        // 生成本地ID
        addressData.id = Date.now().toString();
      }
      
    } catch (error) {
      console.error('后端创建地址失败:', error);
      // 生成本地ID
      addressData.id = Date.now().toString();
    }
    
    // 保存到本地存储
    this.saveAddressToLocal(addressData);
  },

  /**
   * 更新地址
   */
  async updateAddress(addressData) {
    try {
      // 尝试更新到后端
      const response = await request.put(`/api/address/${this.data.addressId}`, addressData);
      
      if (response.success) {
        console.log('地址更新成功');
      }
      
    } catch (error) {
      console.error('后端更新地址失败:', error);
    }
    
    // 更新本地存储
    addressData.id = this.data.addressId;
    this.updateAddressInLocal(addressData);
  },

  /**
   * 保存地址到本地存储
   */
  saveAddressToLocal(addressData) {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      
      // 如果是默认地址，先取消同类型的其他默认地址
      if (addressData.isDefault) {
        localAddresses.forEach(addr => {
          if (addr.type === addressData.type) {
            addr.isDefault = false;
          }
        });
      }
      
      // 添加新地址
      localAddresses.push(addressData);
      
      wx.setStorageSync('localAddresses', localAddresses);
      
      console.log('地址已保存到本地存储');
      
    } catch (error) {
      console.error('保存地址到本地存储失败:', error);
    }
  },

  /**
   * 在本地存储中更新地址
   */
  updateAddressInLocal(addressData) {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      const addressIndex = localAddresses.findIndex(addr => addr.id === addressData.id);
      
      if (addressIndex !== -1) {
        // 如果是默认地址，先取消同类型的其他默认地址
        if (addressData.isDefault) {
          localAddresses.forEach(addr => {
            if (addr.type === addressData.type && addr.id !== addressData.id) {
              addr.isDefault = false;
            }
          });
        }
        
        // 更新地址
        localAddresses[addressIndex] = addressData;
        
        wx.setStorageSync('localAddresses', localAddresses);
        
        console.log('本地存储地址更新成功');
      }
      
    } catch (error) {
      console.error('本地存储地址更新失败:', error);
    }
  },

  /**
   * 删除地址
   */
  deleteAddress() {
    if (!this.data.isEdit) return;
    
    wx.showModal({
      title: '确认删除',
      content: '确定要删除这个地址吗？',
      success: async (res) => {
        if (res.confirm) {
          await this.performDeleteAddress();
        }
      }
    });
  },

  /**
   * 执行删除地址
   */
  async performDeleteAddress() {
    try {
      // 尝试从后端删除
      const response = await request.delete(`/api/address/${this.data.addressId}`);
      
      if (response.success) {
        console.log('地址删除成功');
      }
      
    } catch (error) {
      console.error('后端删除地址失败:', error);
    }
    
    // 从本地存储删除
    this.deleteAddressFromLocal();
    
    wx.showToast({
      title: '删除成功',
      icon: 'success'
    });
    
    // 返回上一页
    setTimeout(() => {
      wx.navigateBack();
    }, 1500);
  },

  /**
   * 从本地存储删除地址
   */
  deleteAddressFromLocal() {
    try {
      const localAddresses = wx.getStorageSync('localAddresses') || [];
      const updatedAddresses = localAddresses.filter(addr => addr.id !== this.data.addressId);
      wx.setStorageSync('localAddresses', updatedAddresses);
      
      console.log('从本地存储删除地址成功');
      
    } catch (error) {
      console.error('从本地存储删除地址失败:', error);
    }
  },

  /**
   * 返回上一页
   */
  goBack() {
    wx.navigateBack();
  }
});
