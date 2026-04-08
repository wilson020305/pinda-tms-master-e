// pages/order/create-order.js

const app = getApp();

Page({
  data: {
    currentStep: 1,
    senderInfo: { name: '', phone: '', address: '', detailAddress: '' },
    receiverInfo: { name: '', phone: '', address: '', detailAddress: '' },
    cargoList: [{ name: '', typeIndex: 0, weight: '', volume: '', quantity: 1, value: '', description: '' }],
    totalQuantity: 0,
    totalWeight: 0,
    totalVolume: 0,
    totalValue: 0,
    shippingFee: 0,
    totalPrice: 0,
    submitting: false,
    cargoTypes: ['普通货物', '易碎品', '液体', '粉末', '危险品', '贵重物品'],
    valueAddedServices: [
      { id: 1, name: '货物保险', description: '为货物提供保险保障', price: 20, selected: false },
      { id: 2, name: '包装服务', description: '专业包装保护货物', price: 15, selected: false },
      { id: 3, name: '加急配送', description: '优先配送，更快到达', price: 50, selected: false },
      { id: 4, name: '代收货款', description: '代为收取货款', price: 10, selected: false }
    ],
    selectedServices: [],
    commonSenderAddresses: [
      { id: 1, name: '张三', phone: '138****1234', address: '北京市朝阳区建国路1号' },
      { id: 2, name: '李四', phone: '139****5678', address: '上海市浦东新区陆家嘴1号' }
    ],
    commonReceiverAddresses: [
      { id: 1, name: '王五', phone: '136****9012', address: '广州市天河区珠江新城1号' },
      { id: 2, name: '赵六', phone: '137****3456', address: '深圳市南山区科技园1号' }
    ],
    orderRemark: ''
  },

  onLoad() {
    this.calculateCargoSummary();
  },

  nextStep() {
    if (this.validateCurrentStep()) {
      if (this.data.currentStep < 4) {
        this.setData({ currentStep: this.data.currentStep + 1 });
        if (this.data.currentStep === 4) this.calculatePrice();
      }
    }
  },

  prevStep() {
    if (this.data.currentStep > 1) {
      this.setData({ currentStep: this.data.currentStep - 1 });
    }
  },

  validateCurrentStep() {
    const { currentStep, senderInfo, receiverInfo, cargoList } = this.data;
    switch (currentStep) {
      case 1:
        if (!senderInfo.name || !senderInfo.phone || !senderInfo.address) {
          wx.showToast({ title: '请完善发货人信息', icon: 'none' });
          return false;
        }
        break;
      case 2:
        if (!receiverInfo.name || !receiverInfo.phone || !receiverInfo.address) {
          wx.showToast({ title: '请完善收货人信息', icon: 'none' });
          return false;
        }
        break;
      case 3:
        for (let i = 0; i < cargoList.length; i++) {
          if (!cargoList[i].name || !cargoList[i].weight) {
            wx.showToast({ title: `请完善货物${i + 1}的信息`, icon: 'none' });
            return false;
          }
        }
        break;
    }
    return true;
  },

  onSenderNameChange(e) { this.setData({ 'senderInfo.name': e.detail.value }); },
  onSenderPhoneChange(e) { this.setData({ 'senderInfo.phone': e.detail.value }); },
  onSenderDetailAddressChange(e) { this.setData({ 'senderInfo.detailAddress': e.detail.value }); },
  onReceiverNameChange(e) { this.setData({ 'receiverInfo.name': e.detail.value }); },
  onReceiverPhoneChange(e) { this.setData({ 'receiverInfo.phone': e.detail.value }); },
  onReceiverDetailAddressChange(e) { this.setData({ 'receiverInfo.detailAddress': e.detail.value }); },

  chooseSenderAddress() { wx.showToast({ title: '地址选择功能开发中', icon: 'none' }); },
  chooseReceiverAddress() { wx.showToast({ title: '地址选择功能开发中', icon: 'none' }); },

  selectSenderAddress(e) {
    const address = e.currentTarget.dataset.address;
    this.setData({
      'senderInfo.name': address.name,
      'senderInfo.phone': address.phone,
      'senderInfo.address': address.address
    });
  },

  selectReceiverAddress(e) {
    const address = e.currentTarget.dataset.address;
    this.setData({
      'receiverInfo.name': address.name,
      'receiverInfo.phone': address.phone,
      'receiverInfo.address': address.address
    });
  },

  addCargo() {
    const newCargo = { name: '', typeIndex: 0, weight: '', volume: '', quantity: 1, value: '', description: '' };
    this.setData({ cargoList: [...this.data.cargoList, newCargo] });
  },

  removeCargo(e) {
    const index = e.currentTarget.dataset.index;
    const cargoList = this.data.cargoList;
    if (cargoList.length > 1) {
      cargoList.splice(index, 1);
      this.setData({ cargoList: cargoList });
      this.calculateCargoSummary();
    }
  },

  onCargoNameChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].name`]: e.detail.value });
  },

  onCargoTypeChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].typeIndex`]: e.detail.value });
  },

  onCargoWeightChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].weight`]: e.detail.value });
    this.calculateCargoSummary();
  },

  onCargoVolumeChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].volume`]: e.detail.value });
    this.calculateCargoSummary();
  },

  onCargoQuantityChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].quantity`]: e.detail.value });
    this.calculateCargoSummary();
  },

  onCargoValueChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].value`]: e.detail.value });
    this.calculateCargoSummary();
  },

  onCargoDescriptionChange(e) {
    const index = e.currentTarget.dataset.index;
    this.setData({ [`cargoList[${index}].description`]: e.detail.value });
  },

  calculateCargoSummary() {
    const { cargoList } = this.data;
    let totalQuantity = 0, totalWeight = 0, totalVolume = 0, totalValue = 0;
    cargoList.forEach(cargo => {
      totalQuantity += parseInt(cargo.quantity) || 0;
      totalWeight += parseFloat(cargo.weight) || 0;
      totalVolume += parseFloat(cargo.volume) || 0;
      totalValue += parseFloat(cargo.value) || 0;
    });
    this.setData({
      totalQuantity,
      totalWeight: totalWeight.toFixed(2),
      totalVolume: totalVolume.toFixed(2),
      totalValue: totalValue.toFixed(2)
    });
  },

  toggleService(e) {
    const service = e.currentTarget.dataset.service;
    const services = this.data.valueAddedServices;
    const selectedServices = this.data.selectedServices;
    const index = services.findIndex(s => s.id === service.id);
    services[index].selected = !services[index].selected;
    const selectedIndex = selectedServices.findIndex(s => s.id === service.id);
    if (services[index].selected) {
      if (selectedIndex === -1) selectedServices.push(service);
    } else {
      if (selectedIndex !== -1) selectedServices.splice(selectedIndex, 1);
    }
    this.setData({ valueAddedServices: services, selectedServices: selectedServices });
    this.calculatePrice();
  },

  calculatePrice() {
    const { totalWeight, totalVolume, selectedServices } = this.data;
    let basePrice = 50;
    let weightPrice = parseFloat(totalWeight) * 2;
    let volumePrice = parseFloat(totalVolume) * 100;
    let shippingFee = basePrice + Math.max(weightPrice, volumePrice);
    let servicesFee = selectedServices.reduce((total, service) => total + service.price, 0);
    let totalPrice = shippingFee + servicesFee;
    this.setData({
      shippingFee: shippingFee.toFixed(2),
      totalPrice: totalPrice.toFixed(2)
    });
  },

  onOrderRemarkChange(e) {
    this.setData({ orderRemark: e.detail.value });
  },

  async submitOrder() {
    if (this.data.submitting) return;
    this.setData({ submitting: true });
    try {
      const orderData = {
        sender: this.data.senderInfo,
        receiver: this.data.receiverInfo,
        cargoList: this.data.cargoList,
        totalQuantity: this.data.totalQuantity,
        totalWeight: this.data.totalWeight,
        totalVolume: this.data.totalVolume,
        totalValue: this.data.totalValue,
        shippingFee: this.data.shippingFee,
        selectedServices: this.data.selectedServices,
        totalPrice: this.data.totalPrice,
        remark: this.data.orderRemark
      };
      console.log('提交订单数据:', orderData);
      await new Promise(resolve => setTimeout(resolve, 2000));
      wx.showToast({ title: '订单创建成功', icon: 'success' });
      setTimeout(() => { wx.navigateBack(); }, 1500);
    } catch (error) {
      console.error('创建订单失败:', error);
      wx.showToast({ title: '创建订单失败', icon: 'none' });
    } finally {
      this.setData({ submitting: false });
    }
  }
});
