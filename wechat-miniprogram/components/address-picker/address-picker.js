// components/address-picker/address-picker.js

Component({
  properties: {
    // 是否显示地址选择器
    show: {
      type: Boolean,
      value: false
    },
    // 当前选中的地址
    selectedAddress: {
      type: Object,
      value: null
    },
    // 地址类型：sender-发货地址，receiver-收货地址
    addressType: {
      type: String,
      value: 'sender'
    }
  },

      data: {
        // 省份列表
        provinces: [],
        // 城市列表
        cities: [],
        // 区县列表
        counties: [],
        // 当前选中的省份
        selectedProvince: null,
        // 当前选中的城市
        selectedCity: null,
        // 当前选中的区县
        selectedCounty: null,
        // 省份索引
        provinceIndex: 0,
        // 城市索引
        selectedCityIndex: 0,
        // 区县索引
        selectedCountyIndex: 0,
        // 当前选中的省份名称
        selectedProvinceName: '',
        // 当前选中的城市名称
        selectedCityName: '',
        // 当前选中的区县名称
        selectedCountyName: '',
    // 详细地址
    detailAddress: '',
    // 联系人姓名
    contactName: '',
    // 联系电话
    contactPhone: '',
    // 是否设为默认地址
    isDefault: false,
    // 加载状态
    isLoading: false
  },

  lifetimes: {
    attached() {
      this.loadProvinces();
      this.initFormData();
    }
  },

  methods: {
    /**
     * 初始化表单数据
     */
    initFormData() {
      if (this.data.selectedAddress) {
        const address = this.data.selectedAddress;
        this.setData({
          selectedProvince: address.provinceId,
          selectedCity: address.cityId,
          selectedCounty: address.countyId,
          detailAddress: address.detailAddress || '',
          contactName: address.contactName || '',
          contactPhone: address.contactPhone || '',
          isDefault: address.isDefault || false
        });
        
        // 加载城市和区县数据
        if (address.provinceId) {
          this.loadCities(address.provinceId);
        }
        if (address.cityId) {
          this.loadCounties(address.cityId);
        }
      }
    },

    /**
     * 加载省份列表
     */
    async loadProvinces() {
      try {
        this.setData({ isLoading: true });
        
        // 这里应该调用真实的API，暂时使用模拟数据
        const provinces = [
          { id: '110000', name: '北京市' },
          { id: '120000', name: '天津市' },
          { id: '130000', name: '河北省' },
          { id: '140000', name: '山西省' },
          { id: '150000', name: '内蒙古自治区' },
          { id: '210000', name: '辽宁省' },
          { id: '220000', name: '吉林省' },
          { id: '230000', name: '黑龙江省' },
          { id: '310000', name: '上海市' },
          { id: '320000', name: '江苏省' },
          { id: '330000', name: '浙江省' },
          { id: '340000', name: '安徽省' },
          { id: '350000', name: '福建省' },
          { id: '360000', name: '江西省' },
          { id: '370000', name: '山东省' },
          { id: '410000', name: '河南省' },
          { id: '420000', name: '湖北省' },
          { id: '430000', name: '湖南省' },
          { id: '440000', name: '广东省' },
          { id: '450000', name: '广西壮族自治区' },
          { id: '460000', name: '海南省' },
          { id: '500000', name: '重庆市' },
          { id: '510000', name: '四川省' },
          { id: '520000', name: '贵州省' },
          { id: '530000', name: '云南省' },
          { id: '540000', name: '西藏自治区' },
          { id: '610000', name: '陕西省' },
          { id: '620000', name: '甘肃省' },
          { id: '630000', name: '青海省' },
          { id: '640000', name: '宁夏回族自治区' },
          { id: '650000', name: '新疆维吾尔自治区' }
        ];
        
        this.setData({ provinces });
        
      } catch (error) {
        console.error('加载省份失败:', error);
        wx.showToast({
          title: '加载省份失败',
          icon: 'none'
        });
      } finally {
        this.setData({ isLoading: false });
      }
    },

    /**
     * 加载城市列表
     */
    async loadCities(provinceId) {
      try {
        this.setData({ isLoading: true });
        
        // 这里应该调用真实的API，暂时使用模拟数据
        const cities = [
          { id: '110100', name: '北京市', provinceId: '110000' },
          { id: '120100', name: '天津市', provinceId: '120000' },
          { id: '130100', name: '石家庄市', provinceId: '130000' },
          { id: '130200', name: '唐山市', provinceId: '130000' },
          { id: '130300', name: '秦皇岛市', provinceId: '130000' },
          { id: '140100', name: '太原市', provinceId: '140000' },
          { id: '140200', name: '大同市', provinceId: '140000' },
          { id: '150100', name: '呼和浩特市', provinceId: '150000' },
          { id: '150200', name: '包头市', provinceId: '150000' },
          { id: '210100', name: '沈阳市', provinceId: '210000' },
          { id: '210200', name: '大连市', provinceId: '210000' },
          { id: '220100', name: '长春市', provinceId: '220000' },
          { id: '220200', name: '吉林市', provinceId: '220000' },
          { id: '230100', name: '哈尔滨市', provinceId: '230000' },
          { id: '230200', name: '齐齐哈尔市', provinceId: '230000' },
          { id: '310100', name: '上海市', provinceId: '310000' },
          { id: '320100', name: '南京市', provinceId: '320000' },
          { id: '320200', name: '无锡市', provinceId: '320000' },
          { id: '320300', name: '徐州市', provinceId: '320000' },
          { id: '330100', name: '杭州市', provinceId: '330000' },
          { id: '330200', name: '宁波市', provinceId: '330000' },
          { id: '330300', name: '温州市', provinceId: '330000' },
          { id: '340100', name: '合肥市', provinceId: '340000' },
          { id: '340200', name: '芜湖市', provinceId: '340000' },
          { id: '350100', name: '福州市', provinceId: '350000' },
          { id: '350200', name: '厦门市', provinceId: '350000' },
          { id: '360100', name: '南昌市', provinceId: '360000' },
          { id: '360200', name: '景德镇市', provinceId: '360000' },
          { id: '370100', name: '济南市', provinceId: '370000' },
          { id: '370200', name: '青岛市', provinceId: '370000' },
          { id: '410100', name: '郑州市', provinceId: '410000' },
          { id: '410200', name: '开封市', provinceId: '410000' },
          { id: '420100', name: '武汉市', provinceId: '420000' },
          { id: '420200', name: '黄石市', provinceId: '420000' },
          { id: '430100', name: '长沙市', provinceId: '430000' },
          { id: '430200', name: '株洲市', provinceId: '430000' },
          { id: '440100', name: '广州市', provinceId: '440000' },
          { id: '440200', name: '韶关市', provinceId: '440000' },
          { id: '440300', name: '深圳市', provinceId: '440000' },
          { id: '450100', name: '南宁市', provinceId: '450000' },
          { id: '450200', name: '柳州市', provinceId: '450000' },
          { id: '460100', name: '海口市', provinceId: '460000' },
          { id: '460200', name: '三亚市', provinceId: '460000' },
          { id: '500100', name: '重庆市', provinceId: '500000' },
          { id: '510100', name: '成都市', provinceId: '510000' },
          { id: '510200', name: '自贡市', provinceId: '510000' },
          { id: '520100', name: '贵阳市', provinceId: '520000' },
          { id: '520200', name: '六盘水市', provinceId: '520000' },
          { id: '530100', name: '昆明市', provinceId: '530000' },
          { id: '530200', name: '曲靖市', provinceId: '530000' },
          { id: '540100', name: '拉萨市', provinceId: '540000' },
          { id: '540200', name: '日喀则市', provinceId: '540000' },
          { id: '610100', name: '西安市', provinceId: '610000' },
          { id: '610200', name: '铜川市', provinceId: '610000' },
          { id: '620100', name: '兰州市', provinceId: '620000' },
          { id: '620200', name: '嘉峪关市', provinceId: '620000' },
          { id: '630100', name: '西宁市', provinceId: '630000' },
          { id: '630200', name: '海东市', provinceId: '630000' },
          { id: '640100', name: '银川市', provinceId: '640000' },
          { id: '640200', name: '石嘴山市', provinceId: '640000' },
          { id: '650100', name: '乌鲁木齐市', provinceId: '650000' },
          { id: '650200', name: '克拉玛依市', provinceId: '650000' }
        ];
        
        const filteredCities = cities.filter(city => city.provinceId === provinceId);
        this.setData({ 
          cities: filteredCities,
          selectedCity: null,
          selectedCounty: null,
          counties: []
        });
        
      } catch (error) {
        console.error('加载城市失败:', error);
        wx.showToast({
          title: '加载城市失败',
          icon: 'none'
        });
      } finally {
        this.setData({ isLoading: false });
      }
    },

    /**
     * 加载区县列表
     */
    async loadCounties(cityId) {
      try {
        this.setData({ isLoading: true });
        
        // 这里应该调用真实的API，暂时使用模拟数据
        const counties = [
          { id: '110101', name: '东城区', cityId: '110100' },
          { id: '110102', name: '西城区', cityId: '110100' },
          { id: '110105', name: '朝阳区', cityId: '110100' },
          { id: '110106', name: '丰台区', cityId: '110100' },
          { id: '110107', name: '石景山区', cityId: '110100' },
          { id: '110108', name: '海淀区', cityId: '110100' },
          { id: '110109', name: '门头沟区', cityId: '110100' },
          { id: '110111', name: '房山区', cityId: '110100' },
          { id: '110112', name: '通州区', cityId: '110100' },
          { id: '110113', name: '顺义区', cityId: '110100' },
          { id: '110114', name: '昌平区', cityId: '110100' },
          { id: '110115', name: '大兴区', cityId: '110100' },
          { id: '110116', name: '怀柔区', cityId: '110100' },
          { id: '110117', name: '平谷区', cityId: '110100' },
          { id: '110118', name: '密云区', cityId: '110100' },
          { id: '110119', name: '延庆区', cityId: '110100' },
          { id: '120101', name: '和平区', cityId: '120100' },
          { id: '120102', name: '河东区', cityId: '120100' },
          { id: '120103', name: '河西区', cityId: '120100' },
          { id: '120104', name: '南开区', cityId: '120100' },
          { id: '120105', name: '河北区', cityId: '120100' },
          { id: '120106', name: '红桥区', cityId: '120100' },
          { id: '120110', name: '东丽区', cityId: '120100' },
          { id: '120111', name: '西青区', cityId: '120100' },
          { id: '120112', name: '津南区', cityId: '120100' },
          { id: '120113', name: '北辰区', cityId: '120100' },
          { id: '120114', name: '武清区', cityId: '120100' },
          { id: '120115', name: '宝坻区', cityId: '120100' },
          { id: '120116', name: '滨海新区', cityId: '120100' },
          { id: '120117', name: '宁河区', cityId: '120100' },
          { id: '120118', name: '静海区', cityId: '120100' },
          { id: '120119', name: '蓟州区', cityId: '120100' },
          { id: '310101', name: '黄浦区', cityId: '310100' },
          { id: '310104', name: '徐汇区', cityId: '310100' },
          { id: '310105', name: '长宁区', cityId: '310100' },
          { id: '310106', name: '静安区', cityId: '310100' },
          { id: '310107', name: '普陀区', cityId: '310100' },
          { id: '310109', name: '虹口区', cityId: '310100' },
          { id: '310110', name: '杨浦区', cityId: '310100' },
          { id: '310112', name: '闵行区', cityId: '310100' },
          { id: '310113', name: '宝山区', cityId: '310100' },
          { id: '310114', name: '嘉定区', cityId: '310100' },
          { id: '310115', name: '浦东新区', cityId: '310100' },
          { id: '310116', name: '金山区', cityId: '310100' },
          { id: '310117', name: '松江区', cityId: '310100' },
          { id: '310118', name: '青浦区', cityId: '310100' },
          { id: '310120', name: '奉贤区', cityId: '310100' },
          { id: '310151', name: '崇明区', cityId: '310100' }
        ];
        
        const filteredCounties = counties.filter(county => county.cityId === cityId);
        this.setData({ 
          counties: filteredCounties,
          selectedCounty: null
        });
        
      } catch (error) {
        console.error('加载区县失败:', error);
        wx.showToast({
          title: '加载区县失败',
          icon: 'none'
        });
      } finally {
        this.setData({ isLoading: false });
      }
    },

    /**
     * 省份选择
     */
    onProvinceChange(e) {
      const provinceIndex = e.detail.value;
      const province = this.data.provinces[provinceIndex];

      this.setData({
        provinceIndex: provinceIndex,
        selectedProvince: province.id,
        selectedProvinceName: province.name,
        selectedCity: null,
        selectedCityName: '',
        selectedCityIndex: 0,
        selectedCounty: null,
        selectedCountyName: '',
        selectedCountyIndex: 0,
        cities: [],
        counties: []
      });

      if (province.id) {
        this.loadCities(province.id);
      }
    },

    /**
     * 城市选择
     */
    onCityChange(e) {
      const cityIndex = e.detail.value;
      const city = this.data.cities[cityIndex];

      this.setData({
        selectedCityIndex: cityIndex,
        selectedCity: city.id,
        selectedCityName: city.name,
        selectedCounty: null,
        selectedCountyName: '',
        selectedCountyIndex: 0,
        counties: []
      });

      if (city.id) {
        this.loadCounties(city.id);
      }
    },

    /**
     * 区县选择
     */
    onCountyChange(e) {
      const countyIndex = e.detail.value;
      const county = this.data.counties[countyIndex];

      this.setData({
        selectedCountyIndex: countyIndex,
        selectedCounty: county.id,
        selectedCountyName: county.name
      });
    },

    /**
     * 详细地址输入
     */
    onDetailAddressInput(e) {
      this.setData({
        detailAddress: e.detail.value
      });
    },

    /**
     * 联系人姓名输入
     */
    onContactNameInput(e) {
      this.setData({
        contactName: e.detail.value
      });
    },

    /**
     * 联系电话输入
     */
    onContactPhoneInput(e) {
      this.setData({
        contactPhone: e.detail.value
      });
    },

    /**
     * 默认地址切换
     */
    onDefaultChange(e) {
      this.setData({
        isDefault: e.detail.value
      });
    },

    /**
     * 确认选择
     */
    onConfirm() {
      // 验证必填字段
      if (!this.data.selectedProvince) {
        wx.showToast({
          title: '请选择省份',
          icon: 'none'
        });
        return;
      }
      
      if (!this.data.selectedCity) {
        wx.showToast({
          title: '请选择城市',
          icon: 'none'
        });
        return;
      }
      
      if (!this.data.selectedCounty) {
        wx.showToast({
          title: '请选择区县',
          icon: 'none'
        });
        return;
      }
      
      if (!this.data.detailAddress.trim()) {
        wx.showToast({
          title: '请输入详细地址',
          icon: 'none'
        });
        return;
      }
      
      if (!this.data.contactName.trim()) {
        wx.showToast({
          title: '请输入联系人姓名',
          icon: 'none'
        });
        return;
      }
      
      if (!this.data.contactPhone.trim()) {
        wx.showToast({
          title: '请输入联系电话',
          icon: 'none'
        });
        return;
      }
      
      // 获取选中的地址信息
      const province = this.data.provinces.find(p => p.id === this.data.selectedProvince);
      const city = this.data.cities.find(c => c.id === this.data.selectedCity);
      const county = this.data.counties.find(co => co.id === this.data.selectedCounty);
      
      const address = {
        provinceId: this.data.selectedProvince,
        provinceName: province.name,
        cityId: this.data.selectedCity,
        cityName: city.name,
        countyId: this.data.selectedCounty,
        countyName: county.name,
        detailAddress: this.data.detailAddress.trim(),
        contactName: this.data.contactName.trim(),
        contactPhone: this.data.contactPhone.trim(),
        isDefault: this.data.isDefault,
        fullAddress: `${province.name}${city.name}${county.name}${this.data.detailAddress.trim()}`
      };
      
      // 触发确认事件
      this.triggerEvent('confirm', { address });
    },

    /**
     * 取消选择
     */
    onCancel() {
      this.triggerEvent('cancel');
    },

    /**
     * 关闭弹窗
     */
    onClose() {
      this.triggerEvent('cancel');
    }
  }
});