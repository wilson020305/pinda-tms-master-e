<template>
  <div class="order-tracking">
    <el-card>
      <div slot="header">
        <span>订单跟踪</span>
        <el-button style="float: right" @click="$router.go(-1)">返回</el-button>
      </div>
      
      <el-row :gutter="20">
        <el-col :span="8">
          <el-card class="info-card">
            <div slot="header">
              <span>订单信息</span>
            </div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="订单号">{{ orderInfo.orderNo }}</el-descriptions-item>
              <el-descriptions-item label="订单状态">
                <el-tag :type="getStatusType(orderInfo.status)">{{ orderInfo.status }}</el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="发货人">{{ orderInfo.sender }}</el-descriptions-item>
              <el-descriptions-item label="收货人">{{ orderInfo.receiver }}</el-descriptions-item>
              <el-descriptions-item label="货物">{{ orderInfo.cargo }}</el-descriptions-item>
            </el-descriptions>
          </el-card>
        </el-col>
        
        <el-col :span="16">
          <el-card class="map-card">
            <div slot="header">
              <span>运输轨迹</span>
              <el-button style="float: right" size="mini" @click="refreshTracking">刷新</el-button>
            </div>
            <div class="map-container">
              <div class="map-placeholder">
                <i class="el-icon-location"></i>
                <p>地图轨迹显示区域</p>
                <p>订单号: {{ orderInfo.orderNo }}</p>
                <p>当前状态: {{ orderInfo.status }}</p>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">
              <span>跟踪记录</span>
            </div>
            <el-timeline>
              <el-timeline-item
                v-for="(tracking, index) in trackingRecords"
                :key="index"
                :timestamp="tracking.timestamp"
                :type="tracking.type"
                :color="tracking.color">
                <div class="tracking-content">
                  <div class="tracking-title">{{ tracking.title }}</div>
                  <div class="tracking-description">{{ tracking.description }}</div>
                  <div class="tracking-location" v-if="tracking.location">
                    <i class="el-icon-location"></i>
                    {{ tracking.location }}
                  </div>
                </div>
              </el-timeline-item>
            </el-timeline>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">
              <span>运输信息</span>
            </div>
            <el-row :gutter="20">
              <el-col :span="8">
                <div class="transport-info">
                  <div class="info-label">司机信息</div>
                  <div class="info-value">{{ transportInfo.driver }}</div>
                  <div class="info-phone">{{ transportInfo.driverPhone }}</div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="transport-info">
                  <div class="info-label">车辆信息</div>
                  <div class="info-value">{{ transportInfo.vehicle }}</div>
                  <div class="info-phone">{{ transportInfo.vehicleNo }}</div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="transport-info">
                  <div class="info-label">预计到达</div>
                  <div class="info-value">{{ transportInfo.estimatedArrival }}</div>
                  <div class="info-phone">{{ transportInfo.remainingTime }}</div>
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
      </el-row>
      
      <div class="action-buttons">
        <el-button type="primary" @click="contactDriver">联系司机</el-button>
        <el-button type="success" @click="updateStatus">更新状态</el-button>
        <el-button @click="sendNotification">发送通知</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'OrderTracking',
  data() {
    return {
      orderInfo: {
        orderNo: 'TMS20250114001',
        status: '运输中',
        sender: '张三',
        receiver: '李四',
        cargo: '电子产品'
      },
      trackingRecords: [
        {
          timestamp: '2025-01-14 15:30:00',
          title: '车辆在途',
          description: '车辆正在运输途中，预计2小时后到达目的地',
          location: '北京市朝阳区建国路',
          type: 'primary',
          color: '#409EFF'
        },
        {
          timestamp: '2025-01-14 14:00:00',
          title: '车辆出发',
          description: '车辆已从发货点出发，开始运输',
          location: '北京市朝阳区发货点',
          type: 'success',
          color: '#67C23A'
        },
        {
          timestamp: '2025-01-14 13:30:00',
          title: '货物装车',
          description: '货物已装车完成，准备出发',
          location: '北京市朝阳区仓库',
          type: 'info',
          color: '#909399'
        },
        {
          timestamp: '2025-01-14 13:00:00',
          title: '司机到达',
          description: '司机已到达装货点',
          location: '北京市朝阳区仓库',
          type: 'info',
          color: '#909399'
        },
        {
          timestamp: '2025-01-14 10:00:00',
          title: '订单创建',
          description: '订单创建成功，等待发货',
          location: '系统',
          type: 'success',
          color: '#67C23A'
        }
      ],
      transportInfo: {
        driver: '王师傅',
        driverPhone: '13800138000',
        vehicle: '厢式货车',
        vehicleNo: '京A12345',
        estimatedArrival: '2025-01-14 17:30:00',
        remainingTime: '约2小时'
      }
    }
  },
  methods: {
    getStatusType(status) {
      const statusMap = {
        '待发货': 'warning',
        '运输中': 'primary',
        '已送达': 'success',
        '已取消': 'info'
      }
      return statusMap[status] || 'info'
    },
    refreshTracking() {
      this.$message.success('跟踪信息已刷新')
    },
    contactDriver() {
      this.$message.info('联系司机功能')
    },
    updateStatus() {
      this.$message.info('更新状态功能')
    },
    sendNotification() {
      this.$message.success('通知发送成功！')
    }
  }
}
</script>

<style scoped>
.order-tracking {
  padding: 20px;
}
.info-card {
  margin-bottom: 20px;
}
.map-card {
  margin-bottom: 20px;
}
.map-container {
  height: 300px;
  background: #f5f5f5;
  border-radius: 4px;
}
.map-placeholder {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #909399;
}
.map-placeholder i {
  font-size: 48px;
  margin-bottom: 10px;
}
.tracking-content {
  padding: 10px 0;
}
.tracking-title {
  font-weight: bold;
  margin-bottom: 5px;
}
.tracking-description {
  color: #606266;
  margin-bottom: 5px;
}
.tracking-location {
  color: #909399;
  font-size: 12px;
}
.tracking-location i {
  margin-right: 5px;
}
.transport-info {
  text-align: center;
  padding: 20px;
  background: #f5f5f5;
  border-radius: 4px;
}
.info-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
}
.info-value {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}
.info-phone {
  font-size: 12px;
  color: #909399;
}
.action-buttons {
  text-align: center;
  margin-top: 30px;
}
.action-buttons .el-button {
  margin: 0 10px;
}
</style>
