<template>
  <div class="waybill-page">
    <el-card shadow="never">
      <div slot="header" class="toolbar">
        <div>
          <el-button type="primary" icon="el-icon-plus" @click="openCreateDialog">新增运单</el-button>
          <el-button type="primary" icon="el-icon-refresh" @click="loadData(true)">刷新</el-button>
        </div>
        <div>
          <small class="tip">状态遵循后端 TransportOrderDTO.status/schedulingStatus</small>
        </div>
      </div>

      <el-table v-loading="loading" :data="tableData" stripe border size="small">
        <el-table-column label="运单ID" prop="id" min-width="180" />
        <el-table-column label="订单ID" min-width="180">
          <template slot-scope="scope">
            <span>{{ displayOrderId(scope.row) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="120">
          <template slot-scope="scope">
            <el-tag :type="statusTagType(scope.row.status)">{{ mapTransportStatus(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="调度状态" width="140">
          <template slot-scope="scope">
            <el-tag :type="schedulingTagType(scope.row.schedulingStatus)">{{ mapSchedulingStatus(scope.row.schedulingStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" width="170">
          <template slot-scope="scope">
            <span>{{ displayCreateTime(scope.row) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" @click="goPrint(scope.row.id)">打印</el-button>
            <el-button type="text" @click="viewDetail(scope.row.id)">详情</el-button>
            <el-button type="text" @click="openEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" style="color:#f56c6c;" @click="removeWaybill(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pager">
        <el-pagination
          layout="total, sizes, prev, pager, next, jumper"
          background
          :current-page.sync="page.current"
          :page-size.sync="page.size"
          :page-sizes="[10,20,50]"
          :total="page.total"
          @current-change="loadData"
          @size-change="loadData"
        />
      </div>
    </el-card>

    <el-dialog :title="isEditMode ? '编辑运单' : '新增运单'" :visible.sync="editDialogVisible" width="560px">
      <el-form ref="editForm" :model="editForm" :rules="editRules" label-width="110px">
        <el-form-item label="订单ID" prop="orderId">
          <el-input v-model="editForm.orderId" placeholder="请输入订单ID" clearable />
        </el-form-item>
        <el-form-item label="运单状态" prop="status">
          <el-select v-model="editForm.status" style="width: 100%;" placeholder="请选择运单状态">
            <el-option v-for="(label, code) in transportStatusMap" :key="code" :label="label" :value="Number(code)" />
          </el-select>
        </el-form-item>
        <el-form-item label="调度状态" prop="schedulingStatus">
          <el-select v-model="editForm.schedulingStatus" style="width: 100%;" placeholder="请选择调度状态">
            <el-option v-for="(label, code) in schedulingStatusMap" :key="code" :label="label" :value="Number(code)" />
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="submitEditForm">{{ isEditMode ? '保存' : '创建' }}</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { createWaybill, deleteWaybill, findWaybillPage, updateWaybill } from '@/api/waybill'

export default {
  name: 'WaybillIndex',
  data() {
    return {
      tableData: [],
      loading: false,
      submitLoading: false,
      page: { current: 1, size: 10, total: 0 },
      editDialogVisible: false,
      isEditMode: false,
      editingId: '',
      editForm: {
        orderId: '',
        status: 1,
        schedulingStatus: 1
      },
      editRules: {
        status: [{ required: true, message: '请选择运单状态', trigger: 'change' }],
        schedulingStatus: [{ required: true, message: '请选择调度状态', trigger: 'change' }]
      },
      transportStatusMap: {
        1: '新建',
        2: '已装车',
        3: '到达',
        4: '到达终端网点'
      },
      schedulingStatusMap: {
        1: '待调度',
        2: '未匹配线路',
        3: '已调度'
      }
    }
  },
  created() {
    this.loadData(true)
  },
  methods: {
    async loadData(reset) {
      if (reset) this.page.current = 1
      this.loading = true
      try {
        const body = {
          page: this.page.current,
          pageSize: this.page.size
        }
        const res = await findWaybillPage(body)
        const payload = (res && res.data) || res || {}
        const pageData = Array.isArray(payload.items)
          ? payload
          : ((payload.data && (Array.isArray(payload.data.records) || Array.isArray(payload.data.items))) ? payload.data : payload)
        const records = pageData.items || pageData.records || []
        const total = pageData.counts || pageData.total || 0
        this.tableData = Array.isArray(records) ? records : []
        this.page.total = Number(total || 0)
      } catch (e) {
        this.$message.error('加载失败：' + (e.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },
    openCreateDialog() {
      this.isEditMode = false
      this.editingId = ''
      this.editForm = { orderId: '', status: 1, schedulingStatus: 1 }
      this.editDialogVisible = true
      this.$nextTick(() => this.$refs.editForm && this.$refs.editForm.clearValidate())
    },
    openEditDialog(row) {
      this.isEditMode = true
      this.editingId = row.id
      this.editForm = {
        orderId: row.order && row.order.id ? row.order.id : '',
        status: row.status || 1,
        schedulingStatus: row.schedulingStatus || 1
      }
      this.editDialogVisible = true
      this.$nextTick(() => this.$refs.editForm && this.$refs.editForm.clearValidate())
    },
    async submitEditForm() {
      const valid = await new Promise(resolve => this.$refs.editForm.validate(v => resolve(v)))
      if (!valid) return
      this.submitLoading = true
      try {
        const payload = {
          order: { id: this.editForm.orderId },
          status: this.editForm.status,
          schedulingStatus: this.editForm.schedulingStatus
        }
        if (this.isEditMode) {
          await updateWaybill(this.editingId, payload)
          this.$message.success('运单更新成功')
        } else {
          await createWaybill(payload)
          this.$message.success('运单创建成功')
        }
        this.editDialogVisible = false
        await this.loadData(true)
      } catch (e) {
        this.$message.error((this.isEditMode ? '更新失败：' : '创建失败：') + (e.message || '未知错误'))
      } finally {
        this.submitLoading = false
      }
    },
    removeWaybill(row) {
      this.$confirm(`确认删除运单 ${row.id} 吗？`, '提示', {
        type: 'warning',
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await deleteWaybill(row.id)
          this.$message.success('删除成功')
          await this.loadData(true)
        } catch (e) {
          this.$message.error('删除失败：' + (e.message || '未知错误'))
        }
      }).catch(() => {})
    },
    mapTransportStatus(code) { return this.transportStatusMap[code] || code },
    mapSchedulingStatus(code) { return this.schedulingStatusMap[code] || code },
    displayOrderId(row) { return (row && row.order && row.order.id) ? row.order.id : '-' },
    displayCreateTime(row) { return (row && row.createTime) ? row.createTime : '-' },
    statusTagType(code) { return {1:'info',2:'warning',3:'success',4:'success'}[code] || 'info' },
    schedulingTagType(code) { return {1:'info',2:'warning',3:'success'}[code] || 'info' },
    goPrint(id) { this.$router.push(`/waybill/print/${id}`) },
    viewDetail(id) { this.$router.push(`/transport/dispatch?waybillId=${id}`) }
  }
}
</script>

<style scoped>
.waybill-page .filter-card { margin-bottom: 12px; }
.toolbar { display:flex; justify-content: space-between; align-items: center; }
.pager { padding: 12px 0; text-align: right; }
.tip { color: #909399; }
</style>
