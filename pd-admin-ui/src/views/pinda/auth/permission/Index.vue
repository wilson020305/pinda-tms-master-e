<template>
  <div class="app-container">
    <div class="filter-container">
      <label style="color:#909399;font-weight:500;">权限名称：</label>
      <el-input
        v-model="queryParams.name"
        placeholder="请输入权限名称"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">权限编码：</label>
      <el-input
        v-model="queryParams.code"
        placeholder="请输入权限编码"
        style="width: 200px;"
        class="filter-item search-item"
        clearable
      />
      <label style="color:#909399;font-weight:500;">权限类型：</label>
      <el-select
        v-model="queryParams.type"
        placeholder="请选择权限类型"
        style="width: 150px;"
        class="filter-item search-item"
        clearable
      >
        <el-option label="菜单" value="MENU" />
        <el-option label="按钮" value="BUTTON" />
        <el-option label="API" value="API" />
      </el-select>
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
          <el-dropdown-item @click.native="add">新增权限</el-dropdown-item>
          <el-dropdown-item @click.native="batchDelete">批量删除</el-dropdown-item>
          <el-dropdown-item @click.native="expandAll">展开全部</el-dropdown-item>
          <el-dropdown-item @click.native="collapseAll">折叠全部</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>

    <el-card shadow="never" style="margin-top: 10px;">
      <el-table
        ref="table"
        v-loading="loading"
        :data="tableData"
        :header-cell-style="{background:'#FCFBFF',border:'0'}"
        row-key="id"
        :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
        fit
        highlight-current-row
        style="width: 100%;"
        @selection-change="onSelectChange"
      >
        <el-table-column align="center" type="selection" width="40px" />
        <el-table-column
          label="权限名称"
          prop="name"
          min-width="200px"
        >
          <template slot-scope="scope">
            <span v-if="scope.row.type === 'MENU'">
              <i class="el-icon-menu" style="color: #409EFF; margin-right: 5px;"></i>
            </span>
            <span v-else-if="scope.row.type === 'BUTTON'">
              <i class="el-icon-s-operation" style="color: #67C23A; margin-right: 5px;"></i>
            </span>
            <span v-else>
              <i class="el-icon-link" style="color: #E6A23C; margin-right: 5px;"></i>
            </span>
            {{ scope.row.name }}
          </template>
        </el-table-column>
        <el-table-column
          label="权限编码"
          prop="code"
          min-width="150px"
        />
        <el-table-column
          label="权限类型"
          prop="type"
          width="100px"
          align="center"
        >
          <template slot-scope="scope">
            <el-tag v-if="scope.row.type === 'MENU'" type="primary">菜单</el-tag>
            <el-tag v-else-if="scope.row.type === 'BUTTON'" type="success">按钮</el-tag>
            <el-tag v-else type="warning">API</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          label="路径"
          prop="path"
          min-width="150px"
        />
        <el-table-column
          label="图标"
          prop="icon"
          width="80px"
          align="center"
        >
          <template slot-scope="scope">
            <i v-if="scope.row.icon" :class="scope.row.icon" style="font-size: 18px;"></i>
            <span v-else>-</span>
          </template>
        </el-table-column>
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
              @click="addChild(scope.row)"
            >添加子权限</el-button>
            <el-button
              size="mini"
              type="danger"
              @click="remove(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 权限编辑对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="600px"
      @close="resetForm"
    >
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="权限名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入权限名称" />
        </el-form-item>
        <el-form-item label="权限编码" prop="code">
          <el-input v-model="form.code" placeholder="请输入权限编码" />
        </el-form-item>
        <el-form-item label="权限类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择权限类型" style="width: 100%;">
            <el-option label="菜单" value="MENU" />
            <el-option label="按钮" value="BUTTON" />
            <el-option label="API" value="API" />
          </el-select>
        </el-form-item>
        <el-form-item label="上级权限" prop="parentId">
          <el-tree-select
            v-model="form.parentId"
            :data="permissionTree"
            :props="{ label: 'name', value: 'id', children: 'children' }"
            placeholder="请选择上级权限"
            style="width: 100%;"
            clearable
          />
        </el-form-item>
        <el-form-item label="路径" prop="path">
          <el-input v-model="form.path" placeholder="请输入路径" />
        </el-form-item>
        <el-form-item label="图标" prop="icon">
          <el-input v-model="form.icon" placeholder="请输入图标类名" />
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
        <el-form-item label="描述" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入描述"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getPermissionList, getPermissionTree, createPermission, updatePermission, deletePermission, batchDeletePermission } from '@/api/Permission'

export default {
  name: 'PermissionIndex',
  data() {
    return {
      loading: false,
      tableData: [],
      permissionTree: [],
      selectedRows: [],
      queryParams: {
        name: '',
        code: '',
        type: '',
        status: ''
      },
      dialogVisible: false,
      dialogTitle: '',
      form: {
        id: null,
        name: '',
        code: '',
        type: 'MENU',
        parentId: null,
        path: '',
        icon: '',
        sort: 0,
        status: '1',
        description: ''
      },
      rules: {
        name: [
          { required: true, message: '请输入权限名称', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '请输入权限编码', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择权限类型', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.getTree()
  },
  methods: {
    async getList() {
      this.loading = true
      try {
        const response = await getPermissionList(this.queryParams)
        const payload = (response && response.data) || {}
        const pageData = payload.data || {}
        this.tableData = pageData.records || pageData.items || []
      } catch (error) {
        this.$message.error('获取权限列表失败')
        console.error(error)
      } finally {
        this.loading = false
      }
    },
    async getTree() {
      try {
        const response = await getPermissionTree()
        const payload = (response && response.data) || {}
        this.permissionTree = payload.data || payload.records || []
      } catch (error) {
        console.error('获取权限树失败:', error)
      }
    },
    search() {
      this.getList()
    },
    reset() {
      this.queryParams = {
        name: '',
        code: '',
        type: '',
        status: ''
      }
      this.getList()
    },
    add() {
      this.dialogTitle = '新增权限'
      this.form = {
        id: null,
        name: '',
        code: '',
        type: 'MENU',
        parentId: null,
        path: '',
        icon: '',
        sort: 0,
        status: '1',
        description: ''
      }
      this.dialogVisible = true
    },
    addChild(row) {
      this.dialogTitle = '新增子权限'
      this.form = {
        id: null,
        name: '',
        code: '',
        type: 'MENU',
        parentId: row.id,
        path: '',
        icon: '',
        sort: 0,
        status: '1',
        description: ''
      }
      this.dialogVisible = true
    },
    edit(row) {
      this.dialogTitle = '编辑权限'
      this.form = { ...row }
      this.dialogVisible = true
    },
    async remove(row) {
      try {
        await this.$confirm('确认删除该权限吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await deletePermission(row.id)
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
        this.$message.warning('请选择要删除的权限')
        return
      }
      
      try {
        await this.$confirm(`确认删除选中的 ${this.selectedRows.length} 个权限吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const ids = this.selectedRows.map(row => row.id)
        await batchDeletePermission(ids)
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
        
        if (this.form.id) {
          await updatePermission(this.form.id, this.form)
          this.$message.success('更新成功')
        } else {
          await createPermission(this.form)
          this.$message.success('创建成功')
        }
        
        this.dialogVisible = false
        this.getList()
        this.getTree()
      } catch (error) {
        console.error('提交表单失败:', error)
      }
    },
    resetForm() {
      this.$refs.form.resetFields()
    },
    onSelectChange(selection) {
      this.selectedRows = selection
    },
    expandAll() {
      this.$refs.table.toggleAllRows()
    },
    collapseAll() {
      this.$refs.table.toggleAllRows()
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

.date-range-item {
  margin-bottom: 10px;
}
</style>
