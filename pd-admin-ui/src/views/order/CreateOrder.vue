<template>
  <div class="create-order">
    <el-card>
      <div slot="header">
        <span>创建订单</span>
      </div>

      <el-steps :active="currentStep" finish-status="success" simple>
        <el-step title="发货人信息"></el-step>
        <el-step title="收货人信息"></el-step>
        <el-step title="货物信息"></el-step>
        <el-step title="价格计算"></el-step>
        <el-step title="确认下单"></el-step>
      </el-steps>

      <div v-show="currentStep === 0" class="step-content">
        <h3>发货人信息</h3>
        <el-form :model="orderForm.sender" label-width="120px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="发货人姓名">
                <el-input v-model="orderForm.sender.name"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="联系电话">
                <el-input v-model="orderForm.sender.phone"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="详细地址">
                <el-input v-model="orderForm.sender.address"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </div>

      <div v-show="currentStep === 1" class="step-content">
        <h3>收货人信息</h3>
        <el-form :model="orderForm.receiver" label-width="120px">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="收货人姓名">
                <el-input v-model="orderForm.receiver.name"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="联系电话">
                <el-input v-model="orderForm.receiver.phone"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="详细地址">
                <el-input v-model="orderForm.receiver.address"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </div>

      <div v-show="currentStep === 2" class="step-content">
        <h3>货物信息</h3>
        <el-form label-width="100px">
          <div class="cargo-list">
            <div class="cargo-row" v-for="(item, idx) in orderForm.cargoList" :key="idx">
              <el-row :gutter="10">
                <el-col :span="6">
                  <el-form-item label="名称">
                    <el-input v-model="item.name" placeholder="请输入货物名称" @input="recalcTotals" />
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="类型">
                    <el-select v-model="item.type" placeholder="请选择">
                      <el-option label="普通货物" value="normal" />
                      <el-option label="易碎品" value="fragile" />
                      <el-option label="液体" value="liquid" />
                    </el-select>
                  </el-form-item>
                </el-col>
                <el-col :span="4">
                  <el-form-item label="重量(kg)">
                    <el-input-number v-model="item.weight" :min="0" :precision="2" :step="0.1" style="width:100%" @change="recalcTotals" />
                  </el-form-item>
                </el-col>
                <el-col :span="4">
                  <el-form-item label="体积(m³)">
                    <el-input-number v-model="item.volume" :min="0" :precision="3" :step="0.001" style="width:100%" @change="recalcTotals" />
                  </el-form-item>
                </el-col>
                <el-col :span="4">
                  <el-form-item label="件数">
                    <el-input-number v-model="item.quantity" :min="1" :step="1" style="width:100%" @change="recalcTotals" />
                  </el-form-item>
                </el-col>
              </el-row>
              <div class="cargo-actions">
                <el-button type="text" @click="removeCargo(idx)" v-if="orderForm.cargoList.length > 1">移除</el-button>
              </div>
              <el-divider />
            </div>
            <el-button type="primary" plain icon="el-icon-plus" @click="addCargo">添加货物</el-button>
          </div>
          <el-alert type="info" :closable="false" show-icon title="合计" :description="`重量 ${orderForm.totals.weight} kg，体积 ${orderForm.totals.volume} m³，件数 ${orderForm.totals.quantity}`" />
        </el-form>
      </div>

      <div v-show="currentStep === 3" class="step-content">
        <h3>价格计算</h3>
        <el-card class="price-card">
          <div class="price-item">
            <span>基础运费: ¥50</span>
          </div>
          <div class="price-item">
            <span>重量附加费: ¥{{ orderForm.totals.weight * 2 }}</span>
          </div>
          <div class="price-item">
            <span>体积附加费: ¥{{ orderForm.totals.volume * 100 }}</span>
          </div>
          <el-divider></el-divider>
          <div class="price-item total">
            <span>总计: ¥{{ 50 + orderForm.totals.weight * 2 + orderForm.totals.volume * 100 }}</span>
          </div>
        </el-card>
      </div>

      <div v-show="currentStep === 4" class="step-content">
        <h3>确认下单</h3>
        <el-card>
          <p>发货人: {{ orderForm.sender.name }} - {{ orderForm.sender.phone }}</p>
          <p>收货人: {{ orderForm.receiver.name }} - {{ orderForm.receiver.phone }}</p>
          <p>货物: {{ orderForm.cargoList.map(c=>c.name).filter(Boolean).join('、') || '—' }} - {{ orderForm.totals.weight }}kg</p>
          <p>总价: ¥{{ totalAmount }}</p>
        </el-card>
      </div>

      <div class="step-actions">
        <el-button v-if="currentStep > 0" @click="prevStep">上一步</el-button>
        <el-button v-if="currentStep < 4" type="primary" @click="nextStep">下一步</el-button>
        <el-button v-if="currentStep === 4" type="success" @click="submitOrder" :loading="submitting">
          {{ submitting ? '创建中...' : '确认下单' }}
        </el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import request from '@/utils/request'

export default {
  name: 'CreateOrder',
  data() {
    return {
      currentStep: 0,
      submitting: false,
      orderForm: {
        sender: { name: '', phone: '', address: '' },
        receiver: { name: '', phone: '', address: '' },
        cargoList: [ { name: '', type: 'normal', weight: 0, volume: 0, quantity: 1 } ],
        totals: { weight: 0, volume: 0, quantity: 1 }
      }
    }
  },
  methods: {
    nextStep() {
      this.currentStep++
    },
    prevStep() {
      this.currentStep--
    },

    // 货物行操作
    addCargo() {
      this.orderForm.cargoList.push({ name: '', type: 'normal', weight: 0, volume: 0, quantity: 1 })
      this.recalcTotals()
    },
    removeCargo(idx) {
      if (this.orderForm.cargoList.length > 1) {
        this.orderForm.cargoList.splice(idx, 1)
        this.recalcTotals()
      }
    },
    recalcTotals() {
      const list = this.orderForm.cargoList || []
      const weight = list.reduce((s, c) => s + (Number(c.weight) || 0), 0)
      const volume = list.reduce((s, c) => s + (Number(c.volume) || 0), 0)
      const quantity = list.reduce((s, c) => s + (Number(c.quantity) || 0), 0)
      this.orderForm.totals = { weight, volume, quantity }
    },
    async submitOrder() {
      try {
        this.submitting = true

        // 构建订单数据 - 根据OrderDTO格式
        const orderData = {
          // 基本信息
          orderType: 1, // 1-同城订单，2-城际订单
          pickupType: 1, // 1-上门取件，2-到店取件
          paymentMethod: 1, // 1-预结，2-到付
          paymentStatus: 1, // 1-未付，2-已付

          // 发货人信息
          senderName: this.orderForm.sender.name,
          senderPhone: this.orderForm.sender.phone,
          senderAddress: this.orderForm.sender.address,
          senderProvinceId: '110000', // 默认北京
          senderCityId: '110100',
          senderCountyId: '110101',

          // 收货人信息
          receiverName: this.orderForm.receiver.name,
          receiverPhone: this.orderForm.receiver.phone,
          receiverAddress: this.orderForm.receiver.address,
          receiverProvinceId: '310000', // 默认上海
          receiverCityId: '310100',
          receiverCountyId: '310101',

          // 货物信息（多件汇总适配后端单货物字段）
          cargoDescription: this.orderForm.cargoList.map(c => c.name).filter(Boolean).join('、'),
          cargoType: (this.orderForm.cargoList[0] && this.orderForm.cargoList[0].type) || 'normal',
          weight: Number(this.orderForm.totals.weight || 0.1),
          volume: Number(this.orderForm.totals.volume || 0.01),
          quantity: Number(this.orderForm.totals.quantity || 1),

          // 费用信息
          amount: 50.0, // 默认金额，实际应该计算

          // 其他信息
          status: 1, // 1-待处理状态
          memberId: 'DEFAULT_MEMBER', // 默认会员ID，实际应该从登录用户获取
          remark: '前端创建订单',
          createUser: 'admin',
          updateUser: 'admin'
        }

        // 调用API创建订单
        const response = await request.post('/order/create', orderData)

        if (response && response.code === 0) {
          this.$message.success('订单创建成功！')

          // 重置表单
          this.resetForm()

          // 跳转到订单管理页面并刷新
          this.$router.push('/order/list').then(() => {
            // 通知订单列表页面刷新数据
            this.$nextTick(() => {
              this.$bus && this.$bus.$emit('refreshOrderList')
            })
          })
        } else {
          this.$message.error(response?.message || '订单创建失败')
        }
      } catch (error) {
        console.error('创建订单失败:', error)
        this.$message.error('创建订单失败: ' + (error.message || '网络错误'))
      } finally {
        this.submitting = false
      }
    },

    // 重置表单
    resetForm() {
      this.currentStep = 0
      this.orderForm = {
        sender: { name: '', phone: '', address: '' },
        receiver: { name: '', phone: '', address: '' },
        cargo: { name: '', type: '', weight: 0, volume: 0, quantity: 1 }
      }
    }
  }
}
</script>

<style scoped>
.create-order {
  padding: 20px;
}
.step-content {
  margin: 20px 0;
  min-height: 300px;
}
.step-actions {
  text-align: center;
  margin-top: 20px;
}
.price-card {
  max-width: 400px;
}
.price-item {
  margin: 10px 0;
}
.total {
  font-weight: bold;
  color: #409EFF;
}
</style>
