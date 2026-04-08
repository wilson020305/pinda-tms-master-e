<template>
  <div class="calculation">
    <el-card>
      <div slot="header">
        <span>费用计算</span>
      </div>
      
      <el-form :model="calculationForm" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="发货省市">
              <el-cascader
                v-model="calculationForm.originRegion"
                :options="regionOptions"
                :props="regionProps"
                placeholder="请选择发货省市"
                style="width: 100%"
                clearable
              >
              </el-cascader>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收货省市">
              <el-cascader
                v-model="calculationForm.destinationRegion"
                :options="regionOptions"
                :props="regionProps"
                placeholder="请选择收货省市"
                style="width: 100%"
                clearable
              >
              </el-cascader>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="发货详细地址">
              <el-input
                v-model="calculationForm.originDetail"
                placeholder="请输入发货详细地址（街道/门牌号）"
              >
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收货详细地址">
              <el-input
                v-model="calculationForm.destinationDetail"
                placeholder="请输入收货详细地址（街道/门牌号）"
              >
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="货物重量(kg)">
              <el-input-number v-model="calculationForm.weight" :min="0.1"></el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="货物体积(m³)">
              <el-input-number v-model="calculationForm.volume" :min="0.01"></el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="货物类型">
              <el-select v-model="calculationForm.cargoType">
                <el-option label="普通货物" value="normal"></el-option>
                <el-option label="易碎品" value="fragile"></el-option>
                <el-option label="液体" value="liquid"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item>
          <el-button type="primary" @click="calculatePrice">计算费用</el-button>
        </el-form-item>
      </el-form>
      
      <el-card v-if="priceResult" class="price-result">
        <div slot="header">
          <span>费用明细</span>
        </div>
        <div class="price-item">
          <span>基础运费:</span>
          <span>¥{{ priceResult.basePrice }}</span>
        </div>
        <div class="price-item">
          <span>重量附加费:</span>
          <span>¥{{ priceResult.weightPrice }}</span>
        </div>
        <div class="price-item">
          <span>体积附加费:</span>
          <span>¥{{ priceResult.volumePrice }}</span>
        </div>
        <div class="price-item">
          <span>特殊货物费:</span>
          <span>¥{{ priceResult.specialPrice }}</span>
        </div>
        <div class="price-item">
          <span>发货地址:</span>
          <span>{{ priceResult.originText }}</span>
        </div>
        <div class="price-item">
          <span>收货地址:</span>
          <span>{{ priceResult.destinationText }}</span>
        </div>
        <div class="price-item">
          <span>路线档位:</span>
          <span>{{ priceResult.routeLevelText }}</span>
        </div>
        <div class="price-item">
          <span>计费重量:</span>
          <span>{{ priceResult.chargeWeight }} kg</span>
        </div>
        <el-divider></el-divider>
        <div class="price-item total">
          <span>总计:</span>
          <span>¥{{ priceResult.totalPrice }}</span>
        </div>
      </el-card>
    </el-card>
  </div>
</template>

<script>
import { getRegions } from '@/api/location'
export default {
  name: 'Calculation',
  data() {
    return {
      calculationForm: {
        originRegion: [],
        destinationRegion: [],
        originDetail: '',
        destinationDetail: '',
        weight: 1,
        volume: 0.1,
        cargoType: 'normal'
      },
      priceResult: null,
      regionProps: {
        value: 'value',
        label: 'label',
        children: 'children',
        emitPath: true,
        lazy: true,
        lazyLoad: (node, resolve) => this.loadRegionChildren(node, resolve)
      },
      fallbackRegionOptions: [
        {
          value: '北京市',
          label: '北京市',
          children: [{ value: '北京市', label: '北京市' }]
        },
        {
          value: '上海市',
          label: '上海市',
          children: [{ value: '上海市', label: '上海市' }]
        },
        {
          value: '广东省',
          label: '广东省',
          children: [{ value: '广州市', label: '广州市' }, { value: '深圳市', label: '深圳市' }]
        },
        {
          value: '浙江省',
          label: '浙江省',
          children: [{ value: '杭州市', label: '杭州市' }, { value: '宁波市', label: '宁波市' }]
        },
        {
          value: '江苏省',
          label: '江苏省',
          children: [{ value: '南京市', label: '南京市' }, { value: '苏州市', label: '苏州市' }]
        },
        {
          value: '湖北省',
          label: '湖北省',
          children: [{ value: '武汉市', label: '武汉市' }]
        },
        {
          value: '四川省',
          label: '四川省',
          children: [{ value: '成都市', label: '成都市' }]
        }
      ],
      regionOptions: [],
      cargoRateMap: {
        normal: 0,
        fragile: 18,
        liquid: 28
      },
      routeLevelConfig: {
        sameCity: { text: '同城短驳', base: 38, ratio: 1 },
        sameProvince: { text: '省内干线', base: 55, ratio: 1.35 },
        crossProvince: { text: '跨省干线', base: 88, ratio: 1.85 }
      }
    }
  },
  created() {
    this.loadProvinceOptions()
  },
  methods: {
    extractRegionList(res) {
      const payload = (res && (res.data || res.body)) || []
      if (Array.isArray(payload)) {
        return payload
      }
      if (Array.isArray(payload.records)) {
        return payload.records
      }
      if (Array.isArray(payload.items)) {
        return payload.items
      }
      return []
    },
    normalizeRegionNode(item, defaultLeaf = false) {
      const label = item.label || item.name || item.regionName || item.text || item.cityName || item.provinceName || ''
      const value = item.value || item.code || item.id || item.regionCode || label
      const rawChildren = item.children || item.subRegions || item.cityList || item.items || []
      if (!label || !value) {
        return null
      }
      const childrenCache = Array.isArray(rawChildren)
        ? rawChildren
          .map(child => this.normalizeRegionNode(child, true))
          .filter(Boolean)
        : []
      return {
        label,
        value,
        leaf: defaultLeaf,
        childrenCache,
        rawId: item.id || item.code || item.regionCode || value
      }
    },
    getFallbackProvinceOptions() {
      return this.fallbackRegionOptions.map(item => ({
        label: item.label,
        value: item.value,
        leaf: false,
        childrenCache: (item.children || []).map(city => ({
          label: city.label,
          value: city.value,
          leaf: true
        })),
        rawId: item.value
      }))
    },
    async loadProvinceOptions() {
      try {
        const res = await getRegions()
        const list = this.extractRegionList(res)
        const provinces = list
          .map(item => this.normalizeRegionNode(item, false))
          .filter(Boolean)
        this.regionOptions = provinces.length ? provinces : this.getFallbackProvinceOptions()
      } catch (error) {
        this.regionOptions = this.getFallbackProvinceOptions()
      }
    },
    async loadRegionChildren(node, resolve) {
      const { level, data } = node
      let remoteFailed = false
      if (level === 0) {
        resolve(this.regionOptions)
        return
      }
      if (level > 1) {
        resolve([])
        return
      }
      if (Array.isArray(data.childrenCache) && data.childrenCache.length) {
        resolve(data.childrenCache.map(item => ({ ...item, leaf: true })))
        return
      }
      try {
        const parentId = data.rawId || data.value
        const res = await getRegions(parentId)
        const list = this.extractRegionList(res)
        const cities = list
          .map(item => this.normalizeRegionNode(item, true))
          .filter(Boolean)
          .map(item => ({ ...item, leaf: true }))
        if (cities.length) {
          resolve(cities)
          return
        }
      } catch (error) {
        remoteFailed = true
      }
      const fallbackProvince = this.getFallbackProvinceOptions().find(item => item.value === data.value)
      if (remoteFailed && !fallbackProvince) {
        resolve([])
        return
      }
      resolve((fallbackProvince && fallbackProvince.childrenCache) || [])
    },
    formatMoney(value) {
      return Number(value).toFixed(2)
    },
    normalizeText(value) {
      return String(value || '').trim()
    },
    buildAddressText(region, detail) {
      const path = Array.isArray(region) ? region.filter(Boolean).join(' / ') : ''
      const address = this.normalizeText(detail)
      return [path, address].filter(Boolean).join(' ')
    },
    getRouteKey() {
      const origin = this.calculationForm.originRegion || []
      const destination = this.calculationForm.destinationRegion || []
      if (origin[0] === destination[0] && origin[1] === destination[1]) {
        return 'sameCity'
      }
      if (origin[0] === destination[0]) {
        return 'sameProvince'
      }
      return 'crossProvince'
    },
    calcDeterministicJitter(seed) {
      let hash = 0
      const text = String(seed || '')
      for (let i = 0; i < text.length; i += 1) {
        hash = (hash << 5) - hash + text.charCodeAt(i)
        hash |= 0
      }
      const normalized = Math.abs(hash % 61) / 1000
      return 0.97 + normalized
    },
    validateCalculationForm() {
      const form = this.calculationForm
      if (!Array.isArray(form.originRegion) || form.originRegion.length < 2) {
        this.$message.warning('请先选择发货省市')
        return false
      }
      if (!Array.isArray(form.destinationRegion) || form.destinationRegion.length < 2) {
        this.$message.warning('请先选择收货省市')
        return false
      }
      if (!this.normalizeText(form.originDetail) || !this.normalizeText(form.destinationDetail)) {
        this.$message.warning('请填写发货与收货详细地址')
        return false
      }
      if (!Number(form.weight) || Number(form.weight) <= 0) {
        this.$message.warning('货物重量必须大于0')
        return false
      }
      if (!Number(form.volume) || Number(form.volume) <= 0) {
        this.$message.warning('货物体积必须大于0')
        return false
      }
      return true
    },
    calculatePrice() {
      if (!this.validateCalculationForm()) {
        return
      }
      const form = this.calculationForm
      const routeKey = this.getRouteKey()
      const routeConfig = this.routeLevelConfig[routeKey]
      const basePrice = routeConfig.base
      const unitRate = 1.6 * routeConfig.ratio
      const chargeWeight = Math.max(Number(form.weight), Number(form.volume) * 167)
      const weightPrice = Number(form.weight) * unitRate
      const volumePrice = Math.max(chargeWeight - Number(form.weight), 0) * unitRate
      const specialPrice = this.cargoRateMap[form.cargoType] || 0
      const originText = this.buildAddressText(form.originRegion, form.originDetail)
      const destinationText = this.buildAddressText(form.destinationRegion, form.destinationDetail)
      const jitterSeed = `${originText}|${destinationText}|${form.weight}|${form.volume}|${form.cargoType}`
      const jitterFactor = this.calcDeterministicJitter(jitterSeed)
      const subtotal = basePrice + weightPrice + volumePrice + specialPrice
      const totalPrice = Math.max(30, subtotal * jitterFactor)

      this.priceResult = {
        basePrice: this.formatMoney(basePrice),
        weightPrice: this.formatMoney(weightPrice),
        volumePrice: this.formatMoney(volumePrice),
        specialPrice: this.formatMoney(specialPrice),
        totalPrice: this.formatMoney(totalPrice),
        routeLevelText: routeConfig.text,
        chargeWeight: this.formatMoney(chargeWeight),
        jitterFactor: this.formatMoney(jitterFactor),
        originText,
        destinationText
      }

      this.$message.success('费用计算完成')
    }
  }
}
</script>

<style scoped>
.calculation {
  padding: 20px;
}
.price-result {
  margin-top: 20px;
}
.price-item {
  display: flex;
  justify-content: space-between;
  margin: 10px 0;
}
.price-item span:last-child {
  text-align: right;
}
.total {
  font-weight: bold;
  color: #409EFF;
  font-size: 18px;
}
</style>
