<template>
  <div class="cargo-edit">
    <el-card class="form-card" v-loading="loading">
      <div slot="header" class="card-header">
        <span>编辑货物</span>
        <div class="header-actions">
          <el-button @click="handleCancel">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">
            <i class="el-icon-check"></i> 保存
          </el-button>
        </div>
      </div>

      <el-form
        ref="cargoForm"
        :model="formData"
        :rules="formRules"
        label-width="120px"
        class="cargo-form">
        
        <!-- 基本信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-info"></i> 基本信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="货物名称" prop="name">
                <el-input 
                  v-model="formData.name" 
                  placeholder="请输入货物名称"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="货物编码" prop="code">
                <el-input 
                  v-model="formData.code" 
                  placeholder="请输入货物编码"
                  :disabled="true">
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="货物分类" prop="category">
                <el-select v-model="formData.category" placeholder="请选择分类" style="width: 100%">
                  <el-option label="电子产品" value="电子产品"></el-option>
                  <el-option label="服装鞋帽" value="服装鞋帽"></el-option>
                  <el-option label="食品饮料" value="食品饮料"></el-option>
                  <el-option label="家具家电" value="家具家电"></el-option>
                  <el-option label="化工原料" value="化工原料"></el-option>
                  <el-option label="机械设备" value="机械设备"></el-option>
                  <el-option label="建筑材料" value="建筑材料"></el-option>
                  <el-option label="医药保健" value="医药保健"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="状态" prop="status">
                <el-select v-model="formData.status" placeholder="请选择状态" style="width: 100%">
                  <el-option label="正常" value="ACTIVE"></el-option>
                  <el-option label="停用" value="INACTIVE"></el-option>
                  <el-option label="草稿" value="DRAFT"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>

          <el-form-item label="货物描述" prop="description">
            <el-input 
              type="textarea" 
              v-model="formData.description" 
              placeholder="请输入货物描述"
              :rows="3"
              clearable>
            </el-input>
          </el-form-item>
        </el-card>

        <!-- 物理属性 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-box"></i> 物理属性
          </div>
          
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="重量(kg)" prop="weight">
                <el-input-number 
                  v-model="formData.weight" 
                  :precision="3"
                  :min="0.01"
                  :max="999999"
                  style="width: 100%"
                  placeholder="请输入重量">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="数量" prop="quantity">
                <el-input-number 
                  v-model="formData.quantity" 
                  :min="1"
                  :max="999999"
                  style="width: 100%"
                  placeholder="请输入数量">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="单位" prop="unit">
                <el-select v-model="formData.unit" placeholder="请选择单位" style="width: 100%">
                  <el-option label="件" value="件"></el-option>
                  <el-option label="台" value="台"></el-option>
                  <el-option label="个" value="个"></el-option>
                  <el-option label="箱" value="箱"></el-option>
                  <el-option label="包" value="包"></el-option>
                  <el-option label="袋" value="袋"></el-option>
                  <el-option label="桶" value="桶"></el-option>
                  <el-option label="吨" value="吨"></el-option>
                  <el-option label="公斤" value="公斤"></el-option>
                  <el-option label="克" value="克"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="长度(m)" prop="length">
                <el-input-number 
                  v-model="formData.length" 
                  :precision="2"
                  :min="0"
                  :max="999"
                  style="width: 100%"
                  placeholder="请输入长度"
                  @change="calculateVolume">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="宽度(m)" prop="width">
                <el-input-number 
                  v-model="formData.width" 
                  :precision="2"
                  :min="0"
                  :max="999"
                  style="width: 100%"
                  placeholder="请输入宽度"
                  @change="calculateVolume">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="高度(m)" prop="height">
                <el-input-number 
                  v-model="formData.height" 
                  :precision="2"
                  :min="0"
                  :max="999"
                  style="width: 100%"
                  placeholder="请输入高度"
                  @change="calculateVolume">
                </el-input-number>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="体积(m³)" prop="volume">
                <el-input-number 
                  v-model="formData.volume" 
                  :precision="4"
                  :min="0.001"
                  :max="999999"
                  style="width: 100%"
                  placeholder="自动计算或手动输入">
                </el-input-number>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 价值信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-money"></i> 价值信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="货物价值(元)" prop="value">
                <el-input-number 
                  v-model="formData.value" 
                  :precision="2"
                  :min="0"
                  :max="9999999999"
                  style="width: 100%"
                  placeholder="请输入货物价值">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="投保价值(元)" prop="insuredValue">
                <el-input-number 
                  v-model="formData.insuredValue" 
                  :precision="2"
                  :min="0"
                  :max="9999999999"
                  style="width: 100%"
                  placeholder="请输入投保价值">
                </el-input-number>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="保险费率" prop="insuranceRate">
                <el-input-number 
                  v-model="formData.insuranceRate" 
                  :precision="4"
                  :min="0"
                  :max="1"
                  style="width: 100%"
                  placeholder="请输入保险费率">
                </el-input-number>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 特殊要求 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-warning"></i> 特殊要求
          </div>
          
          <el-form-item label="存储条件" prop="storageConditions">
            <el-input 
              type="textarea" 
              v-model="formData.storageConditions" 
              placeholder="请输入存储条件要求"
              :rows="2"
              clearable>
            </el-input>
          </el-form-item>

          <el-form-item label="运输要求" prop="transportRequirements">
            <el-input 
              type="textarea" 
              v-model="formData.transportRequirements" 
              placeholder="请输入运输要求"
              :rows="2"
              clearable>
            </el-input>
          </el-form-item>

          <el-form-item label="特殊要求" prop="specialRequirements">
            <el-input 
              type="textarea" 
              v-model="formData.specialRequirements" 
              placeholder="请输入特殊要求"
              :rows="2"
              clearable>
            </el-input>
          </el-form-item>
        </el-card>

        <!-- 标识信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-picture"></i> 标识信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="条形码" prop="barcode">
                <el-input 
                  v-model="formData.barcode" 
                  placeholder="请输入条形码"
                  clearable>
                  <el-button slot="append" @click="generateBarcode">重新生成</el-button>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="二维码" prop="qrCode">
                <el-input 
                  v-model="formData.qrCode" 
                  placeholder="请输入二维码"
                  clearable>
                  <el-button slot="append" @click="generateQrCode">重新生成</el-button>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import CargoApi from '@/api/Cargo'

export default {
  name: 'CargoEdit',
  data() {
    return {
      loading: false,
      submitting: false,
      cargoId: null,
      formData: {
        name: '',
        code: '',
        category: '',
        status: 'ACTIVE',
        description: '',
        weight: null,
        quantity: 1,
        unit: '',
        length: null,
        width: null,
        height: null,
        volume: null,
        value: null,
        insuredValue: null,
        insuranceRate: null,
        storageConditions: '',
        transportRequirements: '',
        specialRequirements: '',
        barcode: '',
        qrCode: ''
      },
      formRules: {
        name: [
          { required: true, message: '请输入货物名称', trigger: 'blur' },
          { min: 2, max: 200, message: '长度在 2 到 200 个字符', trigger: 'blur' }
        ],
        category: [
          { required: true, message: '请选择货物分类', trigger: 'change' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ],
        weight: [
          { required: true, message: '请输入重量', trigger: 'blur' },
          { validator: (rule, value, callback) => (value > 0 ? callback() : callback(new Error('重量必须大于0'))), trigger: 'blur' }
        ],
        quantity: [
          { required: true, message: '请输入数量', trigger: 'blur' }
        ],
        volume: [
          { required: true, message: '请输入体积', trigger: 'blur' },
          { validator: (rule, value, callback) => (value > 0 ? callback() : callback(new Error('体积必须大于0'))), trigger: 'blur' }
        ],
        unit: [
          { required: true, message: '请选择单位', trigger: 'change' }
        ]
      }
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
          // 将响应数据映射到表单数据
          Object.keys(this.formData).forEach(key => {
            if (response.data[key] !== undefined) {
              this.formData[key] = response.data[key]
            }
          })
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

    // 生成条形码
    generateBarcode() {
      const timestamp = Date.now().toString()
      this.formData.barcode = timestamp
    },

    // 生成二维码
    generateQrCode() {
      const timestamp = Date.now().toString()
      const random = Math.floor(Math.random() * 10000).toString().padStart(4, '0')
      this.formData.qrCode = `QR${timestamp}${random}`
    },

    // 计算体积
    calculateVolume() {
      if (this.formData.length && this.formData.width && this.formData.height) {
        this.formData.volume = parseFloat((this.formData.length * this.formData.width * this.formData.height).toFixed(4))
      }
    },

    // 清理表单数据
    cleanFormData() {
      const cleanData = { ...this.formData }
      
      // 处理数值字段：空字符串转换为null，确保正确的数据类型
      const numericFields = ['weight', 'quantity', 'length', 'width', 'height', 'volume', 'value', 'insuredValue', 'insuranceRate']
      numericFields.forEach(field => {
        if (cleanData[field] === '' || cleanData[field] === undefined) {
          cleanData[field] = null
        } else if (cleanData[field] !== null) {
          const num = Number(cleanData[field])
          cleanData[field] = isNaN(num) ? null : num
        }
      })
      if (cleanData.volume !== null && cleanData.volume <= 0) {
        cleanData.volume = null
      }
      if (cleanData.weight !== null && cleanData.weight <= 0) {
        cleanData.weight = null
      }
      
      // 处理字符串字段：空字符串根据字段特性转换
      const stringFields = ['name', 'code', 'category', 'description', 'unit', 'storageConditions', 'transportRequirements', 'specialRequirements', 'barcode', 'qrCode', 'status']
      stringFields.forEach(field => {
        if (cleanData[field] === '' || cleanData[field] === undefined) {
          // 对于可选字段，保持空字符串；对于必填字段，转换为null
          if (['description', 'storageConditions', 'transportRequirements', 'specialRequirements', 'barcode', 'qrCode'].includes(field)) {
            cleanData[field] = cleanData[field] || ''
          } else {
            cleanData[field] = cleanData[field] || null
          }
        }
      })
      
      return cleanData
    },

    // 提交表单
    async handleSubmit() {
      try {
        await this.$refs.cargoForm.validate()
        
        this.submitting = true
        
        // 清理数据
        const cleanData = this.cleanFormData()
        
        // 添加调试信息
        console.log('📤 更新货物 - 原始数据:', JSON.stringify(this.formData, null, 2))
        console.log('📤 更新货物 - 清理后数据:', JSON.stringify(cleanData, null, 2))
        console.log('📤 更新货物 - ID:', this.cargoId)
        
        const response = await CargoApi.updateCargo(this.cargoId, cleanData)
        
        if (response.data) {
          this.$message.success('货物更新成功')
          this.$router.push('/cargo/list')
        } else {
          this.$message.error('更新失败，请稍后重试')
        }
      } catch (error) {
        console.error('更新货物失败:', error)
        if (error.response) {
          const status = error.response.status
          if (status === 400) {
            this.$message.error('参数错误，请检查输入信息')
          } else if (status === 404) {
            this.$message.error('货物不存在')
          } else {
            this.$message.error(`更新失败: ${error.response.data?.message || '未知错误'}`)
          }
        } else {
          this.$message.error('更新失败，请稍后重试')
        }
      } finally {
        this.submitting = false
      }
    },

    // 取消操作
    handleCancel() {
      this.$router.push('/cargo/list')
    }
  }
}
</script>

<style scoped>
.cargo-edit {
  padding: 20px;
}

.form-card {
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

.cargo-form {
  padding: 20px;
}

.cargo-form .el-form-item {
  margin-bottom: 20px;
}
</style>
