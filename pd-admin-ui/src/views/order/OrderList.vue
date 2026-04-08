<template>
  <div class="order-list">
    <!-- 搜索和筛选区域 -->
    <el-card class="search-card">
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="订单号">
          <el-input v-model="searchForm.orderNo" placeholder="请输入订单号" clearable></el-input>
        </el-form-item>
        <el-form-item label="客户名称">
          <el-input v-model="searchForm.customerName" placeholder="请输入客户名称" clearable></el-input>
        </el-form-item>
        <el-form-item label="订单状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="待确认" value="pending"></el-option>
            <el-option label="已确认" value="confirmed"></el-option>
            <el-option label="运输中" value="in_transit"></el-option>
            <el-option label="已送达" value="delivered"></el-option>
            <el-option label="已取消" value="cancelled"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="创建时间">
          <el-date-picker
            v-model="searchForm.dateRange"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
            style="width: 280px;">
          </el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 操作按钮区域 -->
    <el-card class="action-card">
      <div class="action-buttons">
        <el-button type="primary" @click="handleCreateOrder" v-has-action="'order.create'">
          <i class="el-icon-plus"></i> 新建订单
        </el-button>
        <el-button type="success" @click="handleBatchConfirm" :disabled="!hasSelected" v-has-action="'order.batch.confirm'">
          <i class="el-icon-check"></i> 批量确认
        </el-button>
        <el-button type="warning" @click="handleBatchDispatch" :disabled="!hasSelected" v-has-action="'order.batch.dispatch'">
          <i class="el-icon-truck"></i> 批量调度
        </el-button>
        <el-button type="info" @click="handleExport" v-has-action="'order.export'">
          <i class="el-icon-download"></i> 导出数据
        </el-button>
      </div>
    </el-card>

    <!-- 订单列表表格 -->
    <el-card class="table-card">
      <el-table
        :data="orderList"
        @selection-change="handleSelectionChange"
        v-loading="loading"
        stripe
        border>
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column prop="orderNo" label="订单号" width="180" align="center">
          <template slot-scope="scope">
            <el-link type="primary" @click="handleViewDetail(scope.row)">
              {{ scope.row.orderNo }}
            </el-link>
          </template>
        </el-table-column>
        <el-table-column prop="customerName" label="客户名称" width="150" align="center"></el-table-column>
        <el-table-column prop="senderName" label="发货人" width="120" align="center"></el-table-column>
        <el-table-column prop="receiverName" label="收货人" width="120" align="center"></el-table-column>
        <el-table-column prop="cargoName" label="货物名称" width="150" align="center"></el-table-column>
        <el-table-column prop="totalAmount" label="金额" width="120" align="center">
          <template slot-scope="scope">
            <span class="amount">¥{{ scope.row.totalAmount }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center"></el-table-column>
        <el-table-column label="操作" width="220" fixed="right" align="center">
          <template slot-scope="scope">
            <div class="operation-buttons">
              <!-- 查看按钮 - 始终显示 -->
              <el-button 
                size="mini" 
                type="info" 
                @click="handleViewDetail(scope.row)"
                icon="el-icon-view"
                class="operation-btn view-btn"
                title="查看订单详情"
              >查看</el-button>
              
              <!-- 编辑按钮 - 根据状态显示不同样式 -->
              <el-button 
                size="mini" 
                :type="canEdit(scope.row.status) ? 'primary' : 'info'"
                @click="canEdit(scope.row.status) ? handleEdit(scope.row) : null"
                icon="el-icon-edit"
                class="operation-btn edit-btn"
                :class="{ 'disabled-btn': !canEdit(scope.row.status) }"
                :disabled="!canEdit(scope.row.status)"
                v-has-action="'order.edit'"
                title="编辑订单"
              >编辑</el-button>
              
              <!-- 操作按钮 - 根据状态显示不同操作 -->
              <el-button 
                size="mini" 
                :type="getActionButtonType(scope.row.status)"
                @click="handleActionButton(scope.row)"
                :icon="getActionButtonIcon(scope.row.status)"
                class="operation-btn action-btn"
                :class="{ 'disabled-btn': !canPerformAction(scope.row.status) }"
                :disabled="!canPerformAction(scope.row.status)"
                :title="getActionButtonTitle(scope.row.status)"
                v-has-action="'order.lifecycle'"
              >{{ getActionButtonText(scope.row.status) }}</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pagination.currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pagination.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total">
        </el-pagination>
      </div>
    </el-card>

    <!-- 快递单号输入对话框 -->
    <el-dialog title="输入快递单号" :visible.sync="trackingDialogVisible" width="500px">
      <el-form :model="trackingForm" label-width="120px">
        <el-form-item label="订单号">
          <el-input v-model="trackingForm.orderNo" disabled></el-input>
        </el-form-item>
        <el-form-item label="快递公司">
          <el-select v-model="trackingForm.courierCompany" placeholder="请选择快递公司">
            <el-option label="顺丰速运" value="SF"></el-option>
            <el-option label="圆通速递" value="YTO"></el-option>
            <el-option label="中通快递" value="ZTO"></el-option>
            <el-option label="申通快递" value="STO"></el-option>
            <el-option label="韵达速递" value="YD"></el-option>
            <el-option label="百世快递" value="HTKY"></el-option>
            <el-option label="德邦快递" value="DBL"></el-option>
            <el-option label="京东物流" value="JD"></el-option>
            <el-option label="其他" value="OTHER"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="快递单号" prop="trackingNumber">
          <el-input v-model="trackingForm.trackingNumber" placeholder="请输入快递单号"></el-input>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="trackingForm.remark" type="textarea" :rows="3" placeholder="请输入备注信息"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="trackingDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmTrackingUpdate">确认更新</el-button>
      </div>
    </el-dialog>

    <!-- 订单详情对话框 -->
    <el-dialog title="订单详情" :visible.sync="detailDialogVisible" width="800px">
      <order-detail v-if="detailDialogVisible" :order-id="currentOrderId"></order-detail>
    </el-dialog>

    <!-- 调度对话框 -->
    <el-dialog title="订单调度" :visible.sync="dispatchDialogVisible" width="600px">
      <el-form :model="dispatchForm" label-width="100px">
        <el-form-item label="选择司机">
          <el-select v-model="dispatchForm.driverId" placeholder="请选择司机">
            <el-option
              v-for="driver in driverList"
              :key="driver.id"
              :label="driver.name"
              :value="driver.id">
              <span>{{ driver.name }}</span>
              <span style="float: right; color: #8492a6; font-size: 13px">
                {{ driver.phone }}
              </span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="选择车辆">
          <el-select v-model="dispatchForm.vehicleId" placeholder="请选择车辆">
            <el-option
              v-for="vehicle in vehicleList"
              :key="vehicle.id"
              :label="vehicle.plateNumber"
              :value="vehicle.id">
              <span>{{ vehicle.plateNumber }}</span>
              <span style="float: right; color: #8492a6; font-size: 13px">
                {{ vehicle.type }}
              </span>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="预计发车时间">
          <el-date-picker
            v-model="dispatchForm.departureTime"
            type="datetime"
            placeholder="选择发车时间"
            format="yyyy-MM-dd HH:mm"
            value-format="yyyy-MM-dd HH:mm:ss">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注">
          <el-input
            v-model="dispatchForm.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息">
          </el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dispatchDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmDispatch">确认调度</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import OrderDetail from './OrderDetail.vue'
import { 
  getOrderList, 
  updateOrderStatus, 
  assignOrder, 
  exportOrderData
} from '@/api/order'
import { filterListByRole } from '@/utils/dataGuard'
import { canRoleAccessAction } from '@/config/actionMatrix'
import { ROLE_CODES } from '@/config/roles'

export default {
  name: 'OrderList',
  components: {
    OrderDetail
  },
  data() {
    return {
      // 搜索表单
      searchForm: {
        orderNo: '',
        customerName: '',
        status: '',
        dateRange: []
      },
      
      // 订单列表 - 初始为空，等待API加载
      orderList: [],
      
      // 加载状态
      loading: false,
      
      // 选中的订单
      selectedOrders: [],
      
      // 分页信息
      pagination: {
        currentPage: 1,
        pageSize: 20,
        total: 0
      },
      
      // 对话框显示状态
      detailDialogVisible: false,
      dispatchDialogVisible: false,
      trackingDialogVisible: false, // 新增快递单号输入对话框
      
      // 当前操作的订单ID
      currentOrderId: null,
      
      // 调度表单
      dispatchForm: {
        driverId: '',
        vehicleId: '',
        departureTime: '',
        remark: ''
      },

      // 快递单号输入表单
      trackingForm: {
        orderNo: '',
        courierCompany: '',
        trackingNumber: '',
        remark: ''
      },
      
      // 司机列表
      driverList: [
        { id: 1, name: '张三', phone: '13800138001' },
        { id: 2, name: '李四', phone: '13800138002' },
        { id: 3, name: '王五', phone: '13800138003' }
      ],
      
      // 车辆列表
      vehicleList: [
        { id: 1, plateNumber: '京A12345', type: '厢式货车' },
        { id: 2, plateNumber: '京B67890', type: '平板车' },
        { id: 3, plateNumber: '京C11111', type: '冷藏车' }
      ]
    }
  },
  
  computed: {
    hasSelected() {
      return this.selectedOrders.length > 0
    }
  },
  
  mounted() {
    // 页面加载时自动调用API获取订单数据
    this.loadOrderList()
  },
  
  methods: {
    // 加载订单列表 - 修复后的方法
    async loadOrderList() {
      try {
        this.loading = true
        
        // 构建查询参数 - 匹配后端API结构
        const params = {
          page: this.pagination.currentPage,
          pageSize: this.pagination.pageSize,
          orderNo: this.searchForm.orderNo || undefined,
          customerName: this.searchForm.customerName || undefined,
          status: this.searchForm.status ? this.mapFrontendStatus(this.searchForm.status) : undefined
        }
        
        console.log('🔍 订单查询参数:', params)
        const response = await getOrderList(params)
        console.log('📥 订单API完整响应:', response)
        console.log('📊 订单响应数据结构:', response.data)
        
        // 尝试多种数据格式
        let orderData = []
        let total = 0
        
        if (response && response.data) {
          if (response.data.records) {
            // MyBatis Plus分页格式
            console.log('✅ 使用records格式')
            orderData = response.data.records
            total = response.data.total || 0
          } else if (response.data.items) {
            // items格式
            console.log('✅ 使用items格式')
            orderData = response.data.items
            total = response.data.counts || response.data.total || 0
          } else if (Array.isArray(response.data)) {
            // 直接数组格式
            console.log('✅ 使用数组格式')
            orderData = response.data
            total = response.data.length
          } else if (Array.isArray(response)) {
            // 最外层数组
            console.log('✅ 最外层数组格式')
            orderData = response
            total = response.length
          }
        }
        
        console.log('📋 原始订单数据:', orderData)
        
        if (orderData.length > 0) {
          // 转换后端数据格式为前端显示格式
          const mappedOrderList = orderData.map((order, index) => {
            console.log('🔍 处理订单记录:', order)
            
            // 优先使用后端返回的orderNo字段，如果为空则使用id字段生成
            let orderNo
            if (order.orderNo) {
              // 后端已有订单号，直接使用
              orderNo = order.orderNo
              console.log(`✅ 使用后端订单号: ${orderNo}`)
            } else if (order.id) {
              // 使用id生成订单号
              orderNo = `TMS${String(order.id).padStart(8, '0')}`
              console.log(`🔧 使用ID生成订单号: ${order.id} -> ${orderNo}`)
            } else {
              // fallback：使用索引生成
              orderNo = `TMS${String(index + 1).padStart(8, '0')}`
              console.log(`⚠️ 使用索引生成订单号: ${orderNo}`)
            }
            
            const mappedOrder = {
              id: order.id,
              orderNo: orderNo,
              customerName: order.customerName || order.memberName || order.customer || order.customerInfo || '未知客户',
              senderName: order.senderName || order.sender || order.senderInfo || '未知发货人',
              receiverName: order.receiverName || order.receiver || order.receiverInfo || '未知收货人',
              cargoName: order.cargoName || order.goodsName || order.cargo || order.goods || order.cargoDescription || '未知货物',
              totalAmount: this.formatAmount(order.amount || order.totalAmount || order.price || order.cost || 0),
              status: this.mapBackendStatus(order.status),
              createTime: this.formatTime(order.createTime || order.createdAt || order.createDate),
              ownerId: order.createUser || order.create_user || order.userId || order.memberId || order.ownerId
            }
            
            console.log('✅ 映射后的订单:', mappedOrder)
            return mappedOrder
          })
          
          // 直接更新响应式数据
          this.orderList = filterListByRole(mappedOrderList, { ownerKeys: ['ownerId', 'createUser', 'create_user', 'userId', 'memberId', 'ownerId'] })
          this.pagination.total = total
          
          console.log('✅ 最终订单列表:', this.orderList)
          console.log('🔢 总数:', this.pagination.total)
          
          // 验证第一条记录的订单号
          if (this.orderList.length > 0) {
            console.log('🎯 第一条记录的订单号:', this.orderList[0].orderNo)
          }
        } else {
          // API返回数据为空，显示空列表
          this.orderList = []
          this.pagination.total = 0
          this.$message.info('暂无订单数据，请检查查询条件或联系管理员')
        }
      } catch (error) {
        console.error('加载订单列表失败:', error)
        this.$message.error('加载订单列表失败：' + (error.message || '未知错误'))
        // 不再回退到虚拟数据，显示空列表
        this.orderList = []
        this.pagination.total = 0
      } finally {
        this.loading = false
      }
    },
    
    // 虚拟数据方法已移除 - 页面现在完全使用真实API
    
    // 搜索
    handleSearch() {
      this.pagination.currentPage = 1
      this.loadOrderList()
    },
    
    // 重置搜索
    handleReset() {
      this.searchForm = {
        orderNo: '',
        customerName: '',
        status: '',
        dateRange: []
      }
      this.handleSearch()
    },
    
    // 新建订单
    handleCreateOrder() {
      this.$router.push('/order/create')
    },
    
    // 批量确认
    async handleBatchConfirm() {
      if (this.selectedOrders.length === 0) {
        this.$message.warning('请选择要确认的订单')
        return
      }
      
      try {
        await this.$confirm(`确认要批量确认选中的 ${this.selectedOrders.length} 个订单吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        this.loading = true
        
        // 批量更新订单状态
        const promises = this.selectedOrders.map(order => 
          updateOrderStatus(order.id, { 
            status: 'confirmed', 
            userRole: 'admin'
          })
        )
        
        await Promise.all(promises)
        this.$message.success('批量确认成功')
        this.loadOrderList()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('批量确认失败:', error)
          this.$message.error('批量确认失败：' + (error.message || '未知错误'))
        }
      } finally {
        this.loading = false
      }
    },
    
    // 批量调度
    handleBatchDispatch() {
      if (this.selectedOrders.length === 0) {
        this.$message.warning('请选择要调度的订单')
        return
      }
      
      this.dispatchForm = {
        driverId: '',
        vehicleId: '',
        departureTime: '',
        remark: ''
      }
      this.dispatchDialogVisible = true
    },
    
    // 导出数据
    async handleExport() {
      try {
        this.loading = true
        
        // 构建导出参数
        const params = {
          ...this.searchForm,
          startTime: this.searchForm.dateRange && this.searchForm.dateRange[0] ? this.searchForm.dateRange[0] : null,
          endTime: this.searchForm.dateRange && this.searchForm.dateRange[1] ? this.searchForm.dateRange[1] : null
        }
        
        // 调用导出API
        const response = await exportOrderData(params)
        
        // 创建下载链接
        const blob = new Blob([response.data], { 
          type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' 
        })
        const url = window.URL.createObjectURL(blob)
        const link = document.createElement('a')
        link.href = url
        link.download = `订单数据_${new Date().toISOString().split('T')[0]}.xlsx`
        link.click()
        window.URL.revokeObjectURL(url)
        
        this.$message.success('导出成功')
      } catch (error) {
        console.error('导出失败:', error)
        this.$message.error('导出失败：' + (error.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },
    
    // 表格选择变化
    handleSelectionChange(selection) {
      this.selectedOrders = selection
    },
    
    // 查看详情
    handleViewDetail(row) {
      console.log('🔍 handleViewDetail called with row:', row)
      console.log('🔍 Setting currentOrderId to:', row.id)
      this.currentOrderId = row.id
      this.detailDialogVisible = true
      console.log('🔍 detailDialogVisible set to:', this.detailDialogVisible)
      console.log('🔍 currentOrderId is now:', this.currentOrderId)
    },
    
    // 编辑订单
    handleEdit(row) {
      this.$router.push(`/order/edit/${row.id}`)
    },
    
    // 跟踪订单
    handleTrack(row) {
      this.$router.push(`/order/tracking/${row.id}`)
    },
    
    // 调度订单
    handleDispatch(row) {
      this.currentOrderId = row.id
      this.dispatchForm = {
        driverId: '',
        vehicleId: '',
        departureTime: '',
        remark: ''
      }
      this.dispatchDialogVisible = true
    },
    
    // 取消订单
    async handleCancel(row) {
      try {
        await this.$confirm('确认要取消这个订单吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        this.loading = true
        
        // 调用API取消订单
        const response = await updateOrderStatus(row.id, { 
          status: 'cancelled', 
          userRole: 'admin'
        })
        
        if (response && response.data) {
          this.$message.success('订单取消成功')
          this.loadOrderList()
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('取消订单失败:', error)
          this.$message.error('取消订单失败：' + (error.message || '未知错误'))
        }
      } finally {
        this.loading = false
      }
    },
    
    // 确认调度
    async confirmDispatch() {
      if (!this.dispatchForm.driverId || !this.dispatchForm.vehicleId || !this.dispatchForm.departureTime) {
        this.$message.warning('请填写完整的调度信息')
        return
      }
      
      try {
        this.loading = true
        
        // 调用API分配订单
        const response = await assignOrder(this.currentOrderId, {
          driverId: this.dispatchForm.driverId,
          vehicleId: this.dispatchForm.vehicleId,
          departureTime: this.dispatchForm.departureTime,
          remark: this.dispatchForm.remark
        })
        
        if (response && response.data) {
          this.$message.success('调度成功')
          this.dispatchDialogVisible = false
          this.loadOrderList()
        }
      } catch (error) {
        console.error('调度失败:', error)
        this.$message.error('调度失败：' + (error.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },

    // 打开快递单号输入对话框
    openTrackingDialog(row) {
      this.trackingForm.orderNo = row.orderNo;
      this.trackingDialogVisible = true;
    },

    // 确认更新快递单号
    confirmTrackingUpdate() {
      if (!this.trackingForm.trackingNumber) {
        this.$message.warning('请输入快递单号');
        return;
      }
      this.$message.success(`快递单号更新成功: ${this.trackingForm.trackingNumber}`);
      this.trackingDialogVisible = false;
      this.loadOrderList(); // 刷新列表以显示更新后的状态
    },
    
    // 分页大小变化
    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.loadOrderList()
    },
    
    // 当前页变化
    handleCurrentChange(val) {
      this.pagination.currentPage = val
      this.loadOrderList()
    },
    
    // 获取状态类型
    getStatusType(status) {
      const statusMap = {
        pending: 'info',
        confirmed: 'warning',
        in_transit: 'primary',
        delivered: 'success',
        cancelled: 'danger'
      }
      return statusMap[status] || 'info'
    },
    
    // 获取状态文本
    getStatusText(status) {
      const statusMap = {
        pending: '待确认',
        confirmed: '已确认',
        in_transit: '运输中',
        delivered: '已送达',
        cancelled: '已取消'
      }
      return statusMap[status] || '未知'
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
      if (!time) return '未知时间'
      try {
        return new Date(time).toLocaleString()
      } catch (e) {
        return time.toString()
      }
    },
    
    // 将后端状态映射为前端状态
    mapBackendStatus(backendStatus) {
      if (typeof backendStatus === 'number') {
        // 后端使用数字状态码
        const statusMap = {
          1: 'pending',      // 待确认
          2: 'confirmed',    // 已确认
          3: 'in_transit',   // 运输中
          4: 'delivered',    // 已送达
          5: 'cancelled'     // 已取消
        }
        return statusMap[backendStatus] || 'pending'
      }
      return backendStatus || 'pending'
    },

    // 将前端状态映射为后端状态码
    mapFrontendStatus(frontendStatus) {
      const statusMap = {
        'pending': 1,      // 待确认
        'confirmed': 2,    // 已确认
        'in_transit': 3,   // 运输中
        'delivered': 4,    // 已送达
        'cancelled': 5     // 已取消
      }
      return statusMap[frontendStatus] || 1
    },

    // 判断是否可以编辑
    canEdit(status) {
      return status === 'pending' || status === 'confirmed'
    },

    // 获取操作按钮类型
    getActionButtonType(status) {
      if (status === 'in_transit') {
        return 'success'
      } else if (status === 'delivered') {
        return 'info'
      } else if (status === 'cancelled') {
        return 'danger'
      }
      return 'info' // 默认类型
    },

    // 获取操作按钮图标
    getActionButtonIcon(status) {
      if (status === 'in_transit') {
        return 'el-icon-truck'
      } else if (status === 'delivered') {
        return 'el-icon-check'
      } else if (status === 'cancelled') {
        return 'el-icon-close'
      }
      return 'el-icon-view' // 默认图标
    },

    // 获取操作按钮文本
    getActionButtonText(status) {
      if (status === 'pending') {
        return '确认'
      } else if (status === 'confirmed') {
        return '调度'
      } else if (status === 'in_transit') {
        return '跟踪'
      } else if (status === 'delivered') {
        return '已送达'
      } else if (status === 'cancelled') {
        return '已取消'
      }
      return '操作' // 默认文本
    },

    // 获取操作按钮标题
    getActionButtonTitle(status) {
      if (status === 'pending') {
        return '确认订单'
      } else if (status === 'confirmed') {
        return '调度订单'
      } else if (status === 'in_transit') {
        return '跟踪订单'
      } else if (status === 'delivered') {
        return '订单已送达'
      } else if (status === 'cancelled') {
        return '订单已取消'
      }
      return '订单操作' // 默认标题
    },

    // 判断是否可以执行操作
    canPerformAction(status) {
      return status === 'pending' || status === 'confirmed' || status === 'in_transit'
    },

    // 处理操作按钮点击
    handleActionButton(row) {
      if (row.status === 'pending') {
        this.handleConfirm(row)
      } else if (row.status === 'confirmed') {
        this.handleDispatch(row)
      } else if (row.status === 'in_transit') {
        this.handleTrack(row)
      }
    },

    // 确认订单
    async handleConfirm(row) {
      try {
        await this.$confirm('确认要确认这个订单吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
                // 调用API确认订单
        const response = await updateOrderStatus(row.id, { 
          status: 'confirmed', 
          userRole: 'admin'
        })
        
        if (response && response.data) {
          this.$message.success('订单确认成功')
          this.loadOrderList()
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('确认订单失败:', error)
          this.$message.error('确认订单失败：' + (error.message || '未知错误'))
        }
      }
    },

    // 客户经理：输入快递单号并修改订单状态
    handleCustomerManagerAction(row) {
      if (this.isCustomerManager()) {
        this.openTrackingDialog(row)
      }
    },

    // 判断当前用户是否为客户经理
    isCustomerManager() {
      const role = this.$store.state.account.userRole
      return canRoleAccessAction(role, 'order.lifecycle')
    },

    // 判断当前用户是否为管理员
    isAdmin() {
      const role = this.$store.state.account.userRole
      return canRoleAccessAction(role, 'system.role.delete')
    },

    // 判断当前用户是否为调度员
    isDispatcher() {
      const role = this.$store.state.account.userRole
      return canRoleAccessAction(role, 'order.batch.dispatch')
    },

    // 判断当前用户是否为普通客户
    isCustomer() {
      const role = this.$store.state.account.userRole
      return !canRoleAccessAction(role, 'order.lifecycle')
    },

    // 获取用户角色显示名称
    getUserRoleName() {
      const user = this.$store.state.account.user
      const role = this.$store.state.account.userRole
      if (!user && !role) return '未知'

      const roleMap = {
        [ROLE_CODES.ROLE_OPS]: '普通业务用户',
        [ROLE_CODES.ROLE_BUSI_ADMIN]: '业务管理员',
        [ROLE_CODES.ROLE_SYS_ADMIN]: '系统管理员'
      }
      return roleMap[role] || role || user.role
    },

    // 发送短信通知（预留接口）
    async sendSmsNotification(orderData, action) {
      try {
        const smsData = {
          phone: orderData.receiverPhone || orderData.receiver.phone,
          template: action === 'created' ? 'order_created' : 'order_shipped',
          params: {
            orderNo: orderData.orderNo,
            action: action === 'created' ? '创建' : '发货',
            estimatedDelivery: this.getEstimatedDelivery()
          }
        }
        
        // 调用短信API（预留接口）
        await this.callSmsApi(smsData)
        console.log('短信通知发送成功:', action)
      } catch (error) {
        console.error('短信通知发送失败:', error)
        // 短信发送失败不影响主要操作
      }
    },

    // 预留的短信API调用接口
    async callSmsApi(smsData) {
      // 这里应该调用你提供的短信API
      return new Promise((resolve) => {
        setTimeout(() => {
          console.log('调用短信API:', smsData)
          resolve({ success: true })
        }, 500)
      })
    },

    // 获取预计送达时间
    getEstimatedDelivery() {
      const today = new Date()
      const deliveryDate = new Date(today.getTime() + 2 * 24 * 60 * 60 * 1000) // 默认2天后
      return deliveryDate.toLocaleDateString()
    },


  }
}
</script>

<style scoped>
.order-list {
  padding: 20px;
}

.search-card {
  margin-bottom: 20px;
}

.search-form {
  margin-bottom: 0;
}

.action-card {
  margin-bottom: 20px;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.table-card {
  margin-bottom: 20px;
}

.amount {
  color: #f56c6c;
  font-weight: bold;
}

.pagination-container {
  margin-top: 20px;
  text-align: right;
}

.dialog-footer {
  text-align: right;
}

/* 操作按钮样式优化 */
.operation-buttons {
  display: flex !important;
  gap: 8px !important;
  justify-content: center !important;
  align-items: center !important;
  padding: 0 12px !important; /* 强制添加左右边距，确保按钮组与列边界有适当距离 */
  margin: 0 !important; /* 重置可能的外边距 */
  width: 100% !important; /* 确保按钮组占满列宽度 */
  box-sizing: border-box !important; /* 确保padding包含在宽度内 */
}

/* 确保第一个按钮（查看按钮）左边有足够边距 */
.operation-buttons .operation-btn:first-child {
  margin-left: 0 !important; /* 重置左边距，让padding生效 */
}

/* 确保最后一个按钮右边有足够边距 */
.operation-buttons .operation-btn:last-child {
  margin-right: 0 !important; /* 重置右边距，让padding生效 */
}

/* 日期选择器样式优化 */
.el-date-editor--daterange {
  width: 280px !important;
}

.el-date-editor--daterange .el-range-separator {
  padding: 0 8px !important;
  font-size: 14px !important;
  color: #606266 !important;
}

.el-date-editor--daterange .el-range-input {
  font-size: 14px !important;
}

.el-date-editor--daterange .el-range__icon {
  margin-left: 8px !important;
}

.operation-buttons .operation-btn {
  min-width: 60px;
  height: 28px;
  padding: 0 12px;
  font-size: 12px;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.operation-buttons .operation-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

.operation-buttons .operation-btn.view-btn {
  background-color: #909399;
  border-color: #909399;
  color: #fff;
}

.operation-buttons .operation-btn.view-btn:hover {
  background-color: #a6a9ad;
  border-color: #a6a9ad;
}

.operation-buttons .operation-btn.edit-btn {
  background-color: #409eff;
  border-color: #409eff;
  color: #fff;
}

.operation-buttons .operation-btn.edit-btn:hover {
  background-color: #66b1ff;
  border-color: #66b1ff;
}

.operation-buttons .operation-btn.action-btn {
  background-color: #67c23a;
  border-color: #67c23a;
  color: #fff;
}

.operation-buttons .operation-btn.action-btn:hover {
  background-color: #85ce61;
  border-color: #85ce61;
}

.operation-buttons .operation-btn.disabled-btn {
  background-color: #e0e0e0;
  border-color: #e0e0e0;
  color: #909399;
  cursor: not-allowed;
  opacity: 0.7;
}

.operation-buttons .operation-btn.disabled-btn:hover {
  transform: none;
  box-shadow: none;
  background-color: #e0e0e0;
  border-color: #e0e0e0;
}
</style>
