<template>
  <div class="order-detail" v-loading="loading" element-loading-text="正在加载订单详情...">
    <el-card>
      <div slot="header">
        <span>订单详情</span>
        <el-button style="float: right" @click="$router.go(-1)">返回</el-button>
      </div>
      
      <el-row :gutter="20">
        <el-col :span="12">
          <el-card class="detail-card">
            <div slot="header">
              <span>基本信息</span>
            </div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="订单号">{{ orderInfo.orderNo }}</el-descriptions-item>
              <el-descriptions-item label="订单状态">
                <el-tag :type="getStatusType(orderInfo.status)">{{ orderInfo.status }}</el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="创建时间">{{ orderInfo.createTime }}</el-descriptions-item>
              <el-descriptions-item label="预计送达">{{ orderInfo.estimatedDelivery }}</el-descriptions-item>
              <el-descriptions-item label="订单金额">¥{{ orderInfo.totalAmount }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
        
        <el-col :span="12">
          <el-card class="detail-card">
            <div slot="header">
              <span>货物信息</span>
            </div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="货物类型">{{ orderInfo.cargoType || '未填写' }}</el-descriptions-item>
              <el-descriptions-item label="货物名称">{{ orderInfo.cargoDescription || '未填写' }}</el-descriptions-item>
              <el-descriptions-item label="重量">{{ formatWeight(orderInfo.weight) }}</el-descriptions-item>
              <el-descriptions-item label="体积">{{ formatVolume(orderInfo.volume) }}</el-descriptions-item>
              <el-descriptions-item label="数量">{{ orderInfo.quantity || 0 }} 件</el-descriptions-item>
              <el-descriptions-item label="特殊要求">{{ orderInfo.specialRequirements || '无特殊要求' }}</el-descriptions-item>
              <!-- 临时调试信息 -->
              <el-descriptions-item label="调试信息" style="background-color: #f0f0f0;">
                <div style="font-size: 11px; color: #666; max-height: 300px; overflow-y: auto;">
                  <div><strong>映射后数据:</strong></div>
                  <div>cargoType: "{{ orderInfo.cargoType }}"</div>
                  <div>cargoDescription: "{{ orderInfo.cargoDescription }}"</div>
                  <div>weight: {{ orderInfo.weight }}</div>
                  <div>volume: {{ orderInfo.volume }}</div>
                  <div>quantity: {{ orderInfo.quantity }}</div>
                  <div>specialRequirements: "{{ orderInfo.specialRequirements }}"</div>
                  <hr style="margin: 5px 0;">
                  <div><strong>原始API数据 (货物相关字段):</strong></div>
                  <div v-if="rawOrderData">
                    <div>cargoType: "{{ rawOrderData.cargoType }}"</div>
                    <div>cargoDescription: "{{ rawOrderData.cargoDescription }}"</div>
                    <div>weight: {{ rawOrderData.weight }}</div>
                    <div>volume: {{ rawOrderData.volume }}</div>
                    <div>quantity: {{ rawOrderData.quantity }}</div>
                    <div>specialRequirements: "{{ rawOrderData.specialRequirements }}"</div>
                  </div>
                  <div v-else>原始数据未加载</div>
                  <hr style="margin: 5px 0;">
                  <div><strong>完整原始数据:</strong></div>
                  <pre style="white-space: pre-wrap; font-size: 9px;">{{ JSON.stringify(rawOrderData, null, 2) }}</pre>
                </div>
              </el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row :gutter="20" style="margin-top: 20px;">
        <el-col :span="12">
          <el-card class="detail-card">
            <div slot="header">
              <span>发货人信息</span>
            </div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="姓名">{{ orderInfo.sender.name }}</el-descriptions-item>
              <el-descriptions-item label="电话">{{ orderInfo.sender.phone }}</el-descriptions-item>
              <el-descriptions-item label="地址">{{ orderInfo.sender.address }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
        
        <el-col :span="12">
          <el-card class="detail-card">
            <div slot="header">
              <span>收货人信息</span>
            </div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="姓名">{{ orderInfo.receiver.name }}</el-descriptions-item>
              <el-descriptions-item label="电话">{{ orderInfo.receiver.phone }}</el-descriptions-item>
              <el-descriptions-item label="地址">{{ orderInfo.receiver.address }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">
              <span>费用明细</span>
            </div>
            <el-table :data="feeDetails" style="width: 100%">
              <el-table-column prop="feeType" label="费用类型" width="200"></el-table-column>
              <el-table-column prop="amount" label="金额" width="150">
                <template slot-scope="scope">
                  ¥{{ scope.row.amount }}
                </template>
              </el-table-column>
              <el-table-column prop="description" label="说明" width="300"></el-table-column>
            </el-table>
            <div class="fee-total">
              <span>总计: ¥{{ orderInfo.totalAmount }}</span>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">
              <span>操作记录</span>
            </div>
            <el-timeline>
              <el-timeline-item
                v-for="(activity, index) in orderActivities"
                :key="index"
                :timestamp="activity.timestamp"
                :type="activity.type">
                {{ activity.content }}
              </el-timeline-item>
            </el-timeline>
          </el-card>
        </el-col>
      </el-row>
      
      <div class="action-buttons">
        <el-button type="primary" @click="editOrder">编辑订单</el-button>
        <el-button type="success" @click="shipOrder" v-if="orderInfo.status === '待发货'">发货</el-button>
        <el-button type="warning" @click="cancelOrder" v-if="orderInfo.status === '待发货'">取消订单</el-button>
        <el-button @click="printOrder">打印订单</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { getOrderDetail } from '@/api/order'

export default {
  name: 'OrderDetail',
  props: {
    orderId: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      loading: false,
      rawOrderData: null, // 存储原始API响应数据
      orderInfo: {
        orderNo: '',
        status: '',
        createTime: '',
        estimatedDelivery: '',
        totalAmount: 0,
        cargoType: '',
        cargoDescription: '',
        weight: 0,
        volume: 0,
        sender: {
          name: '',
          phone: '',
          address: ''
        },
        receiver: {
          name: '',
          phone: '',
          address: ''
        }
      },
      feeDetails: [
        { feeType: '基础运费', amount: 50.00, description: '基础运输费用' },
        { feeType: '重量附加费', amount: 55.00, description: '按重量计算的附加费' },
        { feeType: '体积附加费', amount: 40.00, description: '按体积计算的附加费' },
        { feeType: '保险费', amount: 5.00, description: '货物运输保险费用' }
      ],
      orderActivities: [
        {
          timestamp: '2025-01-14 10:00:00',
          content: '订单创建成功',
          type: 'success'
        },
        {
          timestamp: '2025-01-14 10:05:00',
          content: '订单审核通过',
          type: 'primary'
        },
        {
          timestamp: '2025-01-14 10:10:00',
          content: '等待发货',
          type: 'info'
        }
      ]
    }
  },
  mounted() {
    console.log('🔍 OrderDetail组件mounted, orderId:', this.orderId)
    console.log('🔍 OrderDetail组件mounted, typeof orderId:', typeof this.orderId)
    console.log('🔍 OrderDetail组件mounted, props:', this.$props)
    if (this.orderId) {
      this.loadOrderDetail()
    } else {
      console.error('❌ orderId is empty or undefined!')
    }
  },
  watch: {
    orderId: {
      handler(newVal, oldVal) {
        console.log('🔍 orderId changed from', oldVal, 'to', newVal)
        if (newVal) {
          this.loadOrderDetail()
        }
      },
      immediate: true
    }
  },
  methods: {
    // 加载订单详情
    async loadOrderDetail() {
      if (!this.orderId) {
        this.$message.error('订单ID不能为空')
        return
      }

      try {
        this.loading = true
        console.log('正在获取订单详情:', this.orderId)
        
        const response = await getOrderDetail(this.orderId)
        console.log('📥 订单详情API完整响应:', response)
        console.log('📊 响应数据结构:', response?.data)
        
        if (response && response.data) {
          this.rawOrderData = response.data // 保存原始数据
          this.mapOrderData(response.data)
          console.log('✅ 数据映射完成，当前orderInfo:', this.orderInfo)
        } else {
          console.error('❌ API响应格式错误:', response)
          this.$message.error('获取订单详情失败')
        }
      } catch (error) {
        console.error('获取订单详情失败:', error)
        this.$message.error('获取订单详情失败：' + (error.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },

    // 映射订单数据
    mapOrderData(order) {
      console.log('🔍 映射订单数据 - 完整原始数据:', order)
      console.log('🔍 货物相关字段:', {
        cargoType: order.cargoType,
        cargoDescription: order.cargoDescription,
        weight: order.weight,
        volume: order.volume,
        quantity: order.quantity,
        specialRequirements: order.specialRequirements,
        amount: order.amount
      })
      
      this.orderInfo = {
        orderNo: order.orderNo || order.id || '未知订单号',
        status: this.mapBackendStatus(order.status),
        createTime: this.formatTime(order.createTime),
        estimatedDelivery: this.formatTime(order.expectedDeliveryTime),
        totalAmount: this.formatAmount(order.amount),
        cargoType: order.cargoType || '',
        cargoDescription: order.cargoDescription || '',
        weight: order.weight || 0,
        volume: order.volume || 0,
        quantity: order.quantity || 0,
        specialRequirements: order.specialRequirements || '',
        sender: {
          name: order.senderName || '',
          phone: order.senderPhone || '',
          address: order.senderAddress || ''
        },
        receiver: {
          name: order.receiverName || '',
          phone: order.receiverPhone || '',
          address: order.receiverAddress || ''
        }
      }
      
      console.log('✅ 映射后的订单信息:', this.orderInfo)
      console.log('🎯 货物信息映射结果:', {
        cargoType: this.orderInfo.cargoType,
        cargoDescription: this.orderInfo.cargoDescription,
        weight: this.orderInfo.weight,
        volume: this.orderInfo.volume,
        quantity: this.orderInfo.quantity,
        specialRequirements: this.orderInfo.specialRequirements
      })
    },

    // 格式化重量
    formatWeight(weight) {
      if (!weight || weight === 0) return '未填写'
      return `${weight}kg`
    },

    // 格式化体积
    formatVolume(volume) {
      if (!volume || volume === 0) return '未填写'
      return `${volume}m³`
    },



    // 格式化金额
    formatAmount(amount) {
      if (!amount && amount !== 0) return '0.00'
      const num = parseFloat(amount)
      if (isNaN(num)) return '0.00'
      return num.toFixed(2)
    },

    // 格式化时间
    formatTime(time) {
      if (!time) return '未设置'
      try {
        return new Date(time).toLocaleString()
      } catch (e) {
        return time.toString()
      }
    },

    // 将后端状态映射为前端状态
    mapBackendStatus(backendStatus) {
      if (typeof backendStatus === 'number') {
        const statusMap = {
          1: '待确认',
          2: '已确认', 
          3: '运输中',
          4: '已送达',
          5: '已取消'
        }
        return statusMap[backendStatus] || '未知状态'
      }
      return backendStatus || '未知状态'
    },
    getStatusType(status) {
      const statusMap = {
        '待确认': 'info',
        '已确认': 'warning', 
        '运输中': 'primary',
        '已送达': 'success',
        '已取消': 'danger',
        '待发货': 'warning'
      }
      return statusMap[status] || 'info'
    },
    editOrder() {
      this.$message.info('编辑订单功能')
    },
    shipOrder() {
      this.$confirm('确认发货？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.orderInfo.status = '运输中'
        this.$message.success('发货成功！')
      })
    },
    cancelOrder() {
      this.$confirm('确认取消订单？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.orderInfo.status = '已取消'
        this.$message.success('订单已取消！')
      })
    },
    printOrder() {
      this.$message.success('订单打印功能')
    }
  }
}
</script>

<style scoped>
.order-detail {
  padding: 20px;
}
.detail-card {
  margin-bottom: 20px;
}
.fee-total {
  text-align: right;
  margin-top: 20px;
  font-size: 18px;
  font-weight: bold;
  color: #409EFF;
}
.action-buttons {
  text-align: center;
  margin-top: 30px;
}
.action-buttons .el-button {
  margin: 0 10px;
}
</style>
