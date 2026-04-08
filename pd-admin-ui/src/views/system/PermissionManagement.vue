<template>
  <div class="permission-management">
    <el-card>
      <div slot="header">
        <span>权限管理</span>
        <el-button style="float: right" type="primary" @click="showAddPermissionDialog" v-has-action="'system.permission.create'">添加权限</el-button>
      </div>
      
      <el-table :data="permissionList" style="width: 100%" v-loading="loading">
        <el-table-column prop="name" label="权限名称" width="150"></el-table-column>
        <el-table-column prop="code" label="权限编码" width="150"></el-table-column>
        <el-table-column prop="type" label="权限类型" width="100">
          <template slot-scope="scope">
            <el-tag :type="getTypeTag(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="module" label="所属模块" width="120"></el-table-column>
        <el-table-column prop="description" label="权限描述" width="200"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
              {{ scope.row.status === 'active' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template slot-scope="scope">
            <el-button size="mini" @click="editPermission(scope.row)" v-has-action="'system.permission.edit'">编辑</el-button>
            <el-button size="mini" type="danger" @click="deletePermission(scope.row)" v-has-action="'system.permission.delete'">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEditMode ? '编辑权限' : '添加权限'" :visible.sync="addPermissionDialogVisible" width="500px">
      <el-form :model="permissionForm" :rules="permissionRules" ref="permissionForm" label-width="100px">
        <el-form-item label="权限名称" prop="name">
          <el-input v-model="permissionForm.name" placeholder="请输入权限名称"></el-input>
        </el-form-item>
        <el-form-item label="权限编码" prop="code">
          <el-input v-model="permissionForm.code" placeholder="请输入权限编码"></el-input>
        </el-form-item>
        <el-form-item label="权限类型" prop="type">
          <el-select v-model="permissionForm.type" placeholder="请选择权限类型">
            <el-option label="菜单权限" value="menu"></el-option>
            <el-option label="操作权限" value="operation"></el-option>
            <el-option label="数据权限" value="data"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属模块" prop="module">
          <el-select v-model="permissionForm.module" placeholder="请选择所属模块">
            <el-option label="订单管理" value="order"></el-option>
            <el-option label="客户管理" value="customer"></el-option>
            <el-option label="运输管理" value="transport"></el-option>
            <el-option label="系统管理" value="system"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="权限描述" prop="description">
          <el-input type="textarea" v-model="permissionForm.description" placeholder="请输入权限描述" :rows="3"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addPermissionDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmSubmitPermission" :loading="submitLoading">{{ isEditMode ? '确认保存' : '确认添加' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { createPermission, deletePermission, getPermissionList, updatePermission } from '@/api/Permission'
import { canRoleAccessAction } from '@/config/actionMatrix'

export default {
  name: 'PermissionManagement',
  data() {
    return {
      loading: false,
      submitLoading: false,
      permissionList: [],
      addPermissionDialogVisible: false,
      isEditMode: false,
      editingPermissionId: null,
      permissionForm: {
        id: null,
        name: '',
        code: '',
        type: '',
        module: '',
        description: '',
        method: '',
        url: '',
        menuId: null
      },
      permissionRules: {
        name: [
          { required: true, message: '请输入权限名称', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '请输入权限编码', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择权限类型', trigger: 'change' }
        ],
        module: [
          { required: true, message: '请选择所属模块', trigger: 'change' }
        ]
      }
    }
  },
  mounted() {
    this.loadPermissionList()
  },
  methods: {
    normalizePermission(permission = {}, fallback = {}) {
      const method = permission.method || fallback.method || ''
      const url = permission.url || fallback.url || ''
      const rawType = permission.type || fallback.type || ''
      const inferType = rawType || (method === 'GET' ? 'menu' : (method === 'PUT' ? 'data' : 'operation'))
      const rawCode = permission.code || fallback.code || ''
      const inferModule = permission.module || fallback.module || (rawCode.includes(':') ? rawCode.split(':')[0] : (url.split('/').filter(Boolean)[1] || 'system'))
      const rawStatus = permission.status
      const status = rawStatus === 'active' || rawStatus === true || rawStatus === 1 || rawStatus === '1' ? 'active' : (rawStatus === undefined || rawStatus === null ? 'active' : 'inactive')
      return {
        id: permission.id || fallback.id || `mock-${Date.now()}`,
        name: permission.name || fallback.name || '',
        code: rawCode,
        type: inferType,
        module: inferModule,
        description: permission.description || permission.describe || permission.describe_ || fallback.description || '',
        status,
        method,
        url,
        menuId: permission.menuId || fallback.menuId || null
      }
    },
    async loadPermissionList() {
      try {
        this.loading = true
        const response = await getPermissionList({ current: 1, size: 50 })
        const payload = (response && response.data) || {}
        const pageData = payload.data || {}
        const records = pageData.records || pageData.items || []
        this.permissionList = records.map(permission => this.normalizePermission(permission))
      } catch (error) {
        console.error('加载权限列表失败:', error)
        this.$message.error('加载权限列表失败')
        this.permissionList = []
      } finally {
        this.loading = false
      }
    },
    getTypeTag(type) {
      const typeMap = {
        'menu': 'success',
        'operation': 'warning',
        'data': 'info'
      }
      return typeMap[type] || 'info'
    },
    showAddPermissionDialog() {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.permission.create')) {
        this.$message.warning('当前角色无新增权限权限')
        return
      }
      this.isEditMode = false
      this.editingPermissionId = null
      this.addPermissionDialogVisible = true
      this.resetPermissionForm()
    },
    
    resetPermissionForm() {
      const defaults = {
        id: null,
        name: '',
        code: '',
        type: '',
        module: '',
        description: '',
        method: '',
        url: '',
        menuId: null
      }
      if (this.$refs.permissionForm && typeof this.$refs.permissionForm.resetFields === 'function') {
        this.$refs.permissionForm.resetFields()
      }
      this.permissionForm = { ...defaults }
    },
    editPermission(row) {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.permission.edit')) {
        this.$message.warning('当前角色无编辑权限权限')
        return
      }
      this.isEditMode = true
      this.editingPermissionId = row.id
      this.permissionForm = {
        id: row.id,
        name: row.name,
        code: row.code,
        type: row.type || 'operation',
        module: row.module || 'system',
        description: row.description || '',
        method: row.method || '',
        url: row.url || '',
        menuId: row.menuId || null
      }
      this.addPermissionDialogVisible = true
    },
    async deletePermission(row) {
      try {
        if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.permission.delete')) {
          this.$message.warning('当前角色无删除权限权限')
          return
        }
        await this.$confirm('确认删除权限？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const response = await deletePermission(row.id)
        
        if (response && response.data && (response.data.code === 200 || response.data.code === 0)) {
          this.$message.success('删除成功')
          await this.loadPermissionList()
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除权限失败:', error)
          this.$message.error('删除权限失败：' + (error.message || '未知错误'))
        }
      }
    },
    buildPermissionPayload() {
      const methodByType = {
        menu: 'GET',
        operation: 'POST',
        data: 'PUT'
      }
      const method = this.permissionForm.method || methodByType[this.permissionForm.type] || 'POST'
      const module = this.permissionForm.module || 'system'
      const code = this.permissionForm.code || ''
      const fallbackUrl = `/authority/${module}/${code}`
      return {
        id: this.editingPermissionId,
        name: this.permissionForm.name,
        code,
        method,
        url: this.permissionForm.url || fallbackUrl,
        menuId: this.permissionForm.menuId,
        describe: this.permissionForm.description
      }
    },
    async confirmSubmitPermission() {
      try {
        const valid = await this.$refs.permissionForm.validate()
        if (!valid) return
        
        this.submitLoading = true
        const permissionData = this.buildPermissionPayload()
        const response = this.isEditMode
          ? await updatePermission(this.editingPermissionId, permissionData)
          : await createPermission(permissionData)
        
        if (!response || !response.data || (response.data.code !== 200 && response.data.code !== 0)) {
          throw new Error((response && response.data && response.data.msg) || (this.isEditMode ? '权限修改失败' : '权限创建失败'))
        }
        this.$message.success(this.isEditMode ? '权限修改成功！' : '权限添加成功！')
        this.addPermissionDialogVisible = false
        this.isEditMode = false
        this.editingPermissionId = null
        this.resetPermissionForm()
        await this.loadPermissionList()
        
      } catch (error) {
        console.error('提交权限失败:', error)
        this.$message.error((this.isEditMode ? '权限修改失败：' : '权限创建失败：') + (error.message || '未知错误'))
      } finally {
        this.submitLoading = false
      }
    }
  }
}
</script>

<style scoped>
.permission-management {
  padding: 20px;
}
.dialog-footer {
  text-align: right;
}
</style>
