<template>
  <div class="geofence">
    <el-card>
      <div slot="header">
        <span>地理围栏</span>
        <el-button style="float: right" type="primary" @click="showAddGeofenceDialog">添加围栏</el-button>
      </div>
      
      <el-table :data="geofenceList" style="width: 100%">
        <el-table-column prop="name" label="围栏名称" width="150" align="center"></el-table-column>
        <el-table-column prop="type" label="围栏类型" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getTypeTag(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="center" label="中心点" width="200" align="center"></el-table-column>
        <el-table-column prop="radius" label="半径(米)" width="100" align="center"></el-table-column>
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
            <el-button size="mini" @click="editGeofence(scope.row)">编辑</el-button>
            <el-button size="mini" type="primary" @click="viewGeofence(scope.row)">查看</el-button>
            <el-button size="mini" type="danger" @click="deleteGeofence(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 添加/编辑围栏对话框 -->
    <el-dialog :title="isEditMode ? '编辑地理围栏' : '添加地理围栏'" :visible.sync="addGeofenceDialogVisible" width="600px">
      <el-form :model="geofenceForm" :rules="geofenceRules" ref="geofenceForm" label-width="100px">
        <el-form-item label="围栏名称" prop="name">
          <el-input v-model="geofenceForm.name" placeholder="请输入围栏名称"></el-input>
        </el-form-item>
        <el-form-item label="围栏类型" prop="type">
          <el-select v-model="geofenceForm.type" placeholder="请选择围栏类型">
            <el-option label="圆形围栏" value="circle"></el-option>
            <el-option label="多边形围栏" value="polygon"></el-option>
            <el-option label="矩形围栏" value="rectangle"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="中心点" prop="center">
          <el-input v-model="geofenceForm.center" placeholder="格式：经度,纬度"></el-input>
        </el-form-item>
        <el-form-item label="半径(米)" prop="radius" v-if="geofenceForm.type === 'circle'">
          <el-input-number v-model="geofenceForm.radius" :min="100" :max="50000"></el-input-number>
        </el-form-item>
        <el-form-item label="围栏描述" prop="description">
          <el-input type="textarea" v-model="geofenceForm.description" placeholder="请输入围栏描述" :rows="3"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addGeofenceDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAddGeofence">{{ isEditMode ? '确认保存' : '确认添加' }}</el-button>
      </div>
    </el-dialog>

    <!-- 查看围栏对话框 -->
    <el-dialog title="围栏详情" :visible.sync="viewGeofenceDialogVisible" width="800px">
      <div class="geofence-map">
        <div class="map-placeholder">
          <i class="el-icon-map-location"></i>
          <p>地理围栏地图显示区域</p>
          <p>围栏名称: {{ currentGeofence.name }}</p>
          <p>类型: {{ currentGeofence.type }}</p>
          <p>中心点: {{ currentGeofence.center }}</p>
        </div>
      </div>
      <div class="geofence-info">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="围栏名称">{{ currentGeofence.name }}</el-descriptions-item>
          <el-descriptions-item label="围栏类型">{{ currentGeofence.type }}</el-descriptions-item>
          <el-descriptions-item label="中心点">{{ currentGeofence.center }}</el-descriptions-item>
          <el-descriptions-item label="半径">{{ currentGeofence.radius }}米</el-descriptions-item>
          <el-descriptions-item label="状态">{{ currentGeofence.status === 'active' ? '启用' : '禁用' }}</el-descriptions-item>
          <el-descriptions-item label="创建时间">{{ currentGeofence.createTime }}</el-descriptions-item>
        </el-descriptions>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Geofence',
  data() {
    return {
      geofenceList: [
        {
          id: 1,
          name: '北京仓库围栏',
          type: 'circle',
          center: '116.397128,39.916527',
          radius: 1000,
          status: 'active',
          createTime: '2025-01-01 00:00:00'
        },
        {
          id: 2,
          name: '上海配送中心',
          type: 'polygon',
          center: '121.473701,31.230416',
          radius: 500,
          status: 'active',
          createTime: '2025-01-02 00:00:00'
        }
      ],
      addGeofenceDialogVisible: false,
      viewGeofenceDialogVisible: false,
      isEditMode: false,
      editingId: null,
      currentGeofence: {},
      geofenceForm: {
        name: '',
        type: '',
        center: '',
        radius: 1000,
        description: ''
      },
      geofenceRules: {
        name: [
          { required: true, message: '请输入围栏名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择围栏类型', trigger: 'change' }
        ],
        center: [
          { required: true, message: '请输入中心点坐标', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    getTypeTag(type) {
      const typeMap = {
        'circle': 'success',
        'polygon': 'warning',
        'rectangle': 'info'
      }
      return typeMap[type] || 'info'
    },
    showAddGeofenceDialog() {
      this.isEditMode = false
      this.editingId = null
      this.resetGeofenceForm()
      this.addGeofenceDialogVisible = true
    },
    editGeofence(row) {
      this.isEditMode = true
      this.editingId = row.id
      this.geofenceForm = {
        name: row.name || '',
        type: row.type || '',
        center: row.center || '',
        radius: row.radius || 1000,
        description: row.description || ''
      }
      this.addGeofenceDialogVisible = true
    },
    viewGeofence(row) {
      this.currentGeofence = row
      this.viewGeofenceDialogVisible = true
    },
    deleteGeofence(row) {
      this.$confirm(`确认删除围栏 ${row.name}？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.geofenceList = this.geofenceList.filter(item => item.id !== row.id)
        this.$message.success('删除成功')
      })
    },
    async confirmAddGeofence() {
      this.$refs.geofenceForm.validate(async (valid) => {
        if (!valid) return
        try {
          const geofenceItem = {
            name: this.geofenceForm.name,
            type: this.geofenceForm.type,
            center: this.geofenceForm.center,
            radius: this.geofenceForm.type === 'circle' ? this.geofenceForm.radius : null,
            description: this.geofenceForm.description,
            status: 'active'
          }

          if (this.isEditMode && this.editingId !== null) {
            this.geofenceList = this.geofenceList.map(item => {
              if (item.id === this.editingId) {
                return {
                  ...item,
                  ...geofenceItem
                }
              }
              return item
            })
            this.$message.success('围栏编辑成功！')
          } else {
            const maxId = this.geofenceList.length ? Math.max(...this.geofenceList.map(item => item.id || 0)) : 0
            this.geofenceList.unshift({
              id: maxId + 1,
              ...geofenceItem,
              createTime: this.formatNow()
            })
            this.$message.success('围栏添加成功！')
          }

          this.addGeofenceDialogVisible = false
          this.isEditMode = false
          this.editingId = null
          this.resetGeofenceForm()
        } catch (e) {
          console.error('添加围栏失败:', e)
          this.$message.error(e.message || '添加围栏失败')
        }
      })
    },
    resetGeofenceForm() {
      this.geofenceForm = {
        name: '',
        type: '',
        center: '',
        radius: 1000,
        description: ''
      }
      if (this.$refs.geofenceForm) {
        this.$refs.geofenceForm.clearValidate()
      }
    },
    formatNow() {
      const now = new Date()
      const pad = (n) => `${n}`.padStart(2, '0')
      return `${now.getFullYear()}-${pad(now.getMonth() + 1)}-${pad(now.getDate())} ${pad(now.getHours())}:${pad(now.getMinutes())}:${pad(now.getSeconds())}`
    }
  }
}
</script>

<style scoped>
.geofence {
  padding: 20px;
}
.geofence-map {
  height: 300px;
  background: #f5f5f5;
  border-radius: 4px;
  margin-bottom: 20px;
}
.map-placeholder {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #909399;
}
.map-placeholder i {
  font-size: 48px;
  margin-bottom: 10px;
}
.geofence-info {
  margin-top: 20px;
}
.dialog-footer {
  text-align: right;
}
</style>
