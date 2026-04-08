// components/cargo-detail-popup/cargo-detail-popup.js

Component({
  properties: {
    show: {
      type: Boolean,
      value: false
    },
    cargo: {
      type: Object,
      value: {}
    },
    cargoTypes: {
      type: Array,
      value: []
    }
  },

  data: {
    formData: {
      name: '',
      type: 'normal',
      weight: '',
      volume: '',
      quantity: 1,
      length: '',
      width: '',
      height: '',
      value: '',
      specialRequirements: '',
      description: ''
    },
    
    selectedTypeIndex: 0
  },

  observers: {
    'cargo': function(cargo) {
      if (cargo && Object.keys(cargo).length > 0) {
        this.setData({
          formData: { ...cargo },
          selectedTypeIndex: this.getTypeIndex(cargo.type)
        });
      }
    }
  },

  methods: {
    /**
     * 获取货物类型索引
     */
    getTypeIndex(type) {
      const index = this.data.cargoTypes.findIndex(item => item.value === type);
      return index >= 0 ? index : 0;
    },

    /**
     * 输入事件处理
     */
    onInput(e) {
      const field = e.currentTarget.dataset.field;
      const value = e.detail.value;
      
      this.setData({
        [`formData.${field}`]: value
      });
      
      // 如果是尺寸变化，自动计算体积
      if (['length', 'width', 'height'].includes(field)) {
        this.calculateVolume();
      }
    },

    /**
     * 货物类型选择
     */
    onTypeChange(e) {
      const index = e.detail.value;
      const selectedType = this.data.cargoTypes[index];
      
      this.setData({
        selectedTypeIndex: index,
        'formData.type': selectedType.value
      });
    },

    /**
     * 计算体积
     */
    calculateVolume() {
      const { length, width, height } = this.data.formData;
      const l = parseFloat(length) || 0;
      const w = parseFloat(width) || 0;
      const h = parseFloat(height) || 0;
      
      if (l > 0 && w > 0 && h > 0) {
        const volume = (l * w * h / 1000000).toFixed(3); // 转换为立方米
        this.setData({
          'formData.volume': volume
        });
      }
    },

    /**
     * 验证表单
     */
    validateForm() {
      const { formData } = this.data;
      
      if (!formData.name.trim()) {
        wx.showToast({
          title: '请输入货物名称',
          icon: 'none'
        });
        return false;
      }
      
      if (!formData.weight || parseFloat(formData.weight) <= 0) {
        wx.showToast({
          title: '请输入正确的重量',
          icon: 'none'
        });
        return false;
      }
      
      if (!formData.quantity || parseInt(formData.quantity) <= 0) {
        wx.showToast({
          title: '请输入正确的数量',
          icon: 'none'
        });
        return false;
      }
      
      return true;
    },

    /**
     * 保存货物信息
     */
    save() {
      if (!this.validateForm()) {
        return;
      }
      
      this.triggerEvent('save', {
        cargo: this.data.formData
      });
    },

    /**
     * 取消编辑
     */
    cancel() {
      this.triggerEvent('cancel');
    },

    /**
     * 阻止冒泡
     */
    stopPropagation() {
      // 阻止事件冒泡
    }
  }
});
