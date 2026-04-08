<template>
  <div class="cargo-view">
    <el-card class="detail-card" v-loading="loading">
      <div slot="header" class="card-header">
        <span>货物详情</span>
        <div class="header-actions">
          <el-button @click="handleBack">返回</el-button>
          <el-button type="primary" @click="handleEdit">
            <i class="el-icon-edit"></i> 编辑
          </el-button>
        </div>
      </div>

      <!-- 基本信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-info"></i> 基本信息
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>货物名称：</label>
              <span>{{ cargoDetail.name || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>货物编码：</label>
              <span>{{ cargoDetail.code || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>货物分类：</label>
              <el-tag type="primary">{{ cargoDetail.category || '-' }}</el-tag>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>状态：</label>
              <el-tag :type="getStatusTagType(cargoDetail.status)">
                {{ getStatusLabel(cargoDetail.status) }}
              </el-tag>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>货物描述：</label>
              <div class="detail-content">
                {{ cargoDetail.description || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 物理属性 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-box"></i> 物理属性
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="8">
            <div class="detail-item">
              <label>重量：</label>
              <span>{{ formatNumber(cargoDetail.weight, 3, ' kg') }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>数量：</label>
              <span>{{ cargoDetail.quantity || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>单位：</label>
              <span>{{ cargoDetail.unit || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="8">
            <div class="detail-item">
              <label>长度：</label>
              <span>{{ formatNumber(cargoDetail.length, 2, ' m') }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>宽度：</label>
              <span>{{ formatNumber(cargoDetail.width, 2, ' m') }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>高度：</label>
              <span>{{ formatNumber(cargoDetail.height, 2, ' m') }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>体积：</label>
              <span>{{ formatNumber(cargoDetail.volume, 4, ' m³') }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 价值信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-money"></i> 价值信息
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="8">
            <div class="detail-item">
              <label>货物价值：</label>
              <span>{{ formatCurrency(cargoDetail.value) }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>投保价值：</label>
              <span>{{ formatCurrency(cargoDetail.insuredValue) }}</span>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="detail-item">
              <label>保险费率：</label>
              <span>{{ formatRate(cargoDetail.insuranceRate) }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 特殊要求 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-warning"></i> 特殊要求
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>存储条件：</label>
              <div class="detail-content">
                {{ cargoDetail.storageConditions || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>运输要求：</label>
              <div class="detail-content">
                {{ cargoDetail.transportRequirements || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>特殊要求：</label>
              <div class="detail-content">
                {{ cargoDetail.specialRequirements || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 标识信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-picture"></i> 标识信息
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>条形码：</label>
              <span>{{ cargoDetail.barcode || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>二维码：</label>
              <span>{{ cargoDetail.qrCode || '-' }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 系统信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-time"></i> 系统信息
        </div>
        
        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>创建时间：</label>
              <span>{{ formatDateTime(cargoDetail.createTime) }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>更新时间：</label>
              <span>{{ formatDateTime(cargoDetail.updateTime) }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>创建人：</label>
              <span>{{ cargoDetail.createUser || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>更新人：</label>
              <span>{{ cargoDetail.updateUser || '-' }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>
    </el-card>
  </div>
</template>

<script>
import CargoApi from '@/api/Cargo'

export default {
  name: 'CargoView',
  data() {
    return {
      loading: false,
      cargoId: null,
      cargoDetail: {}
    }
  },

  async mounted() {
    this.cargoId = this.$route.params.id
    if (this.cargoId) {
      await this.loadCargoDetail()
    } else {
      this.$message.error('缺少货物ID参数')
      this.$router.push('/cargo/list')
    }
  },

  methods: {
    // 加载货物详情
    async loadCargoDetail() {
      this.loading = true
      try {
        const response = await CargoApi.getCargoDetail(this.cargoId)
        if (response.data) {
          this.cargoDetail = response.data
        } else {
          this.$message.error('获取货物信息失败')
          this.$router.push('/cargo/list')
        }
      } catch (error) {
        console.error('加载货物详情失败:', error)
        if (error.response && error.response.status === 404) {
          this.$message.error('货物不存在')
        } else {
          this.$message.error('加载货物信息失败')
        }
        this.$router.push('/cargo/list')
      } finally {
        this.loading = false
      }
    },

    // 获取状态标签
    getStatusLabel(status) {
      const statusMap = {
        'ACTIVE': '正常',
        'INACTIVE': '停用',
        'DRAFT': '草稿'
      }
      return statusMap[status] || '未知'
    },

    getStatusTagType(status) {
      const tagMap = {
        'ACTIVE': 'success',
        'INACTIVE': 'danger',
        'DRAFT': 'warning'
      }
      return tagMap[status] || 'info'
    },
    formatNumber(value, digits, suffix = '') {
      if (value === null || value === undefined || value === '') return '-'
      const num = Number(value)
      if (Number.isNaN(num)) return '-'
      return `${num.toFixed(digits)}${suffix}`
    },
    formatCurrency(value) {
      if (value === null || value === undefined || value === '') return '-'
      const num = Number(value)
      if (Number.isNaN(num)) return '-'
      return `¥${num.toFixed(2)}`
    },
    formatRate(value) {
      if (value === null || value === undefined || value === '') return '-'
      const num = Number(value)
      if (Number.isNaN(num)) return '-'
      return `${(num * 100).toFixed(2)}%`
    },
    formatDateTime(value) {
      if (!value) return '-'
      if (typeof value === 'string') return value
      if (typeof value === 'object' && value.year && value.monthValue && value.dayOfMonth) {
        const pad = n => String(n).padStart(2, '0')
        return `${value.year}-${pad(value.monthValue)}-${pad(value.dayOfMonth)} ${pad(value.hour || 0)}:${pad(value.minute || 0)}:${pad(value.second || 0)}`
      }
      return '-'
    },

    // 返回列表
    handleBack() {
      this.$router.push('/cargo/list')
    },

    // 编辑货物
    handleEdit() {
      this.$router.push(`/cargo/edit/${this.cargoId}`)
    }
  }
}
</script>

<style scoped>
.cargo-view {
  padding: 20px;
}

.detail-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.section-card {
  margin-bottom: 20px;
}

.section-header {
  font-weight: bold;
  color: #303133;
}

.detail-row {
  margin-bottom: 15px;
}

.detail-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 10px;
}

.detail-item label {
  font-weight: bold;
  color: #606266;
  min-width: 120px;
  margin-right: 10px;
}

.detail-item span {
  color: #303133;
  flex: 1;
}

.detail-content {
  color: #303133;
  flex: 1;
  line-height: 1.6;
  white-space: pre-wrap;
}
</style>
