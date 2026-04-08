<template>
  <div class="workflow-list">
    <!-- 搜索区域 -->
    <div class="search-area">
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="工作流名称">
          <el-input
            v-model="searchForm.name"
            placeholder="请输入工作流名称"
            clearable
            style="width: 200px"
          />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="searchForm.type" placeholder="请选择类型" clearable style="width: 150px">
            <el-option label="订单处理" value="ORDER_PROCESSING" />
            <el-option label="货物跟踪" value="CARGO_TRACKING" />
            <el-option label="运输调度" value="TRANSPORT_DISPATCH" />
            <el-option label="异常处理" value="EXCEPTION_HANDLING" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable style="width: 120px">
            <el-option label="活跃" value="ACTIVE" />
            <el-option label="停用" value="INACTIVE" />
            <el-option label="暂停" value="PAUSED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 操作按钮区域 -->
    <div class="action-area">
      <el-button type="primary" @click="handleCreate">新建工作流</el-button>
      <el-button type="success" @click="handleBatchStart" :disabled="!selectedRows.length">批量启动</el-button>
      <el-button type="warning" @click="handleBatchStop" :disabled="!selectedRows.length">批量停止</el-button>
    </div>

    <!-- 表格区域 -->
    <div class="table-area">
      <el-table
        v-loading="loading"
        :data="tableData"
        @selection-change="handleSelectionChange"
        stripe
        border
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="工作流名称" min-width="150" />
        <el-table-column prop="type" label="类型" width="120">
          <template slot-scope="scope">
            <el-tag :type="getTypeTagType(scope.row.type)">{{ getTypeText(scope.row.type) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusTagType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="enabled" label="启用状态" width="100">
          <template slot-scope="scope">
            <el-switch
              v-model="scope.row.enabled"
              @change="handleToggleEnabled(scope.row)"
            />
          </template>
        </el-table-column>
        <el-table-column prop="priority" label="优先级" width="80" />
        <el-table-column prop="executionCount" label="执行次数" width="100" />
        <el-table-column prop="successCount" label="成功次数" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="160">
          <template slot-scope="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleView(scope.row)">查看</el-button>
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="success" @click="handleStart(scope.row)" v-if="scope.row.status !== 'ACTIVE'">启动</el-button>
            <el-button size="mini" type="warning" @click="handleStop(scope.row)" v-if="scope.row.status === 'ACTIVE'">停止</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 分页区域 -->
    <div class="pagination-area">
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pagination.current"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="pagination.size"
        layout="total, sizes, prev, pager, next, jumper"
        :total="pagination.total"
      />
    </div>

    <!-- 创建/编辑对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="800px"
      @close="handleDialogClose"
    >
      <workflow-form
        ref="workflowForm"
        :form-data="currentWorkflow"
        :is-edit="isEdit"
        @submit="handleFormSubmit"
      />
    </el-dialog>

    <!-- 查看详情对话框 -->
    <el-dialog
      title="工作流详情"
      :visible.sync="detailDialogVisible"
      width="1000px"
    >
      <workflow-detail
        :workflow="currentWorkflow"
        @close="detailDialogVisible = false"
      />
    </el-dialog>
  </div>
</template>

<script>
import { getWorkflowList, createWorkflow, updateWorkflow, deleteWorkflow, startWorkflow, stopWorkflow } from '@/api/workflow'
import WorkflowForm from './components/WorkflowForm'
import WorkflowDetail from './components/WorkflowDetail'

export default {
  name: 'WorkflowList',
  components: {
    WorkflowForm,
    WorkflowDetail
  },
  data() {
    return {
      loading: false,
      tableData: [],
      selectedRows: [],
      searchForm: {
        name: '',
        type: '',
        status: ''
      },
      pagination: {
        current: 1,
        size: 10,
        total: 0
      },
      dialogVisible: false,
      detailDialogVisible: false,
      isEdit: false,
      currentWorkflow: {}
    }
  },
  computed: {
    dialogTitle() {
      return this.isEdit ? '编辑工作流' : '新建工作流'
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    // 加载数据
    async loadData() {
      this.loading = true
      try {
        const params = {
          current: this.pagination.current,
          size: this.pagination.size,
          ...this.searchForm
        }
        const response = await getWorkflowList(params)
        if (response.success) {
          this.tableData = response.data.records
          this.pagination.total = response.data.total
        }
      } catch (error) {
        this.$message.error('加载数据失败：' + error.message)
      } finally {
        this.loading = false
      }
    },

    // 搜索
    handleSearch() {
      this.pagination.current = 1
      this.loadData()
    },

    // 重置
    handleReset() {
      this.searchForm = {
        name: '',
        type: '',
        status: ''
      }
      this.pagination.current = 1
      this.loadData()
    },

    // 新建
    handleCreate() {
      this.isEdit = false
      this.currentWorkflow = {}
      this.dialogVisible = true
    },

    // 编辑
    handleEdit(row) {
      this.isEdit = true
      this.currentWorkflow = { ...row }
      this.dialogVisible = true
    },

    // 查看
    handleView(row) {
      this.currentWorkflow = { ...row }
      this.detailDialogVisible = true
    },

    // 启动工作流
    async handleStart(row) {
      try {
        await startWorkflow(row.id)
        this.$message.success('工作流启动成功')
        this.loadData()
      } catch (error) {
        this.$message.error('启动失败：' + error.message)
      }
    },

    // 停止工作流
    async handleStop(row) {
      try {
        await stopWorkflow(row.id)
        this.$message.success('工作流停止成功')
        this.loadData()
      } catch (error) {
        this.$message.error('停止失败：' + error.message)
      }
    },

    // 删除
    handleDelete(row) {
      this.$confirm('确定要删除这个工作流吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await deleteWorkflow(row.id)
          this.$message.success('删除成功')
          this.loadData()
        } catch (error) {
          this.$message.error('删除失败：' + error.message)
        }
      })
    },

    // 切换启用状态
    async handleToggleEnabled(row) {
      try {
        await updateWorkflow(row.id, { enabled: row.enabled })
        this.$message.success('状态更新成功')
      } catch (error) {
        this.$message.error('更新失败：' + error.message)
        row.enabled = !row.enabled // 回滚状态
      }
    },

    // 表格选择变化
    handleSelectionChange(selection) {
      this.selectedRows = selection
    },

    // 批量启动
    handleBatchStart() {
      // 实现批量启动逻辑
      this.$message.info('批量启动功能开发中...')
    },

    // 批量停止
    handleBatchStop() {
      // 实现批量停止逻辑
      this.$message.info('批量停止功能开发中...')
    },

    // 分页大小变化
    handleSizeChange(size) {
      this.pagination.size = size
      this.pagination.current = 1
      this.loadData()
    },

    // 当前页变化
    handleCurrentChange(current) {
      this.pagination.current = current
      this.loadData()
    },

    // 对话框关闭
    handleDialogClose() {
      this.currentWorkflow = {}
    },

    // 表单提交
    async handleFormSubmit(formData) {
      try {
        if (this.isEdit) {
          await updateWorkflow(this.currentWorkflow.id, formData)
          this.$message.success('更新成功')
        } else {
          await createWorkflow(formData)
          this.$message.success('创建成功')
        }
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        this.$message.error('操作失败：' + error.message)
      }
    },

    // 格式化日期
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleString()
    },

    // 获取类型标签类型
    getTypeTagType(type) {
      const typeMap = {
        'ORDER_PROCESSING': 'primary',
        'CARGO_TRACKING': 'success',
        'TRANSPORT_DISPATCH': 'warning',
        'EXCEPTION_HANDLING': 'danger'
      }
      return typeMap[type] || 'info'
    },

    // 获取类型文本
    getTypeText(type) {
      const typeMap = {
        'ORDER_PROCESSING': '订单处理',
        'CARGO_TRACKING': '货物跟踪',
        'TRANSPORT_DISPATCH': '运输调度',
        'EXCEPTION_HANDLING': '异常处理'
      }
      return typeMap[type] || type
    },

    // 获取状态标签类型
    getStatusTagType(status) {
      const statusMap = {
        'ACTIVE': 'success',
        'INACTIVE': 'info',
        'PAUSED': 'warning'
      }
      return statusMap[status] || 'info'
    },

    // 获取状态文本
    getStatusText(status) {
      const statusMap = {
        'ACTIVE': '活跃',
        'INACTIVE': '停用',
        'PAUSED': '暂停'
      }
      return statusMap[status] || status
    }
  }
}
</script>

<style scoped>
.workflow-list {
  padding: 20px;
}

.search-area {
  background: #fff;
  padding: 20px;
  margin-bottom: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.action-area {
  margin-bottom: 20px;
}

.table-area {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.pagination-area {
  margin-top: 20px;
  text-align: right;
}
</style>
