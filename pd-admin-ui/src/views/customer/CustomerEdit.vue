<template>
  <div class="customer-edit">
    <el-card class="form-card">
      <div slot="header" class="card-header">
        <span>编辑客户</span>
      </div>
      
      <el-form 
        :model="customerForm" 
        :rules="rules" 
        ref="customerForm" 
        label-width="100px"
        v-loading="loading">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户名称" prop="name">
              <el-input v-model="customerForm.name" placeholder="请输入客户名称"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户类型" prop="type">
              <el-select v-model="customerForm.type" placeholder="请选择客户类型">
                <el-option label="个人客户" value="personal"></el-option>
                <el-option label="企业客户" value="enterprise"></el-option>
                <el-option label="VIP客户" value="vip"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="联系人" prop="contactPerson">
              <el-input v-model="customerForm.contactPerson" placeholder="请输入联系人姓名"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="phone">
              <el-input v-model="customerForm.phone" placeholder="请输入联系电话"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="customerForm.email" placeholder="请输入邮箱地址"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="传真" prop="fax">
              <el-input v-model="customerForm.fax" placeholder="请输入传真号码"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="详细地址" prop="address">
          <el-input 
            v-model="customerForm.address" 
            type="textarea" 
            :rows="3" 
            placeholder="请输入详细地址">
          </el-input>
        </el-form-item>
        
        <el-form-item label="备注" prop="remark">
          <el-input 
            v-model="customerForm.remark" 
            type="textarea" 
            :rows="3" 
            placeholder="请输入备注信息">
          </el-input>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">保存</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import CustomerApi from '@/api/Customer'

export default {
  name: 'CustomerEdit',
  data() {
    return {
      customerForm: {
        name: '',
        type: '',
        contactPerson: '',
        phone: '',
        email: '',
        fax: '',
        address: '',
        remark: ''
      },
      rules: {
        name: [
          { required: true, message: '请输入客户名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择客户类型', trigger: 'change' }
        ],
        contactPerson: [
          { required: true, message: '请输入联系人姓名', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' }
        ]
      },
      loading: false,
      submitting: false
    }
  },
  
  mounted() {
    this.loadCustomerDetail()
  },
  
  methods: {
    // 加载客户详情
    async loadCustomerDetail() {
      const customerId = this.$route.params.id
      if (!customerId) {
        this.$message.error('客户ID不能为空')
        this.handleCancel()
        return
      }
      
      this.loading = true
      try {
        const response = await CustomerApi.getCustomerDetail(customerId)
        if (response && response.data) {
          this.customerForm = {
            id: response.data.id,
            name: response.data.customerName || response.data.customer_name || '',
            type: response.data.customerType || response.data.customer_type || 'enterprise',
            contactPerson: response.data.contactPerson || response.data.contact_person || '',
            phone: response.data.phone || response.data.contact_phone || '',
            email: response.data.email || response.data.contact_email || '',
            fax: response.data.fax || '',
            address: response.data.address || response.data.contact_address || '',
            remark: response.data.remark || ''
          }
        }
      } catch (error) {
        console.error('加载客户详情失败:', error)
        this.$message.error('加载客户详情失败')
      } finally {
        this.loading = false
      }
    },
    
    // 提交表单
    async handleSubmit() {
      this.$refs.customerForm.validate(async (valid) => {
        if (valid) {
          this.submitting = true
          try {
            const payload = {
              customerName: this.customerForm.name,
              customerType: this.customerForm.type,
              contactPerson: this.customerForm.contactPerson,
              phone: this.customerForm.phone,
              email: this.customerForm.email,
              address: this.customerForm.address,
              remark: this.customerForm.remark
            }
            await CustomerApi.updateCustomer(this.customerForm.id, payload)
            this.$message.success('客户更新成功')
            this.$router.push({ path: '/customer/list', query: { refresh: '1' } })
          } catch (error) {
            console.error('更新失败:', error)
            this.$message.error('更新失败')
          } finally {
            this.submitting = false
          }
        }
      })
    },
    
    // 取消
    handleCancel() {
      this.$router.go(-1)
    }
  }
}
</script>

<style scoped>
.customer-edit {
  padding: 20px;
}

.form-card {
  max-width: 800px;
  margin: 0 auto;
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}
</style>
