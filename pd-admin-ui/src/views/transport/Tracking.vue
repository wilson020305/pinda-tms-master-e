<template>
  <div class="tracking">
    <el-card>
      <div slot="header">
        <span>在途跟踪</span>
        <el-button style="float: right" type="primary" @click="refreshTracking">刷新数据</el-button>
      </div>
      
      <el-table :data="trackingList" style="width: 100%">
        <el-table-column prop="orderNo" label="订单号" width="180" align="center"></el-table-column>
        <el-table-column prop="driverName" label="司机姓名" width="120" align="center"></el-table-column>
        <el-table-column prop="vehicleNo" label="车牌号" width="120" align="center"></el-table-column>
        <el-table-column prop="currentLocation" label="当前位置" width="200" align="center"></el-table-column>
        <el-table-column prop="status" label="运输状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="lastUpdateTime" label="最后更新时间" width="180" align="center"></el-table-column>
        <el-table-column label="操作" width="200" align="center">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="handleView(scope.row)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 轨迹查看对话框 -->
    <el-dialog title="运输轨迹" :visible.sync="trackingDialogVisible" width="800px">
      <div class="tracking-map">
        <div class="map-placeholder">
          <i class="el-icon-location"></i>
          <p>地图轨迹显示区域</p>
          <p>订单号: {{ currentTracking.orderNo }}</p>
          <p>路线: {{ currentTracking.route }}</p>
        </div>
      </div>
      <div class="tracking-timeline">
        <el-timeline>
          <el-timeline-item
            v-for="(activity, index) in trackingTimeline"
            :key="index"
            :timestamp="activity.timestamp"
            :type="activity.type">
            {{ activity.content }}
          </el-timeline-item>
        </el-timeline>
      </div>
    </el-dialog>

    <!-- 发送消息对话框 -->
    <el-dialog title="发送消息" :visible.sync="messageDialogVisible" width="500px">
      <el-form :model="messageForm" label-width="100px">
        <el-form-item label="接收人">
          <el-input v-model="messageForm.receiver" disabled></el-input>
        </el-form-item>
        <el-form-item label="消息内容">
          <el-input type="textarea" v-model="messageForm.content" :rows="4" placeholder="请输入消息内容"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="messageDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="sendTrackingMessage">发送</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Tracking',
  data() {
    return {
      trackingList: [
        {
          id: 1,
          orderNo: 'TMS20250114001',
          driverName: '王师傅',
          vehicleNo: '京A12345',
          currentLocation: '北京市朝阳区',
          status: '运输中',
          lastUpdateTime: '2025-01-14 15:30:00',
          route: '北京 → 上海'
        },
        {
          id: 2,
          orderNo: 'TMS20250114002',
          driverName: '李师傅',
          vehicleNo: '京B67890',
          currentLocation: '上海市浦东新区',
          status: '已到达',
          lastUpdateTime: '2025-01-14 14:00:00',
          route: '北京 → 广州'
        }
      ],
      trackingDialogVisible: false,
      messageDialogVisible: false,
      currentTracking: {},
      messageForm: {
        receiver: '',
        content: ''
      },
      trackingTimeline: []
    }
  },
  methods: {
    getStatusType(status) {
      const statusMap = {
        '运输中': 'primary',
        '已到达': 'success',
        '异常': 'danger'
      }
      return statusMap[status] || 'info'
    },
    refreshTracking() {
      this.$message.success('跟踪数据已刷新')
    },
    handleView(row) {
      this.currentTracking = row
      this.trackingDialogVisible = true
      this.loadLocus()
    },
    loadLocus() {
      this.trackingTimeline = [
        {
          timestamp: '2025-01-14 15:30:00',
          content: '车辆当前位置：北京市朝阳区',
          type: 'primary'
        },
        {
          timestamp: '2025-01-14 14:00:00',
          content: '车辆从北京出发',
          type: 'success'
        }
      ]
    },
    sendMessage(row) {
      this.messageForm.receiver = row.driverName
      this.messageDialogVisible = true
    },
    sendTrackingMessage() {
      if (!this.messageForm.content.trim()) {
        this.$message.warning('请输入消息内容')
        return
      }
      this.$message.success('消息发送成功！')
      this.messageDialogVisible = false
      this.messageForm.content = ''
    }
  }
}
</script>

<style scoped>
.tracking {
  padding: 20px;
}
.tracking-map {
  height: 300px;
  background: #f5f5f5;
  border-radius: 4px;
  margin-bottom: 20px;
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
.tracking-timeline {
  max-height: 300px;
  overflow-y: auto;
}
.dialog-footer {
  text-align: right;
}
</style>
