<template>
  <div class="payable-page">
    <el-card shadow="never" class="filter-card">
      <div slot="header">查询条件</div>
      <el-form :inline="true" :model="query" size="small">
        <el-form-item label="合作伙伴ID">
          <el-input v-model="query.partnerId" placeholder="合作伙伴ID" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="query.status" placeholder="状态" clearable style="width: 160px;">
            <el-option label="待付款" :value="1" />
            <el-option label="部分付款" :value="2" />
            <el-option label="已付清" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期范围">
          <el-date-picker 
            v-model="query.dates" 
            type="daterange" 
            range-separator="~" 
            start-placeholder="开始日期" 
            end-placeholder="结束日期" 
            value-format="yyyy-MM-dd"
            class="date-picker-fix" />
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
          <el-button type="primary" icon="el-icon-plus" @click="openApproval" :disabled="!multipleSelection.length">发起审批</el-button>
          <el-button icon="el-icon-refresh" @click="loadData(true)">刷新</el-button>
        </div>
        <div><small class="tip">审批前请勾选要付款的应付记录</small></div>
      </div>

      <el-table :data="tableData" v-loading="loading" @selection-change="onSelection" stripe border size="small" :key="tableKey">
        <el-table-column type="selection" width="48" />
        <el-table-column label="记录ID" prop="id" min-width="160" />
        <el-table-column label="订单号" prop="orderNo" min-width="140" />
        <el-table-column label="合作伙伴ID" prop="partnerId" min-width="140" />
        <el-table-column label="合作伙伴名称" prop="partnerName" min-width="140" />
        <el-table-column label="应付金额(¥)" prop="payableAmount" width="120">
          <template slot-scope="scope">{{ (Number(scope.row.payableAmount)||0).toFixed(2) }}</template>
        </el-table-column>
        <el-table-column label="已付金额(¥)" prop="paidAmount" width="120">
          <template slot-scope="scope">{{ (Number(scope.row.paidAmount)||0).toFixed(2) }}</template>
        </el-table-column>
        <el-table-column label="状态" prop="paymentStatus" width="110">
          <template slot-scope="scope"><el-tag :type="tagType(scope.row.paymentStatus)">{{ statusMap[scope.row.paymentStatus] || getStatusLabel(scope.row.paymentStatus) }}</el-tag></template>
        </el-table-column>
        <el-table-column label="创建时间" prop="createTime" width="170" />
        <el-table-column label="更新时间" prop="updateTime" width="170" />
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

    <!-- 发起审批 -->
    <el-dialog title="发起付款审批" :visible.sync="approvalVisible" width="520px" :close-on-click-modal="false">
      <el-form :model="approvalForm" label-width="100px" size="small">
        <el-form-item label="审批标题"><el-input v-model="approvalForm.title" placeholder="请输入审批标题" /></el-form-item>
        <el-form-item label="备注"><el-input type="textarea" :rows="3" v-model="approvalForm.remark" placeholder="备注（可选）" /></el-form-item>
        <el-form-item label="期望付款日"><el-date-picker v-model="approvalForm.expectedPayDate" type="date" value-format="yyyy-MM-dd" placeholder="选择日期" /></el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="approvalVisible=false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="submitApproval">提交</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getPayableRecords, createPaymentApproval } from '@/api/payable'

export default {
  name: 'PayableList',
  data() {
    return {
      query: { partnerId: '', status: '', dates: [] },
      tableData: [],
      loading: false,
      page: { current: 1, size: 10, total: 0 },
      tableKey: Date.now(),
      statusMap: { 
        1: '待付款', 
        2: '部分付款', 
        3: '已付清'
      },
      multipleSelection: [],
      approvalVisible: false,
      approvalForm: { title: '', remark: '', expectedPayDate: '' },
      submitLoading: false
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
          partnerId: this.query.partnerId || undefined,
          status: this.query.status || undefined,
          startDate: this.query.dates && this.query.dates[0] || undefined,
          endDate: this.query.dates && this.query.dates[1] || undefined
        }
        const res = await getPayableRecords(params)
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
    reset() { 
      this.query = { partnerId: '', status: '', dates: [] }
      this.loadData(true) 
    },
    tagType(code) { 
      return { 
        1: 'warning',    // 待付款
        2: 'primary',    // 部分付款
        3: 'success'     // 已付清
      }[code] || 'info' 
    },
    getStatusLabel(status) {
      const labels = {
        1: '待付款',
        2: '部分付款', 
        3: '已付清'
      }
      return labels[status] || status
    },
    onSelection(list) { this.multipleSelection = list || [] },
    openApproval() { if (!this.multipleSelection.length) return; this.approvalVisible = true },
    async submitApproval() {
      if (!this.multipleSelection.length) { this.$message.warning('请勾选需要审批的记录'); return }
      this.submitLoading = true
      try {
        const payload = {
          title: this.approvalForm.title || '付款审批',
          remark: this.approvalForm.remark || '',
          expectedPayDate: this.approvalForm.expectedPayDate || '',
          recordIds: this.multipleSelection.map(i => i.id)
        }
        const res = await createPaymentApproval(payload)
        if (res && (res.code === 0 || res.success || res.status === 200)) {
          this.$message.success('已提交审批')
          this.approvalVisible = false
          this.approvalForm = { title: '', remark: '', expectedPayDate: '' }
          this.loadData(true)
        } else {
          this.$message.warning('提交结果：' + (res?.message || '请检查后端返回'))
        }
      } catch (e) {
        this.$message.error('提交失败：' + (e.message || '网络错误'))
      } finally {
        this.submitLoading = false
      }
    }
  }
}
</script>

<style scoped>
.payable-page .filter-card { margin-bottom: 12px; }
.toolbar { display:flex; justify-content: space-between; align-items: center; }
.pager { padding: 12px 0; text-align: right; }
.tip { color: #909399; }

/* 修复日期选择器"至"字被遮挡的问题 */
.date-picker-fix {
  width: 420px !important;
}

.date-picker-fix >>> .el-range-editor.el-input__inner {
  width: 320px !important;
  padding: 3px 10px;
}

.date-picker-fix >>> .el-range-separator {
  width: 45px;
  text-align: center;
  color: #606266;
  font-style: normal;
  font-size: 14px;
  line-height: 28px;
  display: inline-block;
}

.date-picker-fix >>> .el-range-input {
  background-color: transparent;
  border: 0;
  outline: none;
  font-size: 14px;
  color: #606266;
  width: 37%;
  text-align: center;
}
</style>
