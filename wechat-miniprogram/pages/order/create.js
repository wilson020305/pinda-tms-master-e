// pages/order/create.js
const app = getApp();

Page({
  data: {
    // 发货人信息
    senderName: '',
    senderPhone: '',
    senderAddress: '',
    
    // 收货人信息
    receiverName: '',
    receiverPhone: '',
    receiverAddress: '',
    
    // 货物信息
    cargoList: [
      { name: '', weight: '', volume: '', quantity: 1 }
    ],
    cargoTypes: [],
    
    // 价格信息
    totalPrice: 0,
    priceCalculated: false,
    
    // 表单状态
    currentStep: 1, // 1:发货人 2:收货人 3:货物 4:确认
    isSubmitting: false
  },

  onLoad() {
    // 检查登录状态
    if (!app.globalData.isLogin) {
      wx.reLaunch({ url: '/pages/login/login' });
      return;
    }
    
    this.setData({
      cargoTypes: app.globalData.cargoTypes
    });
  },

  // 输入发货人姓名
  onSenderNameInput(e) {
    this.setData({ senderName: e.detail.value });
  },

  // 输入发货人电话
  onSenderPhoneInput(e) {
    this.setData({ senderPhone: e.detail.value });
  },

  // 输入发货人地址
  onSenderAddressInput(e) {
    this.setData({ senderAddress: e.detail.value });
  },

  // 输入收货人姓名
  onReceiverNameInput(e) {
    this.setData({ receiverName: e.detail.value });
  },

  // 输入收货人电话
  onReceiverPhoneInput(e) {
    this.setData({ receiverPhone: e.detail.value });
  },

  // 输入收货人地址
  onReceiverAddressInput(e) {
    this.setData({ receiverAddress: e.detail.value });
  },

  // 货物名称输入
  onCargoNameInput(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    cargoList[index].name = e.detail.value;
    this.setData({ cargoList });
  },

  // 货物重量输入
  onCargoWeightInput(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    cargoList[index].weight = parseFloat(e.detail.value) || 0;
    this.setData({ cargoList });
  },

  // 货物体积输入
  onCargoVolumeInput(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    cargoList[index].volume = parseFloat(e.detail.value) || 0;
    this.setData({ cargoList });
  },

  // 货物数量输入
  onCargoQuantityInput(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    cargoList[index].quantity = parseInt(e.detail.value) || 1;
    this.setData({ cargoList });
  },

  // 添加货物
  addCargo() {
    const cargoList = this.data.cargoList;
    cargoList.push({ name: '', weight: '', volume: '', quantity: 1 });
    this.setData({ cargoList });
  },

  // 删除货物
  removeCargo(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    if (cargoList.length > 1) {
      cargoList.splice(index, 1);
      this.setData({ cargoList });
    }
  },

  // 下一步
  nextStep() {
    const { currentStep } = this.data;
    
    if (currentStep === 1) {
      // 验证发货人信息
      if (!this.validateSender()) return;
      this.setData({ currentStep: 2 });
    } else if (currentStep === 2) {
      // 验证收货人信息
      if (!this.validateReceiver()) return;
      this.setData({ currentStep: 3 });
    } else if (currentStep === 3) {
      // 验证货物信息并计算价格
      if (!this.validateCargo()) return;
      this.calculatePrice();
    }
  },

  // 上一步
  prevStep() {
    const { currentStep } = this.data;
    if (currentStep > 1) {
      this.setData({ currentStep: currentStep - 1 });
    }
  },

  // 验证发货人信息
  validateSender() {
    const { senderName, senderPhone, senderAddress } = this.data;
    if (!senderName) {
      wx.showToast({ title: '请输入发货人姓名', icon: 'none' });
      return false;
    }
    if (!senderPhone) {
      wx.showToast({ title: '请输入发货人电话', icon: 'none' });
      return false;
    }
    if (!senderAddress) {
      wx.showToast({ title: '请输入发货人地址', icon: 'none' });
      return false;
    }
    return true;
  },

  // 验证收货人信息
  validateReceiver() {
    const { receiverName, receiverPhone, receiverAddress } = this.data;
    if (!receiverName) {
      wx.showToast({ title: '请输入收货人姓名', icon: 'none' });
      return false;
    }
    if (!receiverPhone) {
      wx.showToast({ title: '请输入收货人电话', icon: 'none' });
      return false;
    }
    if (!receiverAddress) {
      wx.showToast({ title: '请输入收货人地址', icon: 'none' });
      return false;
    }
    return true;
  },

  // 验证货物信息
  validateCargo() {
    const { cargoList } = this.data;
    for (let i = 0; i < cargoList.length; i++) {
      const cargo = cargoList[i];
      if (!cargo.name || !cargo.weight || !cargo.volume) {
        wx.showToast({ title: `请完善第${i + 1}个货物信息`, icon: 'none' });
        return false;
      }
    }
    return true;
  },

  // 计算价格
  async calculatePrice() {
    try {
      const orderApiService = require('../../services/orderApiService');

      // 构建价格计算参数
      const params = {
        cargoList: this.data.cargoList,
        senderAddress: this.data.senderAddress,
        receiverAddress: this.data.receiverAddress
      };

      const result = await orderApiService.calculatePrice(params);

      // 兼容多种返回格式：{totalPrice} 或 {success,data:{totalPrice}} 或 直接 {amount}
      let total = null;
      if (result) {
        if (typeof result.totalPrice !== 'undefined') {
          total = parseFloat(result.totalPrice);
        } else if (result.data) {
          total = parseFloat(result.data.totalPrice || result.data.amount || result.data.totalAmount || 0);
        } else if (typeof result.amount !== 'undefined' || typeof result.totalAmount !== 'undefined') {
          total = parseFloat(result.amount || result.totalAmount || 0);
        }
      }

      if (!isNaN(total) && total >= 0) {
        this.setData({
          totalPrice: total,
          priceCalculated: true,
          currentStep: 4
        });
      } else {
        throw new Error('价格计算结果无效');
      }
    } catch (error) {
      console.error('价格计算失败:', error);

      // 降级到模拟计算（注意 await）
      try {
        const fallback = await app.calculatePrice(this.data.cargoList, this.data.senderAddress, this.data.receiverAddress);
        if (fallback && fallback.success && fallback.data && typeof fallback.data.totalPrice !== 'undefined') {
          this.setData({
            totalPrice: fallback.data.totalPrice,
            priceCalculated: true,
            currentStep: 4
          });
          return;
        }
      } catch (e) {
        console.warn('降级计算失败:', e);
      }

      wx.showToast({ title: '价格计算失败', icon: 'none' });
    }
  },

  // 提交订单
  async submitOrder() {
    if (this.data.isSubmitting) return;

    this.setData({ isSubmitting: true });

    try {
      const orderApiService = require('../../services/orderApiService');

      // 构建订单数据
      const orderData = {
        memberId: app.globalData.userInfo.id,
        senderName: this.data.senderName,
        senderPhone: this.data.senderPhone,
        senderAddress: this.data.senderAddress,
        receiverName: this.data.receiverName,
        receiverPhone: this.data.receiverPhone,
        receiverAddress: this.data.receiverAddress,
        cargoList: this.data.cargoList,
        totalAmount: this.data.totalPrice,
        orderType: 2, // 城际订单
        pickupType: 1, // 上门取件
        paymentMethod: 1 // 寄付
      };

      console.log('提交订单数据:', orderData);

      const result = await orderApiService.createOrder(orderData);

      if (result && result.id) {
        wx.showToast({ title: '订单创建成功', icon: 'success' });
        setTimeout(() => {
          wx.navigateBack();
        }, 1500);
      } else {
        throw new Error('订单创建失败');
      }
    } catch (error) {
      console.error('订单创建失败:', error);

      // 降级到模拟创建
      try {
        const orderData = {
          userId: app.globalData.userInfo.id,
          senderName: this.data.senderName,
          senderPhone: this.data.senderPhone,
          senderAddress: this.data.senderAddress,
          receiverName: this.data.receiverName,
          receiverPhone: this.data.receiverPhone,
          receiverAddress: this.data.receiverAddress,
          cargoList: this.data.cargoList,
          totalPrice: this.data.totalPrice
        };

        const result = app.createOrder(orderData);

        if (result.success) {
          wx.showToast({ title: '订单创建成功', icon: 'success' });
          setTimeout(() => {
            wx.navigateBack();
          }, 1500);
        } else {
          wx.showToast({ title: '创建失败', icon: 'none' });
        }
      } catch (fallbackError) {
        console.error('模拟订单创建也失败:', fallbackError);
        wx.showToast({ title: '订单创建失败', icon: 'none' });
      }
    }

    this.setData({ isSubmitting: false });
  }
});
