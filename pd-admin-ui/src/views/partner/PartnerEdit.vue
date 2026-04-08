<template>
  <div class="partner-edit">
    <el-card class="form-card" v-loading="loading">
      <div slot="header" class="card-header">
        <span>编辑合作伙伴</span>
        <div class="header-actions">
          <el-button @click="handleCancel">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">
            <i class="el-icon-check"></i> 保存
          </el-button>
        </div>
      </div>

      <el-form
        ref="partnerForm"
        :model="formData"
        :rules="formRules"
        label-width="120px"
        class="partner-form">
        
        <!-- 基本信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-info"></i> 基本信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="合作伙伴名称" prop="partner_name">
                <el-input 
                  v-model="formData.partner_name" 
                  placeholder="请输入合作伙伴名称"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合作伙伴编码" prop="partner_code">
                <el-input 
                  v-model="formData.partner_code" 
                  placeholder="请输入合作伙伴编码"
                  :disabled="true">
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="合作伙伴类型" prop="partner_type">
                <el-select v-model="formData.partner_type" placeholder="请选择类型" style="width: 100%">
                  <el-option label="承运商" value="carrier"></el-option>
                  <el-option label="仓储商" value="warehouse"></el-option>
                  <el-option label="供应商" value="supplier"></el-option>
                  <el-option label="代理商" value="agent"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="合作等级" prop="cooperation_level">
                <el-select v-model="formData.cooperation_level" placeholder="请选择等级" style="width: 100%">
                  <el-option label="普通" value="normal"></el-option>
                  <el-option label="优质" value="premium"></el-option>
                  <el-option label="战略" value="strategic"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="信用评级" prop="credit_rating">
                <el-select v-model="formData.credit_rating" placeholder="请选择信用评级" style="width: 100%">
                  <el-option label="A+" value="A+"></el-option>
                  <el-option label="A" value="A"></el-option>
                  <el-option label="A-" value="A-"></el-option>
                  <el-option label="B+" value="B+"></el-option>
                  <el-option label="B" value="B"></el-option>
                  <el-option label="B-" value="B-"></el-option>
                  <el-option label="C" value="C"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="服务区域" prop="service_area">
                <el-input 
                  v-model="formData.service_area" 
                  placeholder="请输入服务区域"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 联系信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-phone"></i> 联系信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="联系人" prop="contact_person">
                <el-input 
                  v-model="formData.contact_person" 
                  placeholder="请输入联系人姓名"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="联系电话" prop="contact_phone">
                <el-input 
                  v-model="formData.contact_phone" 
                  placeholder="请输入联系电话"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="联系邮箱" prop="contact_email">
                <el-input 
                  v-model="formData.contact_email" 
                  placeholder="请输入联系邮箱"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="联系地址" prop="contact_address">
                <el-input 
                  v-model="formData.contact_address" 
                  placeholder="请输入联系地址"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-card>

        <!-- 业务信息 -->
        <el-card class="section-card" shadow="never">
          <div slot="header" class="section-header">
            <i class="el-icon-office-building"></i> 业务信息
          </div>
          
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="营业执照号" prop="business_license">
                <el-input 
                  v-model="formData.business_license" 
                  placeholder="请输入营业执照号"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="法人代表" prop="legal_person">
                <el-input 
                  v-model="formData.legal_person" 
                  placeholder="请输入法人代表"
                  clearable>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-form-item label="经营范围" prop="business_scope">
            <el-input 
              type="textarea" 
              v-model="formData.business_scope" 
              placeholder="请输入经营范围"
              :rows="3"
              clearable>
            </el-input>
          </el-form-item>

          <el-form-item label="备注说明" prop="remark">
            <el-input 
              type="textarea" 
              v-model="formData.remark" 
              placeholder="请输入备注说明"
              :rows="3"
              clearable>
            </el-input>
          </el-form-item>
        </el-card>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import PartnerApi from '@/api/Partner'

export default {
  name: 'PartnerEdit',
  data() {
    return {
      loading: false,
      submitting: false,
      partnerId: null,
      formData: {
        partner_name: '',
        partner_code: '',
        partner_type: '',
        cooperation_level: '',
        credit_rating: '',
        service_area: '',
        contact_person: '',
        contact_phone: '',
        contact_email: '',
        contact_address: '',
        business_license: '',
        legal_person: '',
        business_scope: '',
        remark: ''
      },
      formRules: {
        partner_name: [
          { required: true, message: '请输入合作伙伴名称', trigger: 'blur' },
          { min: 2, max: 100, message: '长度在 2 到 100 个字符', trigger: 'blur' }
        ],
        partner_type: [
          { required: true, message: '请选择合作伙伴类型', trigger: 'change' }
        ],
        cooperation_level: [
          { required: true, message: '请选择合作等级', trigger: 'change' }
        ],
        contact_person: [
          { required: true, message: '请输入联系人', trigger: 'blur' }
        ],
        contact_phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ],
        contact_email: [
          { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
        ]
      }
    }
  },

  async mounted() {
    this.partnerId = this.$route.params.id
    if (this.partnerId) {
      await this.loadPartnerDetail()
    } else {
      this.$message.error('缺少合作伙伴ID参数')
      this.$router.push('/partner/list')
    }
  },

  methods: {
    // 加载合作伙伴详情
    async loadPartnerDetail() {
      this.loading = true
      try {
        const response = await PartnerApi.getPartnerDetail(this.partnerId)
        if (response.data) {
          // 映射为前端snake_case字段
          const mapped = response.data
          Object.keys(this.formData).forEach(key => {
            if (mapped[key] !== undefined) {
              this.formData[key] = mapped[key]
            }
          })
        } else {
          this.$message.error('获取合作伙伴信息失败')
          this.$router.push('/partner/list')
        }
      } catch (error) {
        console.error('加载合作伙伴详情失败:', error)
        if (error.response && error.response.status === 404) {
          this.$message.error('合作伙伴不存在')
        } else {
          this.$message.error('加载合作伙伴信息失败')
        }
        this.$router.push('/partner/list')
      } finally {
        this.loading = false
      }
    },

    // 提交表单
    async handleSubmit() {
      try {
        await this.$refs.partnerForm.validate()
        
        this.submitting = true
        
        const response = await PartnerApi.updatePartner(this.partnerId, this.formData)

        if (response && (response.success || response.code === 200 || response.code === 0)) {
          this.$message.success('合作伙伴更新成功')
          this.$router.push('/partner/list')
        } else {
          this.$message.error('更新失败，请稍后重试')
        }
      } catch (error) {
        console.error('更新合作伙伴失败:', error)
        if (error.response) {
          const status = error.response.status
          if (status === 400) {
            this.$message.error('参数错误，请检查输入信息')
          } else if (status === 404) {
            this.$message.error('合作伙伴不存在')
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
      this.$router.push('/partner/list')
    }
  }
}
</script>

<style scoped>
.partner-edit {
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

.partner-form {
  padding: 20px;
}

.partner-form .el-form-item {
  margin-bottom: 20px;
}
</style>
