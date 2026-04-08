<template>
  <div class="role-management">
    <el-card>
      <div slot="header">
        <span>角色管理</span>
        <el-button style="float: right" type="primary" @click="showAddRoleDialog" v-has-action="'system.role.create'">添加角色</el-button>
      </div>
      
      <el-table :data="roleList" style="width: 100%" v-loading="loading">
        <el-table-column prop="name" label="角色名称" width="150" align="center"></el-table-column>
        <el-table-column prop="code" label="角色编码" width="150" align="center"></el-table-column>
        <el-table-column prop="description" label="角色描述" width="200" align="center"></el-table-column>
        <el-table-column prop="permissionCount" label="权限数量" width="100" align="center"></el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
              {{ scope.row.status === 'active' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center"></el-table-column>
        <el-table-column label="操作" width="250" align="center">
          <template slot-scope="scope">
            <el-button size="mini" @click="editRole(scope.row)" v-has-action="'system.role.edit'">编辑</el-button>
            <el-button size="mini" type="primary" @click="managePermission(scope.row)" v-has-action="'system.role.permission'">权限管理</el-button>
            <el-button size="mini" type="danger" @click="deleteRole(scope.row)" v-has-action="'system.role.delete'">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEditMode ? '编辑角色' : '添加角色'" :visible.sync="addRoleDialogVisible" width="500px">
      <el-form :model="roleForm" :rules="roleRules" ref="roleForm" label-width="100px">
        <el-form-item label="角色名称" prop="name">
          <el-input v-model="roleForm.name" placeholder="请输入角色名称"></el-input>
        </el-form-item>
        <el-form-item label="角色编码" prop="code">
          <el-input v-model="roleForm.code" placeholder="请输入角色编码"></el-input>
        </el-form-item>
        <el-form-item label="角色描述" prop="description">
          <el-input type="textarea" v-model="roleForm.description" placeholder="请输入角色描述" :rows="3"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addRoleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmSubmitRole" :loading="submitLoading">{{ isEditMode ? '确认保存' : '确认添加' }}</el-button>
      </div>
    </el-dialog>

    <!-- 权限管理对话框 -->
    <el-dialog title="权限管理" :visible.sync="permissionDialogVisible" width="600px">
      <el-tree
        ref="permissionTreeRef"
        :data="permissionTree"
        show-checkbox
        node-key="id"
        :props="defaultProps">
      </el-tree>
      <div slot="footer" class="dialog-footer">
        <el-button @click="permissionDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="savePermissions">保存权限</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { assignPermissionsToRole, createRole, deleteRole as removeRoleApi, getPermissionsByRoleId, getRoleList, updateRole } from '@/api/Role'
import { getPermissionList } from '@/api/Permission'
import MenuApi from '@/api/Menu'
import { canRoleAccessAction } from '@/config/actionMatrix'

export default {
  name: 'RoleManagement',
  data() {
    return {
      loading: false,
      submitLoading: false,
      roleList: [],
      currentRole: null,
      addRoleDialogVisible: false,
      isEditMode: false,
      editingRoleId: null,
      permissionDialogVisible: false,
      roleForm: {
        name: '',
        code: '',
        description: ''
      },
      roleRules: {
        name: [
          { required: true, message: '请输入角色名称', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '请输入角色编码', trigger: 'blur' }
        ]
      },
      checkedPermissions: [],
      permissionTree: [],
      menuNodeMap: {},
      defaultProps: {
        children: 'children',
        label: 'label'
      }
    }
  },
  mounted() {
    this.loadRoleList()
  },
  methods: {
    // 加载角色列表
    async loadRoleList() {
      try {
        this.loading = true
        const response = await getRoleList({ current: 1, size: 50 })
        const payload = (response && response.data) || {}
        const pageData = payload.data || {}
        const records = pageData.records || pageData.items || []
        const remoteList = records.map(role => ({
          id: role.id,
          name: role.name,
          code: role.code,
          description: role.description || role.describe,
          permissionCount: role.permissionCount || 0,
          status: role.status === true || role.status === 1 || role.status === '1' || role.status === 'active' ? 'active' : 'inactive',
          createTime: role.createTime ? this.formatDateTime(role.createTime) : new Date().toLocaleString()
        }))
        this.roleList = remoteList
      } catch (error) {
        console.error('加载角色列表失败:', error)
        this.$message.error('加载角色列表失败')
        this.roleList = []
      } finally {
        this.loading = false
      }
    },

    formatDateTime(dateTime) {
      if (!dateTime) return new Date().toLocaleString()

      // 处理数组格式的日期 [2025,8,20,23,37,46]
      if (Array.isArray(dateTime) && dateTime.length >= 6) {
        const [year, month, day, hour, minute, second] = dateTime
        return new Date(year, month - 1, day, hour, minute, second).toLocaleString()
      }

      // 处理字符串格式的日期
      if (typeof dateTime === 'string') {
        return new Date(dateTime).toLocaleString()
      }

      // 处理时间戳
      if (typeof dateTime === 'number') {
        return new Date(dateTime).toLocaleString()
      }

      return new Date().toLocaleString()
    },

    showAddRoleDialog() {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.role.create')) {
        this.$message.warning('当前角色无新增角色权限')
        return
      }
      this.isEditMode = false
      this.editingRoleId = null
      this.addRoleDialogVisible = true
      this.resetRoleForm()
    },
    
    resetRoleForm() {
      this.roleForm = {
        name: '',
        code: '',
        description: ''
      }
      if (this.$refs.roleForm) {
        this.$refs.roleForm.clearValidate()
      }
    },
    editRole(row) {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.role.edit')) {
        this.$message.warning('当前角色无编辑角色权限')
        return
      }
      this.isEditMode = true
      this.editingRoleId = row.id
      this.roleForm = {
        name: row.name,
        code: row.code,
        description: row.description
      }
      this.addRoleDialogVisible = true
    },
    normalizeMenuTree(menus = []) {
      this.menuNodeMap = {}
      const walk = (nodes = []) => nodes.map(node => {
        const rawId = Number(node.id)
        const current = {
          id: `m-${rawId}`,
          type: 'menu',
          rawId,
          label: node.label || node.name || node.title || `菜单${rawId}`,
          children: walk(node.children || [])
        }
        this.menuNodeMap[rawId] = current
        return current
      })
      return walk(menus)
    },
    appendResourcesToTree(resources = []) {
      resources.forEach(item => {
        const id = Number(item.id)
        if (!id) return
        const menuId = Number(item.menuId)
        const node = {
          id: `r-${id}`,
          type: 'resource',
          rawId: id,
          label: item.name || item.code || `资源${id}`
        }
        if (this.menuNodeMap[menuId]) {
          this.menuNodeMap[menuId].children = this.menuNodeMap[menuId].children || []
          this.menuNodeMap[menuId].children.push(node)
        } else {
          this.permissionTree.push(node)
        }
      })
    },
    async managePermission(row) {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.role.permission')) {
        this.$message.warning('当前角色无角色授权权限')
        return
      }
      try {
        this.currentRole = row
        const [menuResp, resourceResp, rolePermResp] = await Promise.all([
          MenuApi.allTree(),
          getPermissionList({ current: 1, size: 2000 }),
          getPermissionsByRoleId(row.id)
        ])
        const menuPayload = (menuResp && menuResp.data && menuResp.data.data) || []
        const resourcesPayload = (resourceResp && resourceResp.data && resourceResp.data.data) || {}
        const resources = resourcesPayload.records || resourcesPayload.items || []
        this.permissionTree = this.normalizeMenuTree(menuPayload)
        this.appendResourcesToTree(resources)
        const rolePermData = (rolePermResp && rolePermResp.data && rolePermResp.data.data) || {}
        const menuChecked = (rolePermData.menuIdList || []).map(id => `m-${id}`)
        const resourceChecked = (rolePermData.resourceIdList || []).map(id => `r-${id}`)
        this.checkedPermissions = [...menuChecked, ...resourceChecked]
        this.permissionDialogVisible = true
        this.$nextTick(() => {
          if (this.$refs.permissionTreeRef) {
            this.$refs.permissionTreeRef.setCheckedKeys(this.checkedPermissions)
          }
        })
      } catch (error) {
        console.error('获取角色权限失败:', error)
        this.$message.error('获取角色权限失败')
        this.checkedPermissions = []
        this.permissionDialogVisible = true
      }
    },
    async deleteRole(row) {
      try {
        const role = this.$store.state.account.userRole
        if (!canRoleAccessAction(role, 'system.role.delete')) {
          this.$message.warning('当前角色无删除角色权限')
          return
        }
        const response = await removeRoleApi(row.id)
        
        if (response && response.data && (response.data.code === 200 || response.data.code === 0)) {
          this.$message.success('删除成功')
          await this.loadRoleList()
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除角色失败:', error)
          this.$message.error('删除角色失败：' + (error.message || '未知错误'))
        }
      }
    },
    async confirmSubmitRole() {
      try {
        const valid = await this.$refs.roleForm.validate()
        if (!valid) return
        
        this.submitLoading = true
        
        const roleData = {
          id: this.editingRoleId,
          name: this.roleForm.name,
          code: this.roleForm.code,
          describe: this.roleForm.description,
          description: this.roleForm.description,
          dsType: 'SELF',
          status: true
        }

        const response = this.isEditMode ? await updateRole(this.editingRoleId, roleData) : await createRole(roleData)
        if (!response || !response.data || (response.data.code !== 200 && response.data.code !== 0)) {
          const errorMsg = (response && response.data && (
            (response.data.errors && response.data.errors[0] && response.data.errors[0].defaultMessage) ||
            response.data.msg ||
            response.data.message
          )) || (this.isEditMode ? '角色修改失败' : '角色创建失败')
          throw new Error(errorMsg)
        }
        
        this.$message.success(this.isEditMode ? '角色修改成功！' : '角色添加成功！')
        this.addRoleDialogVisible = false
        this.resetRoleForm()
        this.isEditMode = false
        this.editingRoleId = null
        await this.loadRoleList()
        
      } catch (error) {
        console.error('提交角色失败:', error)
        this.$message.error((this.isEditMode ? '角色修改失败：' : '角色创建失败：') + (error.message || '未知错误'))
      } finally {
        this.submitLoading = false
      }
    },
    async savePermissions() {
      try {
        if (!this.currentRole) {
          this.$message.error('请先选择角色')
          return
        }
        const checkedKeys = this.$refs.permissionTreeRef ? this.$refs.permissionTreeRef.getCheckedKeys() : []
        const halfCheckedKeys = this.$refs.permissionTreeRef ? this.$refs.permissionTreeRef.getHalfCheckedKeys() : []
        const allKeys = Array.from(new Set([...(checkedKeys || []), ...(halfCheckedKeys || [])]))
        const menuIdList = allKeys.filter(key => typeof key === 'string' && key.startsWith('m-')).map(key => Number(key.slice(2))).filter(Boolean)
        const resourceIdList = allKeys.filter(key => typeof key === 'string' && key.startsWith('r-')).map(key => Number(key.slice(2))).filter(Boolean)
        const response = await assignPermissionsToRole(this.currentRole.id, { menuIdList, resourceIdList })
        
        if (response && response.data && (response.data.code === 200 || response.data.code === 0)) {
          this.$message.success('权限保存成功！')
          this.permissionDialogVisible = false
        }
      } catch (error) {
        console.error('保存权限失败:', error)
        this.$message.error('保存权限失败：' + (error.message || '未知错误'))
      }
    }
  }
}
</script>

<style scoped>
.role-management {
  padding: 20px;
}
.dialog-footer {
  text-align: right;
}
</style>
