<template>
  <div class="partner-list">
    <el-card class="list-card">
      <div slot="header" class="card-header">
        <span>合作伙伴管理</span>
        <div class="header-actions">
          <el-button type="primary" @click="handleAddPartner">
            <i class="el-icon-plus"></i> 新增合作伙伴
          </el-button>
          <el-button type="success" @click="handleExport" :disabled="partnerList.length === 0">
            <i class="el-icon-download"></i> 导出数据
          </el-button>
        </div>
      </div>

      <!-- 搜索表单 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="合作伙伴名称">
          <el-input v-model="searchForm.name" placeholder="请输入合作伙伴名称" clearable></el-input>
        </el-form-item>
        <el-form-item label="合作伙伴类型">
          <el-select v-model="searchForm.type" placeholder="请选择类型" clearable>
            <el-option label="客户" value="customer"></el-option>
            <el-option label="司机" value="driver"></el-option>
            <el-option label="运营商" value="operator"></el-option>
            <el-option label="供应商" value="supplier"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="合作等级">
          <el-select v-model="searchForm.level" placeholder="请选择等级" clearable>
            <el-option label="普通" value="normal"></el-option>
            <el-option label="优质" value="premium"></el-option>
            <el-option label="战略" value="strategic"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 数据表格 -->
      <el-table
        :data="partnerList"
        v-loading="loading"
        stripe
        border
        @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column prop="partner_code" label="合作伙伴编码" width="120" align="center"></el-table-column>
        <el-table-column prop="partner_name" label="合作伙伴名称" width="200" show-overflow-tooltip align="center"></el-table-column>
        <el-table-column prop="partner_type" label="合作伙伴类型" width="120" align="center">
          <template slot-scope="scope">
            <el-tag :type="getTypeTagType(scope.row.partner_type)">
              {{ getTypeLabel(scope.row.partner_type) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="contact_person" label="联系人" width="120" align="center"></el-table-column>
        <el-table-column prop="contact_phone" label="联系电话" width="150" align="center"></el-table-column>
        <el-table-column prop="service_area" label="服务区域" width="150" show-overflow-tooltip align="center"></el-table-column>
        <el-table-column prop="cooperation_level" label="合作等级" width="120" align="center">
          <template slot-scope="scope">
            <el-tag :type="getLevelTagType(scope.row.cooperation_level)">
              {{ getLevelLabel(scope.row.cooperation_level) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="credit_rating" label="信用评级" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getRatingTagType(scope.row.credit_rating)">
              {{ scope.row.credit_rating }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220" fixed="right" align="center">
          <template slot-scope="scope">
            <div class="operation-buttons">
              <el-button 
                size="mini" 
                type="info" 
                @click="handleView(scope.row)"
                icon="el-icon-view"
                title="查看详情">
                查看
              </el-button>
              <el-button 
                size="mini" 
                type="primary" 
                @click="handleEdit(scope.row)"
                icon="el-icon-edit"
                title="编辑信息">
                编辑
              </el-button>
              <el-button 
                size="mini" 
                type="danger" 
                @click="handleDelete(scope.row)"
                icon="el-icon-delete"
                title="删除合作伙伴">
                删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页组件 -->
      <div class="pagination-wrapper" v-if="total > 0">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pagination.currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pagination.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
        </el-pagination>
      </div>
    </el-card>
  </div>
</template>

<script>
import PartnerApi from '@/api/Partner'

export default {
  name: 'PartnerList',
  data() {
    return {
      loading: false,
      partnerList: [],
      total: 0,
      pagination: {
        currentPage: 1,
        pageSize: 10
      },
      searchForm: {
        name: '',
        type: '',
        level: ''
      },
      selectedRows: []
    }
  },

  mounted() {
    this.loadPartnerList()
  },

  methods: {
    // 加载合作伙伴列表
    async loadPartnerList() {
      this.loading = true
      try {
        const params = {
          page: this.pagination.currentPage,
          size: this.pagination.pageSize,
          ...this.searchForm
        }

        const response = await PartnerApi.getPartnerList(params)
        // 统一兼容：{ data: { records,total,size,current } } 或 { success,data } 或直接数组
        const data = response?.data
        if (data && data.records) {
          this.partnerList = data.records.map(PartnerApi.__toSnake)
          this.total = data.total ?? 0
          this.pagination.currentPage = data.current || this.pagination.currentPage
          this.pagination.pageSize = data.size || this.pagination.pageSize
        } else if (Array.isArray(data)) {
          this.partnerList = data.map(PartnerApi.__toSnake)
          this.total = response.total || this.partnerList.length
        } else if (response && response.success && response.data) {
          this.partnerList = response.data.records?.map(PartnerApi.__toSnake) || []
          this.total = response.data.total || 0
          this.pagination.currentPage = response.data.current || this.pagination.currentPage
          this.pagination.pageSize = response.data.size || this.pagination.pageSize
        } else {
          // 如果响应格式不正确，显示错误信息
          this.$message.warning('API响应格式异常，请联系管理员')
          this.partnerList = []
          this.total = 0
        }
      } catch (error) {
        console.error('加载合作伙伴列表失败:', error)
        if (error.response) {
          // 服务器返回错误状态码
          const status = error.response.status
          if (status === 401) {
            this.$message.error('登录已过期，请重新登录')
          } else if (status === 403) {
            this.$message.error('没有权限访问合作伙伴数据')
          } else if (status === 404) {
            this.$message.error('合作伙伴管理接口不存在，请联系管理员')
          } else if (status >= 500) {
            this.$message.error('服务器内部错误，请稍后重试')
          } else {
            this.$message.error(`请求失败: ${error.response.data?.message || '未知错误'}`)
          }
        } else if (error.request) {
          // 网络错误
          this.$message.error('网络连接失败，请检查网络设置')
        } else {
          // 其他错误
          this.$message.error('加载合作伙伴列表失败，请稍后重试')
        }
        
        // 清空数据
        this.partnerList = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },

    normalizeTypeKey(type) {
      if (!type) return ''
      const raw = String(type).trim()
      const lower = raw.toLowerCase()
      const alias = {
        customer: 'customer',
        driver: 'driver',
        operator: 'operator',
        supplier: 'supplier',
        carrier: 'operator',
        customer_enum: 'customer',
        driver_enum: 'driver',
        operator_enum: 'operator',
        supplier_enum: 'supplier',
        customer_cn: 'customer',
        driver_cn: 'driver',
        operator_cn: 'operator',
        supplier_cn: 'supplier',
        '客户': 'customer',
        '司机': 'driver',
        '运营商': 'operator',
        '承运商': 'operator',
        '供应商': 'supplier',
        CUSTOMER: 'customer',
        DRIVER: 'driver',
        OPERATOR: 'operator',
        SUPPLIER: 'supplier',
        CARRIER: 'operator'
      }
      return alias[raw] || alias[lower] || lower
    },

    getTypeLabel(type) {
      const key = this.normalizeTypeKey(type)
      const typeMap = {
        'customer': '客户',
        'driver': '司机',
        'operator': '运营商',
        'supplier': '供应商',
        'carrier': '运营商'
      }
      return typeMap[key] || (type || '未知')
    },

    getTypeTagType(type) {
      const key = this.normalizeTypeKey(type)
      const tagMap = {
        'customer': 'success',
        'driver': 'primary',
        'operator': 'warning',
        'supplier': 'info',
        'carrier': 'warning'
      }
      return tagMap[key] || 'info'
    },

    // 获取等级标签
    getLevelLabel(level) {
      const k = level ? String(level).toLowerCase() : ''
      const levelMap = {
        'normal': '普通',
        'premium': '优质',
        'strategic': '战略',
        '普通': '普通',
        '优质': '优质',
        '战略': '战略'
      }
      return levelMap[k] || levelMap[level] || (level || '—')
    },

    getLevelTagType(level) {
      const tagMap = {
        'normal': 'info',
        'premium': 'success',
        'strategic': 'warning'
      }
      return tagMap[level] || 'info'
    },

    // 获取评级标签
    getRatingTagType(rating) {
      if (rating === 'A+') return 'success'
      if (rating === 'A') return 'primary'
      if (rating === 'A-') return 'warning'
      if (rating === 'B+') return 'warning'
      if (rating === 'B') return 'warning'
      if (rating === 'B-') return 'danger'
      if (rating === 'C') return 'danger'
      return 'info'
    },

    // 处理搜索
    handleSearch() {
      this.pagination.currentPage = 1
      this.loadPartnerList()
    },

    // 重置搜索
    handleReset() {
      this.searchForm = {
        name: '',
        type: '',
        level: ''
      }
      this.pagination.currentPage = 1
      this.loadPartnerList()
    },

    // 处理选择变化
    handleSelectionChange(selection) {
      this.selectedRows = selection
    },

    // 新增合作伙伴
    handleAddPartner() {
      this.$router.push('/partner/add')
    },

    // 查看合作伙伴
    handleView(row) {
      this.$router.push(`/partner/view/${row.id}`)
    },

    // 编辑合作伙伴
    handleEdit(row) {
      this.$router.push(`/partner/edit/${row.id}`)
    },

    // 删除合作伙伴
    async handleDelete(row) {
      try {
        await this.$confirm(`确定要删除合作伙伴"${row.partner_name}"吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await PartnerApi.deletePartner(row.id)
        this.$message.success('删除成功')
        this.loadPartnerList()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除失败:', error)
          if (error.response) {
            const status = error.response.status
            if (status === 404) {
              this.$message.error('合作伙伴不存在或已被删除')
            } else if (status === 403) {
              this.$message.error('没有权限删除合作伙伴')
            } else {
              this.$message.error(`删除失败: ${error.response.data?.message || '未知错误'}`)
            }
          } else {
            this.$message.error('删除失败，请稍后重试')
          }
        }
      }
    },

    // 处理分页大小变化
    handleSizeChange(size) {
      this.pagination.pageSize = size
      this.pagination.currentPage = 1
      this.loadPartnerList()
    },

    // 处理当前页变化
    handleCurrentChange(page) {
      this.pagination.currentPage = page
      this.loadPartnerList()
    },

    // 导出数据
    async handleExport() {
      try {
        if (this.partnerList.length === 0) {
          this.$message.warning('没有数据可导出')
          return
        }
        
        const params = {
          ...this.searchForm,
          selectedIds: this.selectedRows.map(row => row.id)
        }
        
        this.$message.info('正在导出数据，请稍候...')
        const response = await PartnerApi.exportPartner(params)
        
        // 创建下载链接
        const blob = new Blob([response.data], { 
          type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' 
        })
        const url = window.URL.createObjectURL(blob)
        const link = document.createElement('a')
        link.href = url
        link.download = `合作伙伴数据_${new Date().toISOString().split('T')[0]}.xlsx`
        document.body.appendChild(link)
        link.click()
        document.body.removeChild(link)
        window.URL.revokeObjectURL(url)
        
        this.$message.success('导出成功')
      } catch (error) {
        console.error('导出失败:', error)
        if (error.response) {
          const status = error.response.status
          if (status === 403) {
            this.$message.error('没有权限导出数据')
          } else if (status === 404) {
            this.$message.error('导出接口不存在，请联系管理员')
          } else {
            this.$message.error(`导出失败: ${error.response.data?.message || '未知错误'}`)
          }
        } else {
          this.$message.error('导出失败，请稍后重试')
        }
      }
    }
  }
}
</script>

<style scoped>
.partner-list {
  padding: 20px;
}

.list-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.search-form {
  margin-bottom: 20px;
  padding: 20px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.pagination-wrapper {
  margin-top: 20px;
  text-align: right;
}

.operation-buttons {
  display: flex;
  gap: 8px;
  justify-content: center;
  align-items: center;
}

.operation-buttons .el-button {
  min-width: 60px;
  height: 28px;
  padding: 0 12px;
  font-size: 12px;
}
</style>
