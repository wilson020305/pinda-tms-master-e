<template>
  <div class="user-management">
    <el-card>
      <div slot="header">
        <span>用户管理</span>
        <el-button style="float: right" type="primary" @click="showAddUserDialog" v-has-action="'system.user.create'">添加用户</el-button>
      </div>
      
      <el-table :data="userList" style="width: 100%" v-loading="loading">
        <el-table-column prop="username" label="用户名" width="120" align="center"></el-table-column>
        <el-table-column prop="realName" label="真实姓名" width="120" align="center"></el-table-column>
        <el-table-column prop="phone" label="联系电话" width="120" align="center"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="180" align="center"></el-table-column>
        <el-table-column prop="role" label="角色" width="120" align="center">
          <template slot-scope="scope">
            <el-tag :type="getRoleType(scope.row.role)">{{ getRoleLabel(scope.row.role) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'active' ? 'success' : 'danger'">
              {{ scope.row.status === 'active' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center"></el-table-column>
        <el-table-column label="操作" width="200" align="center">
          <template slot-scope="scope">
            <el-button size="mini" @click="editUser(scope.row)" v-has-action="'system.user.edit'">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteUser(scope.row)" v-has-action="'system.user.delete'">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEditMode ? '编辑用户' : '添加用户'" :visible.sync="addUserDialogVisible" width="500px">
      <el-form :model="userForm" :rules="userFormRules" ref="userForm" label-width="100px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="userForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="真实姓名" prop="realName">
          <el-input v-model="userForm.realName" placeholder="请输入真实姓名"></el-input>
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="userForm.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="userForm.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="userForm.role" placeholder="请选择角色">
            <el-option label="运力调度专员" :value="ROLE_CODES.ROLE_FLEET_DISPATCHER"></el-option>
            <el-option label="对账结算专员" :value="ROLE_CODES.ROLE_RECON_SETTLEMENT"></el-option>
            <el-option label="客户与伙伴专员" :value="ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS"></el-option>
            <el-option label="主数据管理员" :value="ROLE_CODES.ROLE_MASTERDATA_ADMIN"></el-option>
            <el-option label="运营分析主管" :value="ROLE_CODES.ROLE_OPS_ANALYST"></el-option>
            <el-option label="IAM权限管理员" :value="ROLE_CODES.ROLE_IAM_ADMIN"></el-option>
            <el-option label="平台超级管理员" :value="ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addUserDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmSubmitUser" :loading="submitLoading">{{ isEditMode ? '确认保存' : '确认添加' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { createUser, deleteUser as removeUser, getUserList, updateUser } from '@/api/User'
import { canRoleAccessAction } from '@/config/actionMatrix'
import { ROLE_CODES } from '@/config/roles'

export default {
  name: 'UserManagement',
  data() {
    return {
      loading: false,
      submitLoading: false,
      userList: [],
      addUserDialogVisible: false,
      isEditMode: false,
      editingUserId: null,
      userForm: {
        username: '',
        realName: '',
        phone: '',
        email: '',
        role: ''
      },
      userFormRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        realName: [
          { required: true, message: '请输入真实姓名', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
        ],
        role: [
          { required: true, message: '请选择角色', trigger: 'change' }
        ]
      }
    }
  },
  computed: {
    ROLE_CODES() {
      return ROLE_CODES
    }
  },
  mounted() {
    this.loadUserList()
  },
  methods: {
    // 加载用户列表
    async loadUserList() {
      try {
        this.loading = true
        const response = await getUserList({ current: 1, size: 50 })
        const payload = (response && response.data) || {}
        const pageData = payload.data || {}
        const records = pageData.items || pageData.records || []
        this.userList = records.map(user => ({
          id: user.id,
          username: user.username || user.account,
          realName: user.realName || user.name || user.nickname,
          phone: user.phone || user.mobile,
          email: user.email,
          role: user.roleCode ? user.roleCode.toLowerCase() : ROLE_CODES.ROLE_FLEET_DISPATCHER,
          status: Number(user.status) === 1 || user.status === true ? 'active' : 'inactive',
          createTime: user.createTime ? this.formatDateTime(user.createTime) : new Date().toLocaleString()
        }))
      } catch (error) {
        console.error('加载用户列表失败:', error)
        this.$message.error('加载用户列表失败')
        this.userList = []
      } finally {
        this.loading = false
      }
    },
    
    getRoleType(role) {
      const roleMap = {
        [ROLE_CODES.ROLE_FLEET_DISPATCHER]: 'info',
        [ROLE_CODES.ROLE_RECON_SETTLEMENT]: 'warning',
        [ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS]: '',
        [ROLE_CODES.ROLE_MASTERDATA_ADMIN]: 'success',
        [ROLE_CODES.ROLE_OPS_ANALYST]: 'warning',
        [ROLE_CODES.ROLE_IAM_ADMIN]: 'danger',
        [ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN]: 'danger'
      }
      return roleMap[role] || 'info'
    },

    getRoleLabel(role) {
      const roleMap = {
        [ROLE_CODES.ROLE_FLEET_DISPATCHER]: '运力调度专员',
        [ROLE_CODES.ROLE_RECON_SETTLEMENT]: '对账结算专员',
        [ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS]: '客户与伙伴专员',
        [ROLE_CODES.ROLE_MASTERDATA_ADMIN]: '主数据管理员',
        [ROLE_CODES.ROLE_OPS_ANALYST]: '运营分析主管',
        [ROLE_CODES.ROLE_IAM_ADMIN]: 'IAM权限管理员',
        [ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN]: '平台超级管理员'
      }
      return roleMap[role] || role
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
    
    showAddUserDialog() {
      this.isEditMode = false
      this.editingUserId = null
      this.addUserDialogVisible = true
      this.resetUserForm()
    },
    
    resetUserForm() {
      this.userForm = {
        username: '',
        realName: '',
        phone: '',
        email: '',
        role: ''
      }
      if (this.$refs.userForm) {
        this.$refs.userForm.clearValidate()
      }
    },
    
    editUser(row) {
      if (!canRoleAccessAction(this.$store.state.account.userRole, 'system.user.edit')) {
        this.$message.warning('当前角色无编辑用户权限')
        return
      }
      this.isEditMode = true
      this.editingUserId = row.id
      this.userForm = {
        username: row.username || '',
        realName: row.realName || '',
        phone: row.phone || '',
        email: row.email || '',
        role: row.role || ROLE_CODES.ROLE_FLEET_DISPATCHER
      }
      this.addUserDialogVisible = true
    },
    
    async deleteUser(row) {
      const role = this.$store.state.account.userRole
      if (!canRoleAccessAction(role, 'system.user.delete')) {
        this.$message.warning('当前角色无删除用户权限')
        return
      }
      try {
        await removeUser(row.id)
        this.$message.success('删除成功')
        await this.loadUserList()
      } catch (error) {
        console.error('删除用户失败:', error)
        this.$message.error('删除用户失败：' + (error.message || '未知错误'))
      }
    },
    
    async confirmSubmitUser() {
      try {
        const valid = await this.$refs.userForm.validate()
        if (!valid) return
        
        this.submitLoading = true

        const userData = {
          id: this.editingUserId,
          account: this.userForm.username,
          username: this.userForm.username,
          name: this.userForm.realName,
          realName: this.userForm.realName,
          mobile: this.userForm.phone,
          phone: this.userForm.phone,
          email: this.userForm.email,
          role: this.userForm.role
        }
        if (this.isEditMode) {
          await updateUser(userData)
          this.$message.success('用户修改成功！')
        } else {
          await createUser(userData)
          this.$message.success('用户添加成功！')
        }
        this.addUserDialogVisible = false
        await this.loadUserList()
        
      } catch (error) {
        console.error('创建用户失败:', error)
        let errorMessage = '创建用户失败'

        // 处理后端返回的错误信息
        if (error.response && error.response.data) {
          if (error.response.data.msg) {
            errorMessage = error.response.data.msg
          } else if (error.response.data.message) {
            errorMessage = error.response.data.message
          }
        } else if (error.message) {
          errorMessage = error.message
        }

        this.$message.error(errorMessage)
      } finally {
        this.submitLoading = false
      }
    }
  }
}
</script>

<style scoped>
.user-management {
  padding: 20px;
}
.dialog-footer {
  text-align: right;
}
</style>
