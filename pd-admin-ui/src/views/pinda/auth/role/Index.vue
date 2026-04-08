<template>
  <div class="app-container">
    <div class="filter-container">
      <label style="color:#909399;font-weight:500;">角色名称：</label>
      <el-input
        v-model="queryParams.name"
        placeholder="请输入角色名称"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">角色编码：</label>
      <el-input
        v-model="queryParams.code"
        placeholder="请输入角色编码"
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
      <el-dropdown
        class="filter-item"
        trigger="click"
      >
        <el-button
          style="height:40px;margin-top:6px;background-color: #fff;color: #606266;border-color: #DCDFE6"
        >
          更多操作
          <i class="el-icon-arrow-down el-icon--right" />
        </el-button>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item @click.native="add">新增角色</el-dropdown-item>
          <el-dropdown-item @click.native="batchDelete">批量删除</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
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
          label="角色名称"
          prop="name"
          min-width="150px"
        />
        <el-table-column
          label="角色编码"
          prop="code"
          min-width="150px"
        />
        <el-table-column
          label="描述"
          prop="description"
          min-width="200px"
        />
        <el-table-column
          label="排序"
          prop="sort"
          width="80px"
          align="center"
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
          width="160px"
          align="center"
        >
          <template slot-scope="scope">
            {{ scope.row.createTime | parseTime }}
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
              type="success"
              @click="assignPermissions(scope.row)"
            >分配权限</el-button>
            <el-button
              size="mini"
              type="danger"
              @click="remove(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 角色编辑对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
      @close="resetForm"
    >
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="角色名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入角色名称" />
        </el-form-item>
        <el-form-item label="角色编码" prop="code">
          <el-input v-model="form.code" placeholder="请输入角色编码" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入描述"
          />
        </el-form-item>
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="form.sort" :min="0" :max="999" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="1">启用</el-radio>
            <el-radio label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>

    <!-- 分配权限对话框 -->
    <el-dialog
      title="分配权限"
      :visible.sync="permissionDialogVisible"
      width="600px"
    >
      <el-tree
        ref="permissionTree"
        :data="permissionTree"
        :props="{ label: 'name', children: 'children' }"
        show-checkbox
        node-key="id"
        default-expand-all
      />
      <div slot="footer" class="dialog-footer">
        <el-button @click="permissionDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitPermissionAssignment">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getRoleList, createRole, updateRole, deleteRole, batchDeleteRole, getPermissionsByRoleId, assignPermissionsToRole } from '@/api/Role'
import { getPermissionTree } from '@/api/Permission'

export default {
  name: 'RoleIndex',
  data() {
    return {
      loading: false,
      tableData: [],
      selectedRows: [],
      queryParams: {
        name: '',
        code: '',
        status: ''
      },
      dialogVisible: false,
      dialogTitle: '',
      form: {
        id: null,
        name: '',
        code: '',
        description: '',
        sort: 0,
        status: '1'
      },
      rules: {
        name: [
          { required: true, message: '请输入角色名称', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '请输入角色编码', trigger: 'blur' }
        ]
      },
      permissionDialogVisible: false,
      permissionTree: [],
      currentRole: null
    }
  },
  created() {
    this.getList()
  },
  methods: {
    async getList() {
      this.loading = true
      try {
        const response = await getRoleList(this.queryParams)
        const payload = (response && response.data) || {}
        const pageData = payload.data || {}
        this.tableData = pageData.records || pageData.items || []
      } catch (error) {
        this.$message.error('获取角色列表失败')
        console.error(error)
      } finally {
        this.loading = false
      }
    },
    search() {
      this.getList()
    },
    reset() {
      this.queryParams = {
        name: '',
        code: '',
        status: ''
      }
      this.getList()
    },
    add() {
      this.dialogTitle = '新增角色'
      this.form = {
        id: null,
        name: '',
        code: '',
        description: '',
        sort: 0,
        status: '1'
      }
      this.dialogVisible = true
    },
    edit(row) {
      this.dialogTitle = '编辑角色'
      this.form = { ...row }
      this.dialogVisible = true
    },
    async remove(row) {
      try {
        await this.$confirm('确认删除该角色吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await deleteRole(row.id)
        this.$message.success('删除成功')
        this.getList()
      } catch (error) {
        if (error !== 'cancel') {
          this.$message.error('删除失败')
          console.error(error)
        }
      }
    },
    async batchDelete() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要删除的角色')
        return
      }
      
      try {
        await this.$confirm(`确认删除选中的 ${this.selectedRows.length} 个角色吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const ids = this.selectedRows.map(row => row.id)
        await batchDeleteRole(ids)
        this.$message.success('批量删除成功')
        this.getList()
      } catch (error) {
        if (error !== 'cancel') {
          this.$message.error('批量删除失败')
          console.error(error)
        }
      }
    },
    async submitForm() {
      try {
        await this.$refs.form.validate()
        const payload = {
          ...this.form,
          describe: this.form.description,
          dsType: 'SELF'
        }

        if (this.form.id) {
          const response = await updateRole(this.form.id, payload)
          if (!response || !response.data || (response.data.code !== 0 && response.data.code !== 200)) {
            throw new Error((response && response.data && response.data.message) || '更新失败')
          }
          this.$message.success('更新成功')
        } else {
          const response = await createRole(payload)
          if (!response || !response.data || (response.data.code !== 0 && response.data.code !== 200)) {
            const errorMsg = (response && response.data && (
            (response.data.errors && response.data.errors[0] && response.data.errors[0].defaultMessage) ||
            response.data.msg ||
            response.data.message
          )) || '创建失败'
          throw new Error(errorMsg)
          }
          this.$message.success('创建成功')
        }
        
        this.dialogVisible = false
        this.getList()
      } catch (error) {
        this.$message.error(error.message || '提交表单失败')
        console.error('提交表单失败:', error)
      }
    },
    resetForm() {
      this.$refs.form.resetFields()
    },
    async assignPermissions(row) {
      this.currentRole = row
      this.permissionDialogVisible = true
      
      try {
        // 获取权限树
        const treeResponse = await getPermissionTree()
        const treePayload = (treeResponse && treeResponse.data) || {}
        this.permissionTree = treePayload.data || treePayload.records || []
        
        // 获取角色已有权限
        const rolePermsResponse = await getPermissionsByRoleId(row.id)
        const rolePermPayload = (rolePermsResponse && rolePermsResponse.data) || {}
        const rolePermIds = rolePermPayload.data || []
        
        // 设置选中状态
        this.$nextTick(() => {
          this.$refs.permissionTree.setCheckedKeys(rolePermIds)
        })
      } catch (error) {
        console.error('获取权限数据失败:', error)
      }
    },
    async submitPermissionAssignment() {
      try {
        const checkedKeys = this.$refs.permissionTree.getCheckedKeys()
        const halfCheckedKeys = this.$refs.permissionTree.getHalfCheckedKeys()
        const allKeys = [...checkedKeys, ...halfCheckedKeys]
        
        await assignPermissionsToRole(this.currentRole.id, allKeys)
        this.$message.success('权限分配成功')
        this.permissionDialogVisible = false
        this.getList()
      } catch (error) {
        this.$message.error('权限分配失败')
        console.error(error)
      }
    },
    onSelectChange(selection) {
      this.selectedRows = selection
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
