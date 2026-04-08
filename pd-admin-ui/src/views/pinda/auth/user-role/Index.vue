<template>
  <div class="app-container">
    <div class="filter-container">
      <label style="color:#909399;font-weight:500;">用户名：</label>
      <el-input
        v-model="queryParams.username"
        placeholder="请输入用户名"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">角色：</label>
      <el-select
        v-model="queryParams.roleId"
        placeholder="请选择角色"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      >
        <el-option
          v-for="role in roleList"
          :key="role.id"
          :label="role.name"
          :value="role.id"
        />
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
        @click="batchAssign"
      >批量分配角色</el-button>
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
          prop="username"
          min-width="120px"
        />
        <el-table-column
          label="姓名"
          prop="realName"
          min-width="120px"
        />
        <el-table-column
          label="手机号"
          prop="phone"
          min-width="130px"
        />
        <el-table-column
          label="邮箱"
          prop="email"
          min-width="180px"
        />
        <el-table-column
          label="当前角色"
          min-width="200px"
        >
          <template slot-scope="scope">
            <el-tag
              v-for="role in scope.row.roles"
              :key="role.id"
              style="margin-right: 5px;"
              type="primary"
            >
              {{ role.name }}
            </el-tag>
            <span v-if="!scope.row.roles || scope.row.roles.length === 0" style="color: #909399;">
              暂无角色
            </span>
          </template>
        </el-table-column>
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
          label="操作"
          width="200px"
          align="center"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="assignRoles(scope.row)"
            >分配角色</el-button>
            <el-button
              size="mini"
              type="info"
              @click="viewUserDetail(scope.row)"
            >查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 分配角色对话框 -->
    <el-dialog
      title="分配角色"
      :visible.sync="roleDialogVisible"
      width="600px"
    >
      <div class="role-assignment-container">
        <div class="user-info">
          <h4>用户信息</h4>
          <p><strong>用户名：</strong>{{ currentUser.username }}</p>
          <p><strong>姓名：</strong>{{ currentUser.realName }}</p>
          <p><strong>手机号：</strong>{{ currentUser.phone }}</p>
        </div>
        <div class="role-selection">
          <h4>角色选择</h4>
          <el-checkbox-group v-model="selectedRoleIds">
            <el-checkbox
              v-for="role in allRoles"
              :key="role.id"
              :label="role.id"
            >
              {{ role.name }}
              <span style="color: #909399; font-size: 12px;"> - {{ role.description }}</span>
            </el-checkbox>
          </el-checkbox-group>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="roleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitRoleAssignment">确定</el-button>
      </div>
    </el-dialog>

    <!-- 批量分配角色对话框 -->
    <el-dialog
      title="批量分配角色"
      :visible.sync="batchRoleDialogVisible"
      width="600px"
    >
      <div class="batch-role-assignment">
        <div class="selected-users">
          <h4>已选择用户 ({{ selectedRows.length }}人)</h4>
          <el-tag
            v-for="user in selectedRows"
            :key="user.id"
            style="margin: 5px;"
            closable
            @close="removeSelectedUser(user)"
          >
            {{ user.username }} - {{ user.realName }}
          </el-tag>
        </div>
        <div class="role-selection">
          <h4>选择要分配的角色</h4>
          <el-checkbox-group v-model="batchSelectedRoleIds">
            <el-checkbox
              v-for="role in roleList"
              :key="role.id"
              :label="role.id"
            >
              {{ role.name }}
            </el-checkbox>
          </el-checkbox-group>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="batchRoleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitBatchRoleAssignment">确定</el-button>
      </div>
    </el-dialog>

    <!-- 用户详情对话框 -->
    <el-dialog
      title="用户详情"
      :visible.sync="userDetailDialogVisible"
      width="500px"
    >
      <div class="user-detail">
        <div class="detail-item">
          <label>用户名：</label>
          <span>{{ currentUser.username }}</span>
        </div>
        <div class="detail-item">
          <label>姓名：</label>
          <span>{{ currentUser.realName }}</span>
        </div>
        <div class="detail-item">
          <label>手机号：</label>
          <span>{{ currentUser.phone }}</span>
        </div>
        <div class="detail-item">
          <label>邮箱：</label>
          <span>{{ currentUser.email }}</span>
        </div>
        <div class="detail-item">
          <label>状态：</label>
          <el-tag v-if="currentUser.status === '1'" type="success">启用</el-tag>
          <el-tag v-else type="danger">禁用</el-tag>
        </div>
        <div class="detail-item">
          <label>创建时间：</label>
          <span>{{ currentUser.createTime | parseTime }}</span>
        </div>
        <div class="detail-item">
          <label>角色列表：</label>
          <div class="role-tags">
            <el-tag
              v-for="role in currentUser.roles"
              :key="role.id"
              style="margin: 5px;"
              type="primary"
            >
              {{ role.name }}
            </el-tag>
            <span v-if="!currentUser.roles || currentUser.roles.length === 0" style="color: #909399;">
              暂无角色
            </span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getUserList } from '@/api/User'
import { getRoleList } from '@/api/Role'
import { getUserRolesByUserId, assignRolesToUser, batchAssignRolesToUsers } from '@/api/UserRole'

export default {
  name: 'UserRoleIndex',
  data() {
    return {
      loading: false,
      tableData: [],
      roleList: [],
      selectedRows: [],
      queryParams: {
        username: '',
        roleId: ''
      },
      roleDialogVisible: false,
      batchRoleDialogVisible: false,
      userDetailDialogVisible: false,
      currentUser: {},
      selectedRoleIds: [],
      batchSelectedRoleIds: [],
      allRoles: []
    }
  },
  created() {
    this.getList()
    this.getRoleList()
  },
  methods: {
    async getList() {
      this.loading = true
      try {
        const response = await getUserList(this.queryParams)
        const users = response.data.records || []
        
        // 获取每个用户的角色信息
        for (const user of users) {
          try {
            const roleResponse = await getUserRolesByUserId(user.id)
            user.roles = roleResponse.data || []
          } catch (error) {
            user.roles = []
          }
        }
        
        this.tableData = users
      } catch (error) {
        this.$message.error('获取用户列表失败')
        console.error(error)
      } finally {
        this.loading = false
      }
    },
    async getRoleList() {
      try {
        const response = await getRoleList({})
        this.roleList = response.data || []
        this.allRoles = response.data || []
      } catch (error) {
        console.error('获取角色列表失败:', error)
      }
    },
    search() {
      this.getList()
    },
    reset() {
      this.queryParams = {
        username: '',
        roleId: ''
      }
      this.getList()
    },
    assignRoles(row) {
      this.currentUser = row
      this.selectedRoleIds = row.roles.map(role => role.id)
      this.roleDialogVisible = true
    },
    async submitRoleAssignment() {
      try {
        await assignRolesToUser(this.currentUser.id, this.selectedRoleIds)
        this.$message.success('角色分配成功')
        this.roleDialogVisible = false
        this.getList()
      } catch (error) {
        this.$message.error('角色分配失败')
        console.error(error)
      }
    },
    batchAssign() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要分配角色的用户')
        return
      }
      this.batchRoleDialogVisible = true
    },
    async submitBatchRoleAssignment() {
      if (this.batchSelectedRoleIds.length === 0) {
        this.$message.warning('请选择要分配的角色')
        return
      }
      
      try {
        const userIds = this.selectedRows.map(user => user.id)
        await batchAssignRolesToUsers(userIds, this.batchSelectedRoleIds)
        this.$message.success('批量分配角色成功')
        this.batchRoleDialogVisible = false
        this.getList()
      } catch (error) {
        this.$message.error('批量分配角色失败')
        console.error(error)
      }
    },
    viewUserDetail(row) {
      this.currentUser = row
      this.userDetailDialogVisible = true
    },
    removeSelectedUser(user) {
      const index = this.selectedRows.findIndex(item => item.id === user.id)
      if (index > -1) {
        this.selectedRows.splice(index, 1)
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

.role-assignment-container {
  padding: 20px 0;
}

.user-info {
  margin-bottom: 20px;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 5px;
}

.user-info p {
  margin: 8px 0;
}

.role-selection h4 {
  margin-bottom: 15px;
  color: #303133;
}

.batch-role-assignment {
  padding: 20px 0;
}

.selected-users {
  margin-bottom: 20px;
}

.selected-users h4 {
  margin-bottom: 15px;
  color: #303133;
}

.role-selection h4 {
  margin-bottom: 15px;
  color: #303133;
}

.user-detail {
  padding: 20px 0;
}

.detail-item {
  display: flex;
  margin-bottom: 15px;
  align-items: flex-start;
}

.detail-item label {
  width: 100px;
  font-weight: bold;
  color: #606266;
}

.detail-item span {
  flex: 1;
  color: #303133;
}

.role-tags {
  flex: 1;
}
</style>
