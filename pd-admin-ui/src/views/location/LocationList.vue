<template>
  <div class="location-list">
    <!-- 搜索区域 -->
    <div class="search-area">
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="地点名称">
          <el-input
            v-model="searchForm.name"
            placeholder="请输入地点名称"
            clearable
            style="width: 200px"
          />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="searchForm.type" placeholder="请选择类型" clearable style="width: 150px">
            <el-option label="仓库" value="WAREHOUSE" />
            <el-option label="客户地址" value="CUSTOMER" />
            <el-option label="提货点" value="PICKUP" />
            <el-option label="送货点" value="DELIVERY" />
          </el-select>
        </el-form-item>
        <el-form-item label="省份">
          <el-input
            v-model="searchForm.province"
            placeholder="请输入省份"
            clearable
            style="width: 120px"
          />
        </el-form-item>
        <el-form-item label="城市">
          <el-input
            v-model="searchForm.city"
            placeholder="请输入城市"
            clearable
            style="width: 120px"
          />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable style="width: 120px">
            <el-option label="活跃" value="ACTIVE" />
            <el-option label="停用" value="INACTIVE" />
            <el-option label="维护中" value="MAINTENANCE" />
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
      <el-button type="primary" @click="handleCreate">新建地点</el-button>
      <el-button type="success" @click="handleBatchImport">批量导入</el-button>
      <el-button type="info" @click="handleExport">导出数据</el-button>
      <el-button type="warning" @click="showMapView = !showMapView">
        {{ showMapView ? '列表视图' : '地图视图' }}
      </el-button>
    </div>

    <!-- 地图视图 -->
    <div v-if="showMapView" class="map-area">
      <location-map
        :locations="tableData"
        @location-click="handleLocationClick"
        @map-click="handleMapClick"
      />
    </div>

    <!-- 表格区域 -->
    <div v-else class="table-area">
      <el-table
        v-loading="loading"
        :data="tableData"
        @selection-change="handleSelectionChange"
        stripe
        border
      >
        <el-table-column type="selection" width="55" />
        <el-table-column prop="name" label="地点名称" min-width="150" />
        <el-table-column prop="type" label="类型" width="100">
          <template slot-scope="scope">
            <el-tag :type="getTypeTagType(scope.row.type)">{{ getTypeText(scope.row.type) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="address" label="详细地址" min-width="200" />
        <el-table-column prop="province" label="省份" width="100" />
        <el-table-column prop="city" label="城市" width="100" />
        <el-table-column prop="district" label="区县" width="100" />
        <el-table-column label="坐标" width="150">
          <template slot-scope="scope">
            <span v-if="scope.row.longitude && scope.row.latitude">
              {{ scope.row.longitude }}, {{ scope.row.latitude }}
            </span>
            <span v-else class="text-muted">未设置</span>
          </template>
        </el-table-column>
        <el-table-column prop="contactName" label="联系人" width="100" />
        <el-table-column prop="contactPhone" label="联系电话" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusTagType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160">
          <template slot-scope="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleView(scope.row)">查看</el-button>
            <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="success" @click="handleShowOnMap(scope.row)">地图</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 分页区域 -->
    <div class="pagination-area" v-if="!showMapView">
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
      <location-form
        ref="locationForm"
        :form-data="currentLocation"
        :is-edit="isEdit"
        @submit="handleFormSubmit"
      />
    </el-dialog>

    <!-- 查看详情对话框 -->
    <el-dialog
      title="地点详情"
      :visible.sync="detailDialogVisible"
      width="1000px"
    >
      <location-detail
        :location="currentLocation"
        @close="detailDialogVisible = false"
      />
    </el-dialog>

    <!-- 地图选点对话框 -->
    <el-dialog
      title="地图选点"
      :visible.sync="mapDialogVisible"
      width="800px"
    >
      <location-map-picker
        :location="currentLocation"
        @confirm="handleMapConfirm"
        @cancel="mapDialogVisible = false"
      />
    </el-dialog>

    <!-- 附近地点查询对话框 -->
    <el-dialog
      title="附近地点查询"
      :visible.sync="nearbyDialogVisible"
      width="600px"
    >
      <nearby-locations
        :center-location="centerLocation"
        @close="nearbyDialogVisible = false"
      />
    </el-dialog>
  </div>
</template>

<script>
import { getLocationList, createLocation, updateLocation, deleteLocation } from '@/api/location'
import LocationForm from './components/LocationForm'
import LocationDetail from './components/LocationDetail'
import LocationMap from './components/LocationMap'
import LocationMapPicker from './components/LocationMapPicker'
import NearbyLocations from './components/NearbyLocations'

export default {
  name: 'LocationList',
  components: {
    LocationForm,
    LocationDetail,
    LocationMap,
    LocationMapPicker,
    NearbyLocations
  },
  data() {
    return {
      loading: false,
      showMapView: false,
      tableData: [],
      selectedRows: [],
      searchForm: {
        name: '',
        type: '',
        province: '',
        city: '',
        status: ''
      },
      pagination: {
        current: 1,
        size: 10,
        total: 0
      },
      dialogVisible: false,
      detailDialogVisible: false,
      mapDialogVisible: false,
      nearbyDialogVisible: false,
      isEdit: false,
      currentLocation: {},
      centerLocation: {}
    }
  },
  computed: {
    dialogTitle() {
      return this.isEdit ? '编辑地点' : '新建地点'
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
        const response = await getLocationList(params)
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
        province: '',
        city: '',
        status: ''
      }
      this.pagination.current = 1
      this.loadData()
    },

    // 新建
    handleCreate() {
      this.isEdit = false
      this.currentLocation = {}
      this.dialogVisible = true
    },

    // 编辑
    handleEdit(row) {
      this.isEdit = true
      this.currentLocation = { ...row }
      this.dialogVisible = true
    },

    // 查看
    handleView(row) {
      this.currentLocation = { ...row }
      this.detailDialogVisible = true
    },

    // 在地图上显示
    handleShowOnMap(row) {
      if (!row.longitude || !row.latitude) {
        this.$message.warning('该地点未设置坐标信息')
        return
      }
      this.centerLocation = { ...row }
      this.nearbyDialogVisible = true
    },

    // 删除
    handleDelete(row) {
      this.$confirm('确定要删除这个地点吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          await deleteLocation(row.id)
          this.$message.success('删除成功')
          this.loadData()
        } catch (error) {
          this.$message.error('删除失败：' + error.message)
        }
      })
    },

    // 批量导入
    handleBatchImport() {
      this.$message.info('批量导入功能开发中...')
    },

    // 导出数据
    handleExport() {
      this.$message.info('导出功能开发中...')
    },

    // 地点点击
    handleLocationClick(location) {
      this.handleView(location)
    },

    // 地图点击
    handleMapClick(coordinates) {
      this.currentLocation = {
        longitude: coordinates.lng,
        latitude: coordinates.lat
      }
      this.mapDialogVisible = true
    },

    // 地图确认
    handleMapConfirm(location) {
      this.currentLocation = { ...this.currentLocation, ...location }
      this.mapDialogVisible = false
      this.dialogVisible = true
    },

    // 表格选择变化
    handleSelectionChange(selection) {
      this.selectedRows = selection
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
      this.currentLocation = {}
    },

    // 表单提交
    async handleFormSubmit(formData) {
      try {
        if (this.isEdit) {
          await updateLocation(this.currentLocation.id, formData)
          this.$message.success('更新成功')
        } else {
          await createLocation(formData)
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
        'WAREHOUSE': 'primary',
        'CUSTOMER': 'success',
        'PICKUP': 'warning',
        'DELIVERY': 'info'
      }
      return typeMap[type] || 'info'
    },

    // 获取类型文本
    getTypeText(type) {
      const typeMap = {
        'WAREHOUSE': '仓库',
        'CUSTOMER': '客户地址',
        'PICKUP': '提货点',
        'DELIVERY': '送货点'
      }
      return typeMap[type] || type
    },

    // 获取状态标签类型
    getStatusTagType(status) {
      const statusMap = {
        'ACTIVE': 'success',
        'INACTIVE': 'info',
        'MAINTENANCE': 'warning'
      }
      return statusMap[status] || 'info'
    },

    // 获取状态文本
    getStatusText(status) {
      const statusMap = {
        'ACTIVE': '活跃',
        'INACTIVE': '停用',
        'MAINTENANCE': '维护中'
      }
      return statusMap[status] || status
    }
  }
}
</script>

<style scoped>
.location-list {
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

.table-area, .map-area {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.map-area {
  height: 600px;
}

.pagination-area {
  margin-top: 20px;
  text-align: right;
}

.text-muted {
  color: #999;
}
</style>
