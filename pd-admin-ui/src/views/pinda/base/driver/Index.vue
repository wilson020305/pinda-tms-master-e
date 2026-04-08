<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input
        v-model="queryParams.name"
        placeholder="请输入姓名"
        class="filter-item search-item"
        style="width: 200px;"
        clearable
      />
      <el-input
        v-model="queryParams.phone"
        placeholder="请输入手机号"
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
          <el-dropdown-item @click.native="add">新增司机</el-dropdown-item>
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
        <el-table-column label="姓名" prop="name" align="center" />
        <el-table-column label="手机号" prop="phone" align="center" />
        <el-table-column label="年龄" prop="age" align="center" />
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
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="form.age" :min="18" :max="60" />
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
  name: 'DriverIndex',
  components: { Pagination },
  data() {
    const validatePhone = (rule, value, callback) => {
      const normalized = String(value || '').replace(/\s+/g, '').replace(/-/g, '')
      if (!normalized) {
        callback(new Error('请输入手机号'))
        return
      }
      if (!/^1[3-9]\d{9}$/.test(normalized)) {
        callback(new Error('手机号格式不正确'))
        return
      }
      callback()
    }
    return {
      loading: false,
      tableData: [],
      total: 0,
      queryParams: {
        current: 1,
        size: 10,
        name: '',
        phone: ''
      },
      dialogVisible: false,
      title: '',
      form: {
        id: null,
        name: '',
        phone: '',
        age: 18
      },
      rules: {
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        phone: [{ validator: validatePhone, trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      resourceApi.driverPage(this.queryParams).then(res => {
        const pageData = (res.data && res.data.data) || {}
        this.tableData = pageData.items || pageData.records || []
        this.total = Number(pageData.counts || pageData.total || 0)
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
        name: '',
        phone: ''
      }
      this.getList()
    },
    add() {
      this.title = '新增司机'
      this.form = { id: null, name: '', phone: '', age: 18 }
      this.dialogVisible = true
    },
    edit(row) {
      this.title = '编辑司机'
      this.form = {
        ...row,
        phone: String(row.phone || '')
      }
      this.dialogVisible = true
    },
    remove(row) {
      this.$confirm('确认删除该司机吗？', '提示', { type: 'warning' }).then(() => {
        resourceApi.driverDelete(row.id).then(() => {
          this.$message.success('删除成功')
          this.getList()
        })
      })
    },
    normalizePhone(phone) {
      return String(phone || '').replace(/\s+/g, '').replace(/-/g, '')
    },
    submit() {
      this.form.phone = this.normalizePhone(this.form.phone)
      this.$refs.form.validate(valid => {
        if (valid) {
          const api = this.form.id ? resourceApi.driverUpdate : resourceApi.driverSave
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
