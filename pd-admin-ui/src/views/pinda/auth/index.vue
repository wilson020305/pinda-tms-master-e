<template>
  <div class="app-container">
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card shadow="never" class="welcome-card">
          <div class="welcome-header">
            <h2>用户权限管理系统</h2>
            <p>管理系统的用户、角色、权限及其关联关系</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card shadow="never" class="feature-card" @click.native="navigateTo('/auth/user')">
          <div class="feature-content">
            <div class="feature-icon">
              <i class="el-icon-user"></i>
            </div>
            <div class="feature-info">
              <h3>用户管理</h3>
              <p>管理系统用户信息，包括添加、编辑、删除用户</p>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="never" class="feature-card" @click.native="navigateTo('/auth/role')">
          <div class="feature-content">
            <div class="feature-icon">
              <i class="el-icon-s-check"></i>
            </div>
            <div class="feature-info">
              <h3>角色管理</h3>
              <p>管理系统角色，定义角色的权限范围</p>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="never" class="feature-card" @click.native="navigateTo('/auth/permission')">
          <div class="feature-content">
            <div class="feature-icon">
              <i class="el-icon-lock"></i>
            </div>
            <div class="feature-info">
              <h3>权限管理</h3>
              <p>管理系统权限，包括菜单、按钮、API权限</p>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card shadow="never" class="feature-card" @click.native="navigateTo('/auth/user-role')">
          <div class="feature-content">
            <div class="feature-icon">
              <i class="el-icon-connection"></i>
            </div>
            <div class="feature-info">
              <h3>用户角色分配</h3>
              <p>管理用户与角色的关联关系</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">
            <span>系统统计</span>
          </div>
          <div class="statistics-container">
            <div class="stat-item">
              <div class="stat-number">{{ statistics.userCount }}</div>
              <div class="stat-label">总用户数</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">{{ statistics.roleCount }}</div>
              <div class="stat-label">总角色数</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">{{ statistics.permissionCount }}</div>
              <div class="stat-label">总权限数</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">{{ statistics.activeUserCount }}</div>
              <div class="stat-label">活跃用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">
            <span>最近操作</span>
          </div>
          <div class="recent-operations">
            <div
              v-for="operation in recentOperations"
              :key="operation.id"
              class="operation-item"
            >
              <div class="operation-icon">
                <i :class="operation.icon"></i>
              </div>
              <div class="operation-content">
                <div class="operation-title">{{ operation.title }}</div>
                <div class="operation-time">{{ operation.time }}</div>
              </div>
            </div>
            <div v-if="recentOperations.length === 0" class="no-data">
              暂无操作记录
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card shadow="never">
          <div slot="header">
            <span>快速操作</span>
          </div>
          <div class="quick-actions">
            <el-button type="primary" @click="navigateTo('/auth/user')">
              <i class="el-icon-plus"></i> 新增用户
            </el-button>
            <el-button type="success" @click="navigateTo('/auth/role')">
              <i class="el-icon-plus"></i> 新增角色
            </el-button>
            <el-button type="warning" @click="navigateTo('/auth/permission')">
              <i class="el-icon-plus"></i> 新增权限
            </el-button>
            <el-button type="info" @click="navigateTo('/auth/user-role')">
              <i class="el-icon-setting"></i> 批量分配角色
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getUserList } from '@/api/User'
import { getRoleList } from '@/api/Role'
import { getPermissionList } from '@/api/Permission'

export default {
  name: 'AuthIndex',
  data() {
    return {
      statistics: {
        userCount: 0,
        roleCount: 0,
        permissionCount: 0,
        activeUserCount: 0
      },
      recentOperations: []
    }
  },
  created() {
    this.loadStatistics()
    this.loadRecentOperations()
  },
  methods: {
    async loadStatistics() {
      try {
        // 获取用户统计
        const userResponse = await getUserList({ page: 1, size: 1 })
        this.statistics.userCount = userResponse.data.total || 0
        
        // 获取角色统计
        const roleResponse = await getRoleList({})
        this.statistics.roleCount = roleResponse.data.length || 0
        
        // 获取权限统计
        const permissionResponse = await getPermissionList({})
        this.statistics.permissionCount = permissionResponse.data.length || 0
        
        // 活跃用户数（这里简单设置为总用户数的80%）
        this.statistics.activeUserCount = Math.floor(this.statistics.userCount * 0.8)
      } catch (error) {
        console.error('加载统计数据失败:', error)
      }
    },
    loadRecentOperations() {
      // 模拟最近操作数据
      this.recentOperations = [
        {
          id: 1,
          title: '新增用户：张三',
          time: '2024-01-15 14:30:00',
          icon: 'el-icon-user-solid'
        },
        {
          id: 2,
          title: '修改角色：管理员',
          time: '2024-01-15 13:20:00',
          icon: 'el-icon-s-check'
        },
        {
          id: 3,
          title: '分配权限：用户管理',
          time: '2024-01-15 12:15:00',
          icon: 'el-icon-lock'
        },
        {
          id: 4,
          title: '用户角色分配：李四',
          time: '2024-01-15 11:45:00',
          icon: 'el-icon-connection'
        }
      ]
    },
    navigateTo(path) {
      this.$router.push(path)
    }
  }
}
</script>

<style scoped>
.welcome-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
}

.welcome-header h2 {
  margin: 0 0 10px 0;
  font-size: 28px;
  font-weight: 600;
}

.welcome-header p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.feature-card {
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
}

.feature-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
  border-color: #409EFF;
}

.feature-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.feature-icon {
  margin-right: 20px;
}

.feature-icon i {
  font-size: 48px;
  color: #409EFF;
}

.feature-info h3 {
  margin: 0 0 10px 0;
  color: #303133;
  font-size: 18px;
}

.feature-info p {
  margin: 0;
  color: #606266;
  font-size: 14px;
  line-height: 1.5;
}

.statistics-container {
  display: flex;
  justify-content: space-around;
  padding: 20px 0;
}

.stat-item {
  text-align: center;
}

.stat-number {
  font-size: 36px;
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 8px;
}

.stat-label {
  color: #606266;
  font-size: 14px;
}

.recent-operations {
  padding: 10px 0;
}

.operation-item {
  display: flex;
  align-items: center;
  padding: 15px 0;
  border-bottom: 1px solid #f0f0f0;
}

.operation-item:last-child {
  border-bottom: none;
}

.operation-icon {
  margin-right: 15px;
}

.operation-icon i {
  font-size: 20px;
  color: #409EFF;
}

.operation-content {
  flex: 1;
}

.operation-title {
  font-size: 14px;
  color: #303133;
  margin-bottom: 5px;
}

.operation-time {
  font-size: 12px;
  color: #909399;
}

.no-data {
  text-align: center;
  color: #909399;
  padding: 40px 0;
}

.quick-actions {
  display: flex;
  gap: 15px;
  flex-wrap: wrap;
}

.quick-actions .el-button {
  margin-bottom: 10px;
}
</style>
