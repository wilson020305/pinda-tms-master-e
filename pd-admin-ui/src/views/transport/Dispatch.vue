<template>
  <div class="dispatch">
    <el-card>
      <div slot="header">
        <span>调度管理</span>
      </div>
      
      <el-table :data="dispatchList" style="width: 100%" v-loading="loading">
        <el-table-column prop="taskCode" label="任务编码" width="180" align="center"></el-table-column>
        <el-table-column prop="taskName" label="任务名" width="200" align="center"></el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="priorityLevel" label="优先级" width="110" align="center"></el-table-column>
        <el-table-column prop="algorithmType" label="算法" width="160" align="center"></el-table-column>
        <el-table-column prop="executionDurationText" label="执行时长" width="120" align="center"></el-table-column>
        <el-table-column label="操作" width="160" align="center">
          <template slot-scope="scope">
            <el-button size="mini" @click="viewDetails(scope.row)">查看</el-button>
            <el-button size="mini" type="primary" @click="editDispatch(scope.row)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog title="分配车辆" :visible.sync="dispatchDialogVisible" width="600px">
      <el-form :model="dispatchForm" label-width="100px">
        <el-form-item label="订单号">
          <el-select v-model="dispatchForm.orderId" placeholder="请选择订单">
            <el-option v-for="order in availableOrders" :key="order.id" :label="order.orderNo" :value="order.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="司机">
          <el-select v-model="dispatchForm.driverId" placeholder="请选择司机">
            <el-option v-for="driver in availableDrivers" :key="driver.id" :label="driver.name" :value="driver.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="车辆">
          <el-select v-model="dispatchForm.vehicleId" placeholder="请选择车辆">
            <el-option v-for="vehicle in availableVehicles" :key="vehicle.id" :label="vehicle.plateNumber" :value="vehicle.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="预计出发时间">
          <el-date-picker v-model="dispatchForm.departureTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择出发时间"></el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dispatchDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmDispatch" :loading="submitLoading">确认分配</el-button>
      </div>
    </el-dialog>

    <!-- 查看调度详情对话框 -->
    <el-dialog title="调度详情" :visible.sync="viewDialogVisible" width="800px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="任务编码">{{ currentDispatch.taskCode }}</el-descriptions-item>
        <el-descriptions-item label="调度状态">
          <el-tag :type="getStatusType(currentDispatch.status)">{{ currentDispatch.status }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="任务名称">{{ currentDispatch.taskName }}</el-descriptions-item>
        <el-descriptions-item label="优先级">{{ currentDispatch.priorityLevel }}</el-descriptions-item>
        <el-descriptions-item label="算法">{{ currentDispatch.algorithmType }}</el-descriptions-item>
        <el-descriptions-item label="执行时长">{{ currentDispatch.executionDurationText }}</el-descriptions-item>
        <el-descriptions-item label="预计到达时间">{{ currentDispatch.estimatedTime || '-' }}</el-descriptions-item>
      </el-descriptions>
      
      <!-- 运输进度时间线 -->
      <div class="timeline-section">
        <h3>运输进度</h3>
        <el-timeline>
          <el-timeline-item
            v-for="(activity, index) in transportTimeline"
            :key="index"
            :timestamp="activity.timestamp"
            :type="activity.type"
            :color="activity.color"
          >
            {{ activity.content }}
          </el-timeline-item>
        </el-timeline>
      </div>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="viewDialogVisible = false">关闭</el-button>
        <el-button type="primary" @click="handleEditFromView">编辑调度</el-button>
      </div>
    </el-dialog>

    <!-- 编辑调度对话框 -->
    <el-dialog title="编辑调度" :visible.sync="editDialogVisible" width="600px" @close="handleEditDialogClose">
      <el-form :model="editForm" label-width="120px" :rules="editFormRules" ref="editForm">
        <el-form-item label="订单号">
          <el-input v-model="editForm.taskCode" disabled></el-input>
        </el-form-item>
        <el-form-item label="任务名">
          <el-input v-model="editForm.taskName" disabled></el-input>
        </el-form-item>
        <el-form-item label="调度状态" prop="status">
          <el-select v-model="editForm.status" placeholder="请选择状态">
            <el-option label="待处理" value="待处理"></el-option>
            <el-option label="运输中" value="运输中"></el-option>
            <el-option label="已完成" value="已完成"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="预计到达时间" prop="estimatedTime">
          <el-date-picker 
            v-model="editForm.estimatedTime" 
            type="datetime" 
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="选择预计到达时间"
            style="width: 100%"
          ></el-date-picker>
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveEdit" :loading="editLoading">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getDispatchList, createDispatch, updateDispatch, getAvailableOrders, getAvailableDrivers, getAvailableVehicles } from '@/api/transport'

export default {
  name: 'Dispatch',
  data() {
    return {
      loading: false,
      submitLoading: false,
      dispatchList: [],
      dispatchDialogVisible: false,
      viewDialogVisible: false,
      editDialogVisible: false,
      dispatchForm: {
        orderId: '',
        driverId: '',
        vehicleId: '',
        departureTime: ''
      },
      currentDispatch: {},
      editForm: {
        id: '',
        taskCode: '',
        taskName: '',
        status: '',
        estimatedTime: null
      },
      availableOrders: [],
      availableDrivers: [],
      availableVehicles: [],
      transportTimeline: [
        {
          content: '订单已确认',
          timestamp: '2025-01-14 09:00:00',
          type: 'primary',
          color: '#409eff'
        },
        {
          content: '车辆已分配',
          timestamp: '2025-01-14 10:30:00',
          type: 'success',
          color: '#67c23a'
        },
        {
          content: '货物装车完成',
          timestamp: '2025-01-14 11:00:00',
          type: 'success',
          color: '#67c23a'
        },
        {
          content: '车辆已出发',
          timestamp: '2025-01-14 11:30:00',
          type: 'warning',
          color: '#e6a23c'
        },
        {
          content: '运输中',
          timestamp: '2025-01-14 15:30:00',
          type: 'info',
          color: '#909399'
        }
      ],
      editLoading: false,
      editFormRules: {
        status: [
          { required: true, message: '请选择调度状态', trigger: 'change' }
        ],
        estimatedTime: [
          { required: true, message: '请选择预计到达时间', trigger: 'change' }
        ]
      }
    }
  },
  
  mounted() {
    this.loadDispatchList()
    this.loadAvailableData()
  },
  
  methods: {
    // 加载调度列表
    async loadDispatchList() {
      try {
        this.loading = true
        
        const response = await getDispatchList()
        console.log('调度列表响应:', response)

        if (response) {
          const payload = response.data && response.data.records ? response.data
            : (response.data && response.data.data ? response.data.data : response.data)
          const records = payload && payload.records
            ? payload.records
            : (payload && payload.items ? payload.items : (Array.isArray(payload) ? payload : []))

          this.dispatchList = records.map(item => ({
            id: item.id || item.taskId,
            taskCode: item.taskCode || `TASK-${item.id || item.taskId || ''}`,
            taskName: item.taskName || '-',
            status: this.normalizeStatus(item.status),
            priorityLevel: item.priorityLevel || 'MEDIUM',
            algorithmType: item.algorithmType || '-',
            executionDuration: item.executionDuration || 0,
            executionDurationText: this.formatDuration(item.executionDuration),
            estimatedTime: this.normalizeTime(item.endTime || item.estimatedTime)
          }))
        } else {
          this.dispatchList = []
          this.$message.info('暂无调度数据')
        }
      } catch (error) {
        console.error('加载调度列表失败:', error)
        this.$message.error('加载调度列表失败：' + (error.message || '网络错误'))
        this.dispatchList = []
      } finally {
        this.loading = false
      }
    },
    
    // 加载可用数据
    async loadAvailableData() {
      try {
        const [ordersResponse, driversResponse, vehiclesResponse] = await Promise.all([
          getAvailableOrders({ page: 1, size: 100 }),
          getAvailableDrivers(),
          getAvailableVehicles()
        ])

        this.availableOrders = this.normalizeOrders(ordersResponse)
        this.availableDrivers = this.normalizeDrivers(driversResponse)
        this.availableVehicles = this.normalizeVehicles(vehiclesResponse)
        
        console.log('可用数据加载完成:', {
          orders: this.availableOrders,
          drivers: this.availableDrivers,
          vehicles: this.availableVehicles
        })
        
      } catch (error) {
        console.error('加载可用数据失败:', error)
        this.$message.error('加载可用数据失败：' + (error.message || '网络错误'))
        // 清空数据，不使用默认数据
        this.availableOrders = []
        this.availableDrivers = []
        this.availableVehicles = []
      }
    },
    getStatusType(status) {
      const statusMap = {
        '待处理': 'warning',
        '运输中': 'primary',
        '已完成': 'success',
        '失败': 'danger',
        '已取消': 'info'
      }
      return statusMap[status] || 'info'
    },
    showDispatchDialog() {
      this.dispatchDialogVisible = true
      this.resetDispatchForm()
      this.loadAvailableData()
    },
    
    resetDispatchForm() {
      this.dispatchForm = {
        orderId: '',
        driverId: '',
        vehicleId: '',
        departureTime: ''
      }
    },
    viewDetails(row) {
      this.currentDispatch = { ...row }
      this.viewDialogVisible = true
    },
    editDispatch(row) {
      console.log('编辑调度被点击:', row)
      try {
        this.currentDispatch = { ...row }
        this.editForm = {
          id: row.id,
          taskCode: row.taskCode || '',
          taskName: row.taskName || '',
          status: row.status || '待处理',
          estimatedTime: row.estimatedTime === '-' ? null : (row.estimatedTime || null)
        }
        this.editDialogVisible = true
        console.log('编辑表单已设置:', this.editForm)
      } catch (error) {
        console.error('设置编辑表单失败:', error)
        this.$message.error('设置编辑表单失败')
      }
    },
    async confirmDispatch() {
      try {
        if (!this.dispatchForm.orderId || !this.dispatchForm.driverId || !this.dispatchForm.vehicleId || !this.dispatchForm.departureTime) {
          this.$message.warning('请填写完整的分配信息')
          return
        }
        
        this.submitLoading = true
        
        const response = await createDispatch(this.dispatchForm)
        console.log('创建调度响应:', response)
        
        if (response && response.data) {
          this.$message.success('车辆分配成功！')
          this.dispatchDialogVisible = false
          this.resetDispatchForm()
          // 重新加载调度列表
          this.loadDispatchList()
        }
      } catch (error) {
        console.error('车辆分配失败:', error)
        this.$message.error('车辆分配失败：' + (error.message || '未知错误'))
      } finally {
        this.submitLoading = false
      }
    },
    
    handleEditFromView() {
      console.log('从查看详情进入编辑模式:', this.currentDispatch)
      try {
        this.viewDialogVisible = false
        // 确保有数据后再调用编辑
        if (this.currentDispatch && this.currentDispatch.id) {
          this.editDispatch(this.currentDispatch)
        } else {
          this.$message.warning('没有可编辑的调度数据')
        }
      } catch (error) {
        console.error('进入编辑模式失败:', error)
        this.$message.error('进入编辑模式失败')
      }
    },
    
    async saveEdit() {
      console.log('开始保存编辑:', this.editForm)
      
      // 表单验证
      try {
        await this.$refs.editForm.validate()
      } catch (error) {
        console.log('表单验证失败:', error)
        this.$message.warning('请填写完整的调度信息')
        return
      }
      
      try {
        this.editLoading = true
        
        const payload = {
          status: this.editForm.status,
          estimatedTime: this.editForm.estimatedTime
        }
        const response = await updateDispatch(this.editForm.id, payload)

        if (response) {
          this.$message.success('调度信息更新成功！')
          this.editDialogVisible = false
          this.loadDispatchList()
        } else {
          this.$message.error('调度信息更新失败')
        }
      } catch (error) {
        console.error('保存调度信息失败:', error)
        this.$message.error('调度信息更新失败：' + (error.message || '未知错误'))
      } finally {
        this.editLoading = false
      }
    },
    
    // 编辑对话框关闭时的处理
    handleEditDialogClose() {
      console.log('编辑对话框关闭')
      // 重置表单验证状态
      if (this.$refs.editForm) {
        this.$refs.editForm.resetFields()
      }
    },
    
    // 重置编辑表单
    resetEditForm() {
      this.editForm = {
        id: '',
        taskCode: '',
        taskName: '',
        status: '待处理',
        estimatedTime: null
      }
      // 重置表单验证状态
      if (this.$refs.editForm) {
        this.$refs.editForm.resetFields()
      }
    },
    normalizeStatus(value) {
      if (!value) return '待处理'
      const upper = String(value).toUpperCase()
      if (upper === 'PENDING') return '待处理'
      if (upper === 'PROCESSING') return '运输中'
      if (upper === 'COMPLETED') return '已完成'
      if (upper === 'FAILED') return '失败'
      if (upper === 'CANCELLED') return '已取消'
      return String(value)
    },
    normalizeTime(value) {
      if (!value) return '-'
      if (typeof value === 'string') return value
      return value
    },
    formatDuration(seconds) {
      const num = Number(seconds || 0)
      if (!num) return '-'
      if (num < 60) return `${num}秒`
      return `${Math.floor(num / 60)}分钟`
    },
    extractArray(response) {
      const payload = response && response.data && response.data.data ? response.data.data : (response ? response.data : null)
      if (Array.isArray(payload)) return payload
      if (payload && Array.isArray(payload.items)) return payload.items
      if (payload && Array.isArray(payload.records)) return payload.records
      return []
    },
    normalizeOrders(response) {
      return this.extractArray(response).map(item => ({
        id: item.id || item.orderId || item.taskId || item.transportOrderId,
        orderNo: item.orderNo || item.taskNo || item.id || '-'
      })).filter(item => item.id)
    },
    normalizeDrivers(response) {
      return this.extractArray(response).map(item => ({
        id: item.id || item.driverId,
        name: item.name || item.driverName || `司机${item.id || ''}`
      })).filter(item => item.id)
    },
    normalizeVehicles(response) {
      return this.extractArray(response).map(item => ({
        id: item.id || item.vehicleId || item.truckId,
        plateNumber: item.plateNumber || item.licensePlate || item.truckNo || `车辆${item.id || ''}`
      })).filter(item => item.id)
    }
  }
}
</script>

<style scoped>
.dispatch {
  padding: 20px;
}
.dialog-footer {
  text-align: right;
}
.timeline-section {
  margin-top: 20px;
}
.timeline-section h3 {
  margin-bottom: 15px;
  color: #303133;
  font-size: 16px;
  font-weight: 600;
}
</style>
