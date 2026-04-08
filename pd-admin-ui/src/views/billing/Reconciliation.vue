<template>
  <div class="reconciliation-container">
    <div class="page-header">
      <h2>对账管理</h2>
      <p>管理运输订单的对账流程和状态</p>
    </div>

    <el-card class="search-card">
      <div class="search-form">
        <el-form ref="searchForm" :model="searchForm" label-width="80px" size="small">
          <el-row :gutter="20">
            <el-col :span="5">
              <el-form-item label="订单号">
                <el-input v-model="searchForm.recordCode" placeholder="请输入对账编码" clearable />
              </el-form-item>
            </el-col>
            <el-col :span="5">
              <el-form-item label="客户名称">
                <el-input v-model="searchForm.customerName" placeholder="请输入客户名称" clearable />
              </el-form-item>
            </el-col>
          <el-col :span="6">
            <el-form-item label="对账状态">
              <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                <el-option label="待对账" value="PENDING" />
                <el-option label="已执行" value="EXECUTED" />
                <el-option label="已确认" value="CONFIRMED" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="对账日期">
              <el-date-picker
                v-model="searchForm.dateRange"
                type="daterange"
                size="small"
                class="date-picker-compact"
                range-separator="~"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                format="yyyy-MM-dd"
                value-format="yyyy-MM-dd"
              />
            </el-form-item>
          </el-col>
          </el-row>
          <div class="search-actions">
            <el-button type="primary" @click="handleSearch">
              <i class="el-icon-search"></i> 搜索
            </el-button>
            <el-button @click="resetSearch">
              <i class="el-icon-refresh"></i> 重置
            </el-button>
          </div>
        </el-form>
      </div>
    </el-card>

    <el-card class="result-card">
      <el-table :data="records" v-loading="loading" stripe style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
          <el-table-column prop="recordCode" label="对账编码" min-width="160" />
          <el-table-column prop="customerId" label="客户ID" min-width="130" />
        <el-table-column prop="customerName" label="客户名称" min-width="160" />
          <el-table-column label="状态" width="120">
            <template slot-scope="scope">
              <el-tag :type="getStatusTagType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
            </template>
          </el-table-column>
        <el-table-column prop="createTime" label="创建时间" min-width="180" />
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { getReconciliationList } from '@/api/reconciliation'

export default {
  name: 'Reconciliation',
  data() {
    return {
      loading: false,
      records: [],
      searchForm: {
        recordCode: '',
        customerName: '',
        status: '',
        dateRange: []
      }
    }
  },
  created() {
    this.handleSearch()
  },
  methods: {
    async handleSearch() {
      try {
        this.loading = true
        // 将组件内的搜索条件转换为后端所需的查询参数
        const params = {}
        if (this.searchForm.recordCode) {
          params.recordCode = this.searchForm.recordCode
        }
        if (this.searchForm.customerName) {
          params.customerName = this.searchForm.customerName
        }
        if (this.searchForm.status) {
          params.status = this.searchForm.status
        }
        if (this.searchForm.dateRange && this.searchForm.dateRange.length === 2) {
          params.startDate = this.searchForm.dateRange[0]
          params.endDate = this.searchForm.dateRange[1]
        }
        const res = await getReconciliationList(params)
        const ok = res && (res.success === true || res.code === 200 || res.code === 0)
        this.records = ok ? (res.data || []) : []
        if (!ok) {
          this.$message.error(res?.message || '获取对账列表失败')
        }
      } catch (e) {
        console.error('[Reconciliation] search error', e)
        this.$message.error('获取对账列表失败：' + (e?.message || '未知错误'))
      } finally {
        this.loading = false
      }
    },
    resetSearch() {
      this.searchForm = {
        recordCode: '',
        customerName: '',
        status: '',
        dateRange: []
      }
      this.handleSearch()
    },
    getStatusText(status) {
      const map = {
        PENDING: '待对账',
        EXECUTED: '已执行',
        CONFIRMED: '已确认',
        DISPUTED: '对账异常'
      }
      return map[status] || status || '-'
    },
    getStatusTagType(status) {
      const map = {
        PENDING: 'warning',
        EXECUTED: 'primary',
        CONFIRMED: 'success',
        DISPUTED: 'danger'
      }
      return map[status] || 'info'
    }
  }
}
</script>

<style scoped>
.reconciliation-container {
  padding: 20px;
}

.page-header {
  margin-bottom: 24px;
  text-align: center;
}

.date-picker-compact >>> .el-range-editor.el-input__inner {
  width: 240px; /* 固定更短的宽度，避免右边框被遮挡 */
}
.date-picker-compact >>> .el-range-input,
.date-picker-compact >>> .el-range-separator,
.date-picker-compact >>> .el-input__icon {
  font-size: 12px;
}


.search-card {
  margin-bottom: 20px;
}

.search-actions {
  margin-top: 20px;
  text-align: center;
}
</style>
