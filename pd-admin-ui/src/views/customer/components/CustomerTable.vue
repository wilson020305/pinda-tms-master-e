<template>
  <el-card class="table-card">
    <el-table
      ref="customerTable"
      :data="customerList"
      v-loading="loading"
      stripe
      border
      @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column prop="customer_name" label="客户名称" width="200" show-overflow-tooltip align="center">
        <template slot-scope="scope">
          {{ getCustomerName(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column prop="customer_type" label="客户类型" width="120" align="center">
        <template slot-scope="scope">
          <el-tag :type="getTypeTagType(getCustomerType(scope.row))">
            {{ getTypeLabel(getCustomerType(scope.row)) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="contact_person" label="联系人" width="120" align="center">
        <template slot-scope="scope">
          {{ getContactPerson(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column prop="contact_phone" label="联系电话" width="150" align="center">
        <template slot-scope="scope">
          {{ getContactPhone(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column prop="contact_email" label="邮箱" width="200" show-overflow-tooltip align="center">
        <template slot-scope="scope">
          {{ getContactEmail(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column prop="contact_address" label="地址" min-width="250" show-overflow-tooltip align="center">
        <template slot-scope="scope">
          {{ getContactAddress(scope.row) }}
        </template>
      </el-table-column>
      <el-table-column prop="customer_level" label="客户等级" width="100" align="center">
        <template slot-scope="scope">
          <el-tag :type="getLevelTagType(getCustomerLevel(scope.row))" size="mini">
            {{ getLevelLabel(getCustomerLevel(scope.row)) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100" align="center">
        <template slot-scope="scope">
          <el-tag :type="getStatusTagType(getStatus(scope.row))" size="mini">
            {{ getStatusLabel(getStatus(scope.row)) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="reviewStatus" label="审核状态" width="120" align="center">
        <template slot-scope="scope">
          <el-tag :type="getReviewTagType(getReviewStatus(scope.row))" size="mini">
            {{ getReviewLabel(getReviewStatus(scope.row)) }}
          </el-tag>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 分页组件 -->
    <div class="pagination-wrapper" v-if="total > 0">
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total">
      </el-pagination>
    </div>
  </el-card>
</template>

<script>
export default {
  name: 'CustomerTable',
  props: {
    customerList: {
      type: Array,
      default: () => []
    },
    loading: {
      type: Boolean,
      default: false
    },
    total: {
      type: Number,
      default: 0
    },
    currentPage: {
      type: Number,
      default: 1
    },
    pageSize: {
      type: Number,
      default: 10
    }
  },
  
  data() {
    return {
      selectedRows: []
    }
  },
  
  methods: {
    // 兼容性方法：获取客户名称
    getCustomerName(row) {
      return row.customer_name || row.customerName || row.name || '未知'
    },

    // 兼容性方法：获取客户类型
    getCustomerType(row) {
      return row.customer_type || row.customerType || row.type || 'enterprise'
    },

    // 兼容性方法：获取联系人
    getContactPerson(row) {
      return row.contact_person || row.contactPerson || '未知'
    },
    
    // 兼容性方法：获取联系电话
    getContactPhone(row) {
      return row.contact_phone || row.phone || '未知'
    },
    
    // 兼容性方法：获取联系邮箱
    getContactEmail(row) {
      return row.contact_email || row.email || '未知'
    },
    
    // 兼容性方法：获取联系地址
    getContactAddress(row) {
      return row.contact_address || row.address || '未知'
    },
    
    // 兼容性方法：获取客户等级
    getCustomerLevel(row) {
      return row.customer_level || 'normal'
    },
    
    // 兼容性方法：获取状态
    getStatus(row) {
      return row.status || 'active'
    },

    getReviewStatus(row) {
      return row.reviewStatus || row.review_status || row.auditStatus || 'pending'
    },
    
    getTypeLabel(type) {
      const typeMap = {
        'personal': '个人客户',
        'enterprise': '企业客户',
        'vip': 'VIP客户'
      }
      return typeMap[type] || '未知'
    },
    
    getTypeTagType(type) {
      const tagMap = {
        'personal': 'info',
        'enterprise': 'primary',
        'vip': 'success'
      }
      return tagMap[type] || 'info'
    },
    
    // 获取等级标签
    getLevelLabel(level) {
      const levelMap = {
        'normal': '普通',
        'silver': '银牌',
        'gold': '金牌',
        'platinum': '白金'
      }
      return levelMap[level] || '未知'
    },

    getLevelTagType(level) {
      const tagMap = {
        'normal': 'info',
        'silver': 'success',
        'gold': 'warning',
        'platinum': 'danger'
      }
      return tagMap[level] || 'info'
    },
    
    // 获取状态标签
    getStatusLabel(status) {
      const statusMap = {
        'active': '活跃',
        'inactive': '非活跃',
        'suspended': '暂停'
      }
      return statusMap[status] || '未知'
    },

    getStatusTagType(status) {
      const tagMap = {
        'active': 'success',
        'inactive': 'info',
        'suspended': 'warning'
      }
      return tagMap[status] || 'info'
    },

    getReviewLabel(status) {
      const map = {
        pending: '待审核',
        approved: '已通过',
        rejected: '已拒绝'
      }
      return map[status] || status
    },

    getReviewTagType(status) {
      const map = {
        pending: 'warning',
        approved: 'success',
        rejected: 'danger'
      }
      return map[status] || 'info'
    },
    
    handleSelectionChange(selection) {
      this.selectedRows = selection
      this.$emit('selection-change', selection)
    },

    clearSelection() {
      this.selectedRows = []
      if (this.$refs.customerTable) {
        this.$refs.customerTable.clearSelection()
      }
    },
    
    handleSizeChange(size) {
      this.$emit('size-change', size)
    },
    
    handleCurrentChange(page) {
      this.$emit('current-change', page)
    }
  }
}
</script>

<style scoped>
.table-card {
  margin-bottom: 20px;
}

.pagination-wrapper {
  margin-top: 20px;
  text-align: right;
}
</style>
