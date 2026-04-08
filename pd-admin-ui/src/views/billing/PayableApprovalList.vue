<template>
  <div class="approval-page">
    <el-card shadow="never" class="filter-card">
      <div slot="header">查询条件</div>
      <el-form :inline="true" :model="query" size="small">
        <el-form-item label="审批状态">
          <el-select v-model="query.status" placeholder="审批状态" clearable style="width: 160px;">
            <el-option label="待审批" :value="1" />
            <el-option label="审批通过" :value="2" />
            <el-option label="审批拒绝" :value="3" />
            <el-option label="已付款" :value="4" />
          </el-select>
        </el-form-item>
        <el-form-item label="审批人">
          <el-input v-model="query.approver" placeholder="审批人ID/名称" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="loadData(true)">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never">
      <div slot="header" class="toolbar">
        <div>
          <el-button icon="el-icon-refresh" @click="loadData(true)">刷新</el-button>
        </div>
      </div>

      <el-table :data="tableData" v-loading="loading" stripe border size="small" :key="tableKey">
        <el-table-column label="审批ID" prop="id" min-width="160" />
        <el-table-column label="应付记录ID" prop="payableRecordId" min-width="160" />
        <el-table-column label="状态" prop="approvalStatus" width="110">
          <template slot-scope="scope"><el-tag :type="tagType(scope.row.approvalStatus)">{{ statusMap[scope.row.approvalStatus] || getStatusLabel(scope.row.approvalStatus) }}</el-tag></template>
        </el-table-column>
        <el-table-column label="申请人" prop="applicant" width="120" />
        <el-table-column label="审批人" prop="approver" width="120" />
        <el-table-column label="申请金额(¥)" prop="requestAmount" width="120">
          <template slot-scope="scope">{{ (Number(scope.row.requestAmount)||0).toFixed(2) }}</template>
        </el-table-column>
        <el-table-column label="实际金额(¥)" prop="actualAmount" width="120">
          <template slot-scope="scope">{{ (Number(scope.row.actualAmount)||0).toFixed(2) }}</template>
        </el-table-column>
        <el-table-column label="申请时间" prop="applicationTime" width="170" />
        <el-table-column label="审批时间" prop="approvalTime" width="170" />
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" :disabled="!canApprove(scope.row)" @click="approve(scope.row)">通过</el-button>
            <el-button type="text" :disabled="!canApprove(scope.row)" @click="reject(scope.row)">拒绝</el-button>
            <el-button type="text" @click="view(scope.row)">详情</el-button>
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

    <!-- 详情抽屉 -->
    <el-drawer :visible.sync="drawer.visible" :title="'审批详情 - ' + ((drawer.current && drawer.current.id) || '')" size="50%">
      <div class="drawer-body">
        <el-descriptions :column="2" border size="small">
          <el-descriptions-item label="应付记录ID">{{ (drawer.current && drawer.current.payableRecordId) || '-' }}</el-descriptions-item>
          <el-descriptions-item label="状态">{{ statusMap[(drawer.current && drawer.current.approvalStatus)] || getStatusLabel((drawer.current && drawer.current.approvalStatus)) }}</el-descriptions-item>
          <el-descriptions-item label="申请人">{{ (drawer.current && drawer.current.applicant) || '-' }}</el-descriptions-item>
          <el-descriptions-item label="审批人">{{ (drawer.current && drawer.current.approver) || '-' }}</el-descriptions-item>
          <el-descriptions-item label="申请金额">{{ (Number((drawer.current && drawer.current.requestAmount) || 0)).toFixed(2) }}</el-descriptions-item>
          <el-descriptions-item label="实际金额">{{ (Number((drawer.current && drawer.current.actualAmount) || 0)).toFixed(2) }}</el-descriptions-item>
          <el-descriptions-item label="申请时间">{{ (drawer.current && drawer.current.applicationTime) || '-' }}</el-descriptions-item>
          <el-descriptions-item label="审批时间">{{ (drawer.current && drawer.current.approvalTime) || '-' }}</el-descriptions-item>
        </el-descriptions>
        <div style="margin-top: 12px;">备注：{{ (drawer.current && drawer.current.remark) || '-' }}</div>
        <div style="margin-top: 12px;">审批意见：{{ (drawer.current && drawer.current.approvalComment) || '-' }}</div>
        <div class="drawer-actions" v-if="canApprove(drawer.current)">
          <el-input v-model="drawer.opinion" type="textarea" :rows="3" placeholder="审批意见/拒绝理由" />
          <div style="margin-top: 8px;">
            <el-button type="primary" size="small" :loading="actionLoading" @click="doApprove">通过</el-button>
            <el-button type="danger" size="small" :loading="actionLoading" @click="doReject">拒绝</el-button>
          </div>
        </div>
      </div>
    </el-drawer>
  </div>
</template>

<script>
import { getPaymentApprovals, approvePayment, rejectPayment } from '@/api/payable'

export default {
  name: 'PayableApprovalList',
  data() {
    return {
      query: { status: '', approver: '' },
      tableData: [],
      loading: false,
      page: { current: 1, size: 10, total: 0 },
      tableKey: Date.now(),
      statusMap: { 
        1: '待审批', 
        2: '审批通过', 
        3: '审批拒绝', 
        4: '已付款'
      },
      drawer: { visible: false, current: null, opinion: '' },
      actionLoading: false
    }
  },
  created() { this.loadData(true) },
  methods: {
    async loadData(reset) {
      if (reset) this.page.current = 1
      this.loading = true
      try {
        const params = {
          current: this.page.current,
          size: this.page.size,
          status: this.query.status || undefined,
          approver: this.query.approver || undefined
        }
        const res = await getPaymentApprovals(params)
        const payload = (res && res.data) || {}
        const pageData = Array.isArray(payload.records) ? payload : ((payload && payload.data) || {})
        const list = Array.isArray(pageData.records) ? pageData.records : []
        const total = Number(pageData.total || 0)
        this.$set(this, 'tableData', list)
        this.$set(this.page, 'total', total)
        this.tableKey = Date.now()
      } catch (e) {
        this.$message.error('加载失败：' + (e.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },
    reset() { this.query = { status: '', approver: '' }; this.loadData(true) },
    tagType(code) { 
      return { 
        1: 'warning',    // 待审批
        2: 'success',    // 审批通过
        3: 'danger',     // 审批拒绝
        4: 'info'       // 已付款
      }[code] || 'info' 
    },
    getStatusLabel(status) {
      const labels = {
        1: '待审批',
        2: '审批通过',
        3: '审批拒绝',
        4: '已付款'
      }
      return labels[status] || status
    },
    canApprove(row) { 
      if (!row) return false; 
      const me = this.$store?.state?.user?.id || ''; 
      return row.approvalStatus === 1 && (row.approver ? row.approver === me : true) 
    },
    approve(row) { this.drawer.current = row; this.drawer.opinion=''; this.drawer.visible = true },
    reject(row) { this.drawer.current = row; this.drawer.opinion=''; this.drawer.visible = true },
    view(row) { this.drawer.current = row; this.drawer.visible = true },
    async doApprove() {
      if (!this.drawer.current) return
      this.actionLoading = true
      try {
        const res = await approvePayment(this.drawer.current.id, { approver: this.$store?.state?.user?.id || '', comment: this.drawer.opinion || '' })
        if (res && (res.code === 0 || res.success || res.status === 200)) {
          this.$message.success('审批已通过')
          this.drawer.visible = false
          this.loadData(true)
        } else {
          this.$message.warning('操作结果：' + (res?.message || '请检查后端返回'))
        }
      } catch (e) {
        this.$message.error('操作失败：' + (e.message || '网络错误'))
      } finally {
        this.actionLoading = false
      }
    },
    async doReject() {
      if (!this.drawer.current) return
      this.actionLoading = true
      try {
        const res = await rejectPayment(this.drawer.current.id, { approver: this.$store?.state?.user?.id || '', reason: this.drawer.opinion || '' })
        if (res && (res.code === 0 || res.success || res.status === 200)) {
          this.$message.success('已拒绝')
          this.drawer.visible = false
          this.loadData(true)
        } else {
          this.$message.warning('操作结果：' + (res?.message || '请检查后端返回'))
        }
      } catch (e) {
        this.$message.error('操作失败：' + (e.message || '网络错误'))
      } finally {
        this.actionLoading = false
      }
    }
  }
}
</script>

<style scoped>
.approval-page .filter-card { margin-bottom: 12px; }
.toolbar { display:flex; justify-content: space-between; align-items: center; }
.pager { padding: 12px 0; text-align: right; }
.drawer-body { padding: 0 12px; }
</style>
