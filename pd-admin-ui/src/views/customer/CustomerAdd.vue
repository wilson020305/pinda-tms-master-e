<template>
  <div class="customer-add">
    <el-card class="add-card">
      <div slot="header" class="card-header">
        <span>新增客户</span>
        <div class="header-actions">
          <el-button type="success" @click="handleSave">保存</el-button>
          <el-button @click="handleBack">返回</el-button>
        </div>
      </div>

      <el-form 
        ref="customerForm" 
        :model="customerForm" 
        :rules="customerRules" 
        label-width="120px">
        
        <!-- 基本信息 -->
        <el-divider content-position="left">基本信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户编码" prop="customer_code">
              <el-input v-model="customerForm.customer_code" placeholder="请输入客户编码"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customer_name">
              <el-input v-model="customerForm.customer_name" placeholder="请输入客户名称"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户类型" prop="customer_type">
              <el-select v-model="customerForm.customer_type" placeholder="请选择客户类型" style="width: 100%">
                <el-option label="企业客户" value="enterprise"></el-option>
                <el-option label="个人客户" value="personal"></el-option>
                <el-option label="VIP客户" value="vip"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户等级" prop="customer_level">
              <el-select v-model="customerForm.customer_level" placeholder="请选择客户等级" style="width: 100%">
                <el-option label="普通" value="normal"></el-option>
                <el-option label="银牌" value="silver"></el-option>
                <el-option label="金牌" value="gold"></el-option>
                <el-option label="白金" value="platinum"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="营业执照号" prop="business_license">
              <el-input v-model="customerForm.business_license" placeholder="请输入营业执照号"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="税务登记号" prop="tax_number">
              <el-input v-model="customerForm.tax_number" placeholder="请输入税务登记号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="法人代表" prop="legal_person">
              <el-input v-model="customerForm.legal_person" placeholder="请输入法人代表"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属行业" prop="industry">
              <el-input v-model="customerForm.industry" placeholder="请输入所属行业"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="年营业额" prop="annual_revenue">
              <el-input-number 
                v-model="customerForm.annual_revenue" 
                :min="0" 
                :precision="2"
                style="width: 100%"
                placeholder="请输入年营业额">
              </el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="员工数量" prop="employee_count">
              <el-input-number 
                v-model="customerForm.employee_count" 
                :min="0" 
                :precision="0"
                style="width: 100%"
                placeholder="请输入员工数量">
              </el-input-number>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 联系信息 -->
        <el-divider content-position="left">联系信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="联系人" prop="contact_person">
              <el-input v-model="customerForm.contact_person" placeholder="请输入联系人"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="contact_phone">
              <el-input v-model="customerForm.contact_phone" placeholder="请输入联系电话"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="联系邮箱" prop="contact_email">
              <el-input v-model="customerForm.contact_email" placeholder="请输入联系邮箱"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户来源" prop="source">
              <el-input v-model="customerForm.source" placeholder="请输入客户来源"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="联系地址" prop="contact_address">
          <el-input 
            v-model="customerForm.contact_address" 
            type="textarea" 
            :rows="3"
            placeholder="请输入联系地址">
          </el-input>
        </el-form-item>

        <!-- 业务信息 -->
        <el-divider content-position="left">业务信息</el-divider>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="信用额度" prop="credit_limit">
              <el-input-number 
                v-model="customerForm.credit_limit" 
                :min="0" 
                :precision="2"
                style="width: 100%"
                placeholder="请输入信用额度">
              </el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款条件" prop="payment_terms">
              <el-input v-model="customerForm.payment_terms" placeholder="请输入付款条件"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="备注" prop="remark">
          <el-input 
            v-model="customerForm.remark" 
            type="textarea" 
            :rows="3"
            placeholder="请输入备注信息">
          </el-input>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import CustomerApi from '@/api/Customer'

export default {
  name: 'CustomerAdd',
  data() {
    return {
      customerForm: {
        customer_code: '',
        customer_name: '',
        customer_type: 'enterprise',
        business_license: '',
        tax_number: '',
        legal_person: '',
        contact_person: '',
        contact_phone: '',
        contact_email: '',
        contact_address: '',
        credit_limit: 0,
        payment_terms: '',
        customer_level: 'normal',
        status: 'active',
        source: '',
        industry: '',
        annual_revenue: null,
        employee_count: null,
        remark: ''
      },
      customerRules: {
        customer_code: [
          { required: true, message: '请输入客户编码', trigger: 'blur' }
        ],
        customer_name: [
          { required: true, message: '请输入客户名称', trigger: 'blur' }
        ],
        customer_type: [
          { required: true, message: '请选择客户类型', trigger: 'change' }
        ],
        contact_person: [
          { required: true, message: '请输入联系人', trigger: 'blur' }
        ],
        contact_phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' }
        ]
      }
    }
  },

  methods: {
    // 保存客户信息
    async handleSave() {
      try {
        this.$refs.customerForm.validate(async (valid) => {
          if (!valid) {
            this.$message.error('请完整填写表单后再提交')
            return
          }

          console.log('提交客户数据:', this.customerForm)

          // 转换数据格式以匹配后端API
          const customerData = {
            customerName: this.customerForm.customer_name,
            phone: this.customerForm.contact_phone,
            email: this.customerForm.contact_email,
            companyName: this.customerForm.customer_name,
            contactPerson: this.customerForm.contact_person,
            address: this.customerForm.contact_address,
            customerType: this.customerForm.customer_type || 'enterprise',
            remark: this.customerForm.remark
          }

          const response = await CustomerApi.createCustomer(customerData)
          console.log('创建客户响应:', response)

          if (response && (response.success === true || response.code === 0)) {
            this.$message.success('客户创建成功')
            this.$router.push({ path: '/customer/list', query: { refresh: '1' } })
          } else {
            this.$message.error('客户创建失败：' + (response.message || '未知错误'))
          }
        })
      } catch (error) {
        if (error !== false) {
          console.error('保存失败:', error)
          this.$message.error('保存失败：' + (error.message || '网络错误'))
        }
      }
    },

    // 返回列表
    handleBack() {
      this.$router.push({ path: '/customer/list', query: { refresh: '1' } })
    }
  }
}
</script>

<style scoped>
.customer-add {
  padding: 20px;
}

.add-card {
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

.el-divider {
  margin: 20px 0;
}

.el-form-item {
  margin-bottom: 20px;
}
</style>
