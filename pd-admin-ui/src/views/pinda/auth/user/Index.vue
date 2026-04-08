<template>
  <div class="app-container">
    <div class="filter-container">
      <label style="color:#909399;font-weight:500;">用户名：</label>
      <el-input
        v-model="queryParams.account"
        placeholder="请输入用户名"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">姓名：</label>
      <el-input
        v-model="queryParams.name"
        placeholder="请输入姓名"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">手机号：</label>
      <el-input
        v-model="queryParams.mobile"
        placeholder="请输入手机号"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">状态：</label>
      <el-select
        v-model="queryParams.status"
        placeholder="请选择状态"
        style="width: 120px;"
        class="filter-item search-item"
        clearable
      >
        <el-option label="启用" value="1" />
        <el-option label="禁用" value="0" />
      </el-select>
      <el-button
        style="background-color: #E05635;color: #fff;border-radius: 5px;border-color: #DCDFE6;"
        @click="search"
      >搜索</el-button>
      <el-button
        style="background-color: #fff;color: #606266;border-radius: 5px;border-color: #DCDFE6;"
        @click="reset"
      >重置</el-button>
      <el-button
        style="background-color: #409EFF;color: #fff;border-radius: 5px;border-color: #409EFF;"
        @click="add"
      >新增用户</el-button>
    </div>

    <el-card shadow="never" style="margin-top: 10px;">
      <el-table
        ref="table"
        v-loading="loading"
        :data="tableData"
        :header-cell-style="{background:'#FCFBFF',border:'0'}"
        fit
        highlight-current-row
        style="width: 100%;"
        @selection-change="onSelectChange"
      >
        <el-table-column align="center" type="selection" width="40px" />
        <el-table-column
          label="用户名"
          prop="account"
          min-width="120px"
        />
        <el-table-column
          label="姓名"
          prop="name"
          min-width="120px"
        />
        <el-table-column
          label="手机号"
          prop="mobile"
          min-width="130px"
        />
        <el-table-column
          label="邮箱"
          prop="email"
          min-width="180px"
        />
        <el-table-column
          label="组织"
          prop="orgName"
          min-width="150px"
        />
        <el-table-column
          label="状态"
          prop="status"
          width="80px"
          align="center"
        >
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status === '1'" type="success">启用</el-tag>
            <el-tag v-else type="danger">禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          label="创建时间"
          prop="createTime"
          min-width="160px"
        >
          <template slot-scope="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column
          label="操作"
          width="200px"
          align="center"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="edit(scope.row)"
            >编辑</el-button>
            <el-button
              size="mini"
              type="danger"
              @click="deleteUser(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        :current-page="queryParams.current"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="queryParams.size"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>

    <!-- 用户编辑对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="600px"
      @close="resetForm"
    >
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="用户名" prop="account">
          <el-input v-model="form.account" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="手机号" prop="mobile">
          <el-input v-model="form.mobile" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <el-option label="启用" value="1" />
            <el-option label="禁用" value="0" />
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getUserList, createUser, updateUser, deleteUser as deleteUserApi } from '@/api/User'

export default {
  name: 'UserIndex',
  data() {
    return {
      loading: false,
      queryParams: {
        current: 1,
        size: 10,
        account: '',
        name: '',
        mobile: '',
        status: ''
      },
      tableData: [],
      total: 0,
      selectedRows: [],
      dialogVisible: false,
      dialogTitle: '',
      form: {
        id: null,
        account: '',
        name: '',
        mobile: '',
        email: '',
        status: '1'
      },
      rules: {
        account: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        mobile: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const response = await getUserList(this.queryParams)
        this.tableData = response.data.records || []
        this.total = response.data.total || 0
      } catch (error) {
        console.error('加载用户数据失败:', error)
        this.$message.error('加载用户数据失败')
      } finally {
        this.loading = false
      }
    },
    search() {
      this.queryParams.current = 1
      this.loadData()
    },
    reset() {
      this.queryParams = {
        current: 1,
        size: 10,
        account: '',
        name: '',
        mobile: '',
        status: ''
      }
      this.loadData()
    },
    add() {
      this.dialogTitle = '新增用户'
      this.dialogVisible = true
      this.form = {
        id: null,
        account: '',
        name: '',
        mobile: '',
        email: '',
        status: '1'
      }
    },
    edit(row) {
      this.dialogTitle = '编辑用户'
      this.dialogVisible = true
      this.form = { ...row }
    },
    async deleteUser(row) {
      try {
        await this.$confirm('确定要删除该用户吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await deleteUserApi({ ids: [row.id] })
        this.$message.success('删除成功')
        this.loadData()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除用户失败:', error)
          this.$message.error('删除用户失败')
        }
      }
    },
    async submitForm() {
      try {
        await this.$refs.form.validate()
        
        if (this.form.id) {
          await updateUser(this.form)
          this.$message.success('更新成功')
        } else {
          await createUser(this.form)
          this.$message.success('创建成功')
        }
        
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        console.error('提交表单失败:', error)
        this.$message.error('操作失败')
      }
    },
    resetForm() {
      this.$refs.form.resetFields()
    },
    onSelectChange(selection) {
      this.selectedRows = selection
    },
    handleSizeChange(val) {
      this.queryParams.size = val
      this.loadData()
    },
    handleCurrentChange(val) {
      this.queryParams.current = val
      this.loadData()
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleString()
    }
  }
}
</script>

<style scoped>
.filter-container {
  padding: 20px;
  background: #fff;
  border-radius: 5px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.filter-item {
  margin-right: 15px;
  margin-bottom: 10px;
}

.search-item {
  margin-bottom: 10px;
}
</style>
