 <template>
   <div class="customer-list">
     <!-- 系统提示 -->
     <el-alert
       title="客户管理系统"
       type="success"
       description="客户管理接口已连接到真实数据库，所有操作将实时保存。"
       show-icon
       :closable="false"
       style="margin-bottom: 20px;">
     </el-alert>
     
     <!-- 搜索组件 -->
     <CustomerSearch @search="handleSearch" />
     
     <!-- 操作按钮组件 -->
     <CustomerActions 
       :hasData="customerList.length > 0"
       :selectedCount="selectedRows.length"
       @add="handleAddCustomer"
       @export="handleExport"
       @view-selected="handleViewSelected"
       @edit-selected="handleEditSelected"
       @delete-selected="handleDeleteSelected"
       @submit-review="handleSubmitReviewSelected"
       @approve-review="handleApproveReviewSelected"
       @reject-review="handleRejectReviewSelected" />
     
     <!-- 表格组件 -->
   <CustomerTable
     ref="customerTable"
      :customerList="customerList"
      :loading="loading"
      :total="total"
      :currentPage="pagination.currentPage"
      :pageSize="pagination.pageSize"
      @selection-change="handleSelectionChange"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange" />
   </div>
 </template>

<script>
import CustomerSearch from './components/CustomerSearch.vue'
import CustomerActions from './components/CustomerActions.vue'
import CustomerTable from './components/CustomerTable.vue'
import CustomerApi from '@/api/Customer'
import { filterListByRole } from '@/utils/dataGuard'

export default {
  name: 'CustomerList',
  components: {
    CustomerSearch,
    CustomerActions,
    CustomerTable
  },
  
  data() {
    return {
      customerList: [],
      loading: false,
      total: 0,
      pagination: {
        currentPage: 1,
        pageSize: 10
      },
      searchParams: {},
      selectedRows: []
    }
  },
  
  mounted() {
    this.consumeRefreshFlag()
    this.loadCustomerList()
  },

  activated() {
    if (this.consumeRefreshFlag()) {
      this.loadCustomerList()
    }
  },
  
  methods: {
    consumeRefreshFlag() {
      if (!this.$route.query.refresh) {
        return false
      }
      this.$router.replace({ path: this.$route.path, query: {} })
      return true
    },
         // 加载客户列表
     async loadCustomerList() {
       this.loading = true

       try {
         console.log('加载客户列表：调用真实API')

         const params = {
           page: this.pagination.currentPage,
           size: this.pagination.pageSize,
           ...this.searchParams
         }

         const response = await CustomerApi.getCustomerList(params)
         console.log('客户列表API响应:', response)

        if (response && response.data) {
          const records = response.data.records || response.data.items || []
          const normalized = records.map(item => ({
            ...item,
            reviewStatus: item.reviewStatus || item.review_status || item.auditStatus || 'pending',
            ownerId: item.createUser || item.create_user || item.userId || item.memberId || item.ownerId
          }))
          this.customerList = filterListByRole(normalized, { ownerKeys: ['ownerId', 'createUser', 'create_user', 'userId', 'memberId'] })
          this.total = response.data.total || response.data.counts || 0
          this.pagination.currentPage = response.data.current || response.data.page || this.pagination.currentPage
          this.pagination.pageSize = response.data.size || response.data.pagesize || this.pagination.pageSize
          console.log('客户列表加载成功，数量:', this.customerList.length)
        } else {
          console.warn('API响应格式异常')
          this.customerList = []
          this.total = 0
        }

      } catch (error) {
        console.error('加载客户列表失败:', error)
        this.$message.error('加载客户列表失败：' + (error.message || '网络错误'))
        this.customerList = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },
    
    // 处理搜索
    handleSearch(searchParams) {
      this.searchParams = searchParams
      this.pagination.currentPage = 1
      this.loadCustomerList() // 调用真实API进行搜索
    },
    
    // 处理选择变化
    handleSelectionChange(selection) {
      this.selectedRows = selection
    },

    getSingleSelectedRow() {
      return this.selectedRows.length === 1 ? this.selectedRows[0] : null
    },

    async refreshAfterAction(successMessage) {
      await this.loadCustomerList()
      this.clearSelection()
      if (successMessage) {
        this.$message.success(successMessage)
      }
    },

    clearSelection() {
      this.selectedRows = []
      if (this.$refs.customerTable) {
        this.$refs.customerTable.clearSelection()
      }
    },
    
    // 新增客户
    handleAddCustomer() {
      this.$router.push('/customer/add')
    },

    handleViewSelected() {
      const row = this.getSingleSelectedRow()
      if (!row) {
        return
      }
      this.handleView(row)
    },

    handleEditSelected() {
      const row = this.getSingleSelectedRow()
      if (!row) {
        return
      }
      this.handleEdit(row)
    },

    async handleDeleteSelected() {
      if (!this.selectedRows.length) {
        return
      }
      try {
        await this.$confirm(`确定要删除已勾选的 ${this.selectedRows.length} 条客户记录吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await Promise.all(this.selectedRows.map(row => CustomerApi.deleteCustomer(row.id)))
        await this.refreshAfterAction('删除成功')
      } catch (error) {
        if (error !== 'cancel') {
          console.error('批量删除失败:', error)
        }
      }
    },
    
    // 查看客户
    handleView(row) {
      this.$router.push(`/customer/view/${row.id}`)
    },
    
    // 编辑客户
    handleEdit(row) {
      this.$router.push(`/customer/edit/${row.id}`)
    },

    async updateReviewStatusForSelection(reviewStatus, actionText) {
      if (!this.selectedRows.length) {
        return
      }
      try {
        await this.$confirm(`确认对已勾选的 ${this.selectedRows.length} 条客户执行"${actionText}"？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await Promise.all(this.selectedRows.map(row => CustomerApi.updateReviewStatus(row.id, reviewStatus)))
        await this.refreshAfterAction(`${actionText}成功`)
      } catch (error) {
        if (error !== 'cancel') {
          console.error(`${actionText}失败:`, error)
        }
      }
    },

    handleSubmitReviewSelected() {
      return this.updateReviewStatusForSelection('pending', '提交审核')
    },

    handleApproveReviewSelected() {
      return this.updateReviewStatusForSelection('approved', '审核通过')
    },

    handleRejectReviewSelected() {
      return this.updateReviewStatusForSelection('rejected', '审核拒绝')
    },
    
    // 处理分页大小变化
    handleSizeChange(size) {
      this.pagination.pageSize = size
      this.pagination.currentPage = 1
      this.loadCustomerList()
    },

    // 处理当前页变化
    handleCurrentChange(page) {
      this.pagination.currentPage = page
      this.loadCustomerList()
    },

    // 导出数据
    async handleExport() {
      try {
        if (this.customerList.length === 0) {
          this.$message.warning('没有数据可导出')
          return
        }

        this.$message.info('正在生成导出文件...')

        const csvContent = this.generateCSVContent()
        const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
        const url = window.URL.createObjectURL(blob)
        const link = document.createElement('a')
         link.href = url
         link.download = `客户数据_${new Date().toISOString().split('T')[0]}.csv`
         document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)
        this.$message.success('导出成功')

      } catch (error) {
        console.error('导出失败:', error)
        this.$message.error('导出失败，请稍后重试')
      }
     },
     
     // 生成CSV内容
     generateCSVContent() {
       const headers = ['客户编号', '客户名称', '公司名称', '联系人', '手机号', '邮箱', '地址', '客户类型', '状态', '订单数量', '总金额', '创建时间']
       const csvRows = [headers.join(',')]
       
       const dataToExport = this.selectedRows.length > 0 ? this.selectedRows : this.customerList
       
       dataToExport.forEach(customer => {
         const row = [
           customer.id,
           `"${customer.customerName}"`,
           `"${customer.companyName}"`,
           `"${customer.contactPerson}"`,
           customer.phone,
           customer.email,
           `"${customer.address}"`,
           customer.customerType,
           customer.status,
           customer.orderCount,
           customer.totalAmount,
           `"${customer.createTime}"`
         ]
         csvRows.push(row.join(','))
       })
       
       return '\uFEFF' + csvRows.join('\n') // 添加BOM以支持中文
     }
  }
}
</script>

<style scoped>
.customer-list {
  padding: 20px;
}
</style>
