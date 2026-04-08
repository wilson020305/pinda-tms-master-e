<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.licensePlate"
        placeholder="请输入车牌号"
        class="filter-item search-item"
        style="width: 200px;"
        clearable
      />
      <el-input
        v-model="queryParams.brand"
        placeholder="请输入品牌"
        class="filter-item search-item"
        style="width: 200px;"
        clearable
      />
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
          <el-dropdown-item @click.native="add">新增车辆</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>

    <el-card shadow="never" style="margin-top: 10px;">
      <el-table
        v-loading="loading"
        :data="tableData"
        :header-cell-style="{background:'#FCFBFF',border:'0'}"
        fit
        highlight-current-row
        style="width: 100%;"
      >
        <el-table-column label="车牌号" prop="licensePlate" align="center" />
        <el-table-column label="品牌" prop="brand" align="center" />
        <el-table-column label="装载率" prop="loadingRatio" align="center" />
        <el-table-column label="所属车队" prop="fleetName" align="center" />
        <el-table-column label="创建时间" prop="createTime" align="center" width="180">
            <template slot-scope="scope">
                {{ scope.row.createTime | parseTime }}
            </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="edit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="remove(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total>0"
        :limit.sync="queryParams.size"
        :page.sync="queryParams.current"
        :total="Number(total)"
        @pagination="getList"
      />
    </el-card>

    <el-dialog :title="title" :visible.sync="dialogVisible" width="500px">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="车牌号" prop="licensePlate">
          <el-input v-model="form.licensePlate" />
        </el-form-item>
        <el-form-item label="品牌" prop="brand">
          <el-input v-model="form.brand" />
        </el-form-item>
        <el-form-item label="装载率" prop="loadingRatio">
          <el-input-number v-model="form.loadingRatio" :min="0" :max="100" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import resourceApi from '@/api/Resource'
import Pagination from '@/components/Pagination'

export default {
  name: 'VehicleIndex',
  components: { Pagination },
  data() {
    return {
      loading: false,
      tableData: [],
      total: 0,
      queryParams: {
        current: 1,
        size: 10,
        licensePlate: '',
        brand: ''
      },
      dialogVisible: false,
      title: '',
      form: {
        id: null,
        licensePlate: '',
        brand: '',
        loadingRatio: 100
      },
      rules: {
        licensePlate: [{ required: true, message: '请输入车牌号', trigger: 'blur' }],
        brand: [{ required: true, message: '请输入品牌', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      resourceApi.vehiclePage(this.queryParams).then(res => {
        const pageData = (res.data && res.data.data) || {}
        const items = pageData.items || pageData.records || []
        this.tableData = items.map(item => ({
          ...item,
          licensePlate: item.licensePlate || item.plateNumber,
          brand: item.brand || item.brandModel,
          loadingRatio: item.loadingRatio || item.loadCapacity
        }))
        const resolvedTotal = Number(pageData.counts || pageData.total || 0)
        this.total = resolvedTotal > 0 ? resolvedTotal : this.tableData.length
      }).finally(() => {
        this.loading = false
      })
    },
    search() {
      this.queryParams.current = 1
      this.getList()
    },
    reset() {
      this.queryParams = {
        current: 1,
        size: 10,
        licensePlate: '',
        brand: ''
      }
      this.getList()
    },
    add() {
      this.title = '新增车辆'
      this.form = { id: null, licensePlate: '', brand: '', loadingRatio: 100 }
      this.dialogVisible = true
    },
    edit(row) {
      this.title = '编辑车辆'
      this.form = { ...row }
      this.dialogVisible = true
    },
    remove(row) {
      this.$confirm('确认删除该车辆吗？', '提示', { type: 'warning' }).then(() => {
        const vehicleId = row.id || row.vehicleId
        if (!vehicleId) {
          this.$message.error('车辆ID不存在，无法删除')
          return
        }
        resourceApi.vehicleDelete(vehicleId).then(() => {
          this.$message.success('删除成功')
          this.getList()
        })
      })
    },
    submit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const api = this.form.id ? resourceApi.vehicleUpdate : resourceApi.vehicleSave
          api(this.form).then(() => {
            this.$message.success('操作成功')
            this.dialogVisible = false
            this.getList()
          })
        }
      })
    }
  }
}
</script>
