<template>
  <div class="cargo-category-list">
    <el-card class="list-card">
      <div slot="header" class="card-header">
        <span>货物分类管理</span>
        <div class="header-actions">
          <el-button type="primary" @click="handleAddCategory">
            <i class="el-icon-plus"></i> 新增分类
          </el-button>
          <el-button type="success" @click="handleRefresh">
            <i class="el-icon-refresh"></i> 刷新
          </el-button>
        </div>
      </div>

      <!-- 搜索表单 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="分类名称">
          <el-input v-model="searchForm.name" placeholder="请输入分类名称" clearable></el-input>
        </el-form-item>
        <el-form-item label="分类类型">
          <el-select v-model="searchForm.isDangerous" placeholder="请选择类型" clearable>
            <el-option label="普通分类" :value="false"></el-option>
            <el-option label="危险品分类" :value="true"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 分类树形表格 -->
      <el-table
        :data="categoryList"
        v-loading="loading"
        row-key="id"
        border
        :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
        :default-expand-all="false">
        <el-table-column prop="name" label="分类名称" width="200" show-overflow-tooltip>
          <template slot-scope="scope">
            <i :class="scope.row.icon || 'el-icon-folder'" style="margin-right: 5px;"></i>
            {{ scope.row.name }}
          </template>
        </el-table-column>
        <el-table-column prop="code" label="分类编码" width="120" align="center"></el-table-column>
        <el-table-column prop="isDangerous" label="分类类型" width="120" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.isDangerous ? 'danger' : 'primary'">
              {{ scope.row.isDangerous ? '危险品' : '普通' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="level" label="层级" width="80" align="center"></el-table-column>
        <el-table-column prop="sortOrder" label="排序" width="80" align="center"></el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'ACTIVE' ? 'success' : 'danger'">
              {{ scope.row.status === 'ACTIVE' ? '启用' : '停用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" show-overflow-tooltip></el-table-column>
        <el-table-column label="操作" width="240" fixed="right" align="center">
          <template slot-scope="scope">
            <div class="operation-buttons">
              <el-button 
                size="mini" 
                type="primary" 
                @click="handleAddSubCategory(scope.row)"
                icon="el-icon-plus"
                title="添加子分类">
                子分类
              </el-button>
              <el-button 
                size="mini" 
                type="warning" 
                @click="handleEdit(scope.row)"
                icon="el-icon-edit"
                title="编辑分类">
                编辑
              </el-button>
              <el-button 
                size="mini" 
                type="danger" 
                @click="handleDelete(scope.row)"
                icon="el-icon-delete"
                title="删除分类">
                删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 新增/编辑分类对话框 -->
    <el-dialog 
      :title="dialogTitle" 
      :visible.sync="dialogVisible" 
      width="600px"
      @close="handleDialogClose">
      <el-form
        ref="categoryForm"
        :model="formData"
        :rules="formRules"
        label-width="100px">
        
        <el-form-item label="分类名称" prop="name">
          <el-input v-model="formData.name" placeholder="请输入分类名称"></el-input>
        </el-form-item>

        <el-form-item label="分类编码" prop="code">
          <el-input v-model="formData.code" placeholder="请输入分类编码">
            <el-button slot="append" @click="generateCategoryCode">生成</el-button>
          </el-input>
        </el-form-item>

        <el-form-item label="上级分类" prop="parentId">
          <el-cascader
            v-model="formData.parentId"
            :options="categoryTreeOptions"
            :props="cascaderProps"
            placeholder="请选择上级分类（不选则为顶级分类）"
            clearable
            style="width: 100%">
          </el-cascader>
        </el-form-item>

        <el-form-item label="分类类型" prop="isDangerous">
          <el-select v-model="formData.isDangerous" placeholder="请选择分类类型" style="width: 100%">
            <el-option label="普通分类" :value="false"></el-option>
            <el-option label="危险品分类" :value="true"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="排序" prop="sortOrder">
          <el-input-number v-model="formData.sortOrder" :min="0" :max="999" style="width: 100%"></el-input-number>
        </el-form-item>

        <el-form-item label="状态" prop="status">
          <el-select v-model="formData.status" placeholder="请选择状态" style="width: 100%">
            <el-option label="启用" value="ACTIVE"></el-option>
            <el-option label="停用" value="INACTIVE"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="图标" prop="icon">
          <el-input v-model="formData.icon" placeholder="请输入图标类名（如：el-icon-folder）"></el-input>
        </el-form-item>

        <el-form-item label="描述" prop="description">
          <el-input 
            type="textarea" 
            v-model="formData.description" 
            placeholder="请输入分类描述"
            :rows="3">
          </el-input>
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import CargoApi from '@/api/Cargo'

export default {
  name: 'CargoCategoryList',
  data() {
    return {
      loading: false,
      submitting: false,
      categoryList: [],
      categoryTreeOptions: [],
      searchForm: {
        name: '',
        isDangerous: null
      },
      dialogVisible: false,
      dialogTitle: '新增分类',
      isEdit: false,
      editId: null,
      formData: {
        name: '',
        code: '',
        parentId: null,
        isDangerous: false,
        sortOrder: 0,
        status: 'ACTIVE',
        icon: 'el-icon-folder',
        description: ''
      },
      formRules: {
        name: [
          { required: true, message: '请输入分类名称', trigger: 'blur' },
          { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
        ],
        code: [
          { required: true, message: '请输入分类编码', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],

        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      },
      cascaderProps: {
        value: 'id',
        label: 'name',
        children: 'children',
        checkStrictly: true
      }
    }
  },

  mounted() {
    this.loadCategoryList()
    this.loadCategoryTree()
  },

  methods: {
    // 加载分类列表
    async loadCategoryList() {
      this.loading = true
      try {
        const response = await CargoApi.getCategoryTree()
        if (response.data) {
          this.categoryList = response.data
        } else {
          this.categoryList = []
        }
      } catch (error) {
        console.error('加载分类列表失败:', error)
        this.$message.error('加载分类列表失败')
        this.categoryList = []
      } finally {
        this.loading = false
      }
    },

    // 加载分类树（用于级联选择器）
    async loadCategoryTree() {
      try {
        const response = await CargoApi.getCategoryTree()
        if (response.data) {
          this.categoryTreeOptions = response.data
        }
      } catch (error) {
        console.error('加载分类树失败:', error)
      }
    },

    // 生成分类编码
    generateCategoryCode() {
      const timestamp = Date.now().toString().slice(-6)
      const random = Math.floor(Math.random() * 100).toString().padStart(2, '0')
      this.formData.code = `CAT${timestamp}${random}`
    },

    // 处理搜索
    handleSearch() {
      this.loadCategoryList()
    },

    // 重置搜索
    handleReset() {
      this.searchForm = {
        name: '',
        isDangerous: null
      }
      this.loadCategoryList()
    },

    // 刷新
    handleRefresh() {
      this.loadCategoryList()
      this.loadCategoryTree()
    },

    // 新增分类
    handleAddCategory() {
      this.dialogTitle = '新增分类'
      this.isEdit = false
      this.editId = null
      this.resetForm()
      this.dialogVisible = true
    },

    // 新增子分类
    handleAddSubCategory(row) {
      this.dialogTitle = '新增子分类'
      this.isEdit = false
      this.editId = null
      this.resetForm()
      // 级联选择器需要数组格式
      this.formData.parentId = [row.id]
      this.dialogVisible = true
    },

    // 编辑分类
    handleEdit(row) {
      this.dialogTitle = '编辑分类'
      this.isEdit = true
      this.editId = row.id
      
      // 处理parentId：如果有父级ID，需要转换为级联选择器需要的数组格式
      let parentIdValue = row.parentId || row.parent_id || null
      if (parentIdValue) {
        // 级联选择器需要完整的路径数组，这里简化为只包含最终选中的值
        // 实际项目中可能需要根据parentId查找完整路径
        parentIdValue = [parentIdValue]
      }
      
      // 填充表单数据，处理字段名映射
      this.formData = {
        name: row.name || '',
        code: row.code || '',
        parentId: parentIdValue, // 转换为级联选择器格式
        isDangerous: row.isDangerous || false, // 布尔值，默认false
        sortOrder: row.sortOrder || row.sort_order || 0, // 兼容两种字段名
        status: row.status || 'ACTIVE',
        icon: row.icon || 'el-icon-folder',
        description: row.description || ''
      }
      
      console.log('编辑数据:', this.formData)
      this.dialogVisible = true
    },

    // 删除分类
    async handleDelete(row) {
      try {
        await this.$confirm(`确定要删除分类"${row.name}"吗？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        await CargoApi.deleteCategory(row.id)
        this.$message.success('删除成功')
        this.loadCategoryList()
        this.loadCategoryTree()
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除失败:', error)
          this.$message.error('删除失败，请稍后重试')
        }
      }
    },

    // 提交表单
    async handleSubmit() {
      try {
        await this.$refs.categoryForm.validate()
        
        this.submitting = true
        
        // 处理级联选择器数据：级联选择器返回数组，需要取最后一个值作为parentId
        const submitData = { ...this.formData }
        if (Array.isArray(submitData.parentId)) {
          // 如果parentId是数组，取最后一个元素；如果数组为空，设为null
          submitData.parentId = submitData.parentId.length > 0 
            ? submitData.parentId[submitData.parentId.length - 1] 
            : null
        }
        
        console.log('提交的数据:', submitData)
        
        let response
        if (this.isEdit) {
          response = await CargoApi.updateCategory(this.editId, submitData)
        } else {
          response = await CargoApi.createCategory(submitData)
        }
        
        if (response.data) {
          this.$message.success(this.isEdit ? '更新成功' : '创建成功')
          this.dialogVisible = false
          this.loadCategoryList()
          this.loadCategoryTree()
        } else {
          this.$message.error(this.isEdit ? '更新失败' : '创建失败')
        }
      } catch (error) {
        console.error('提交失败:', error)
        this.$message.error('操作失败，请稍后重试')
      } finally {
        this.submitting = false
      }
    },

    // 重置表单
    resetForm() {
      this.formData = {
        name: '',
        code: '',
        parentId: null,
        isDangerous: false,
        sortOrder: 0,
        status: 'ACTIVE',
        icon: 'el-icon-folder',
        description: ''
      }
      if (this.$refs.categoryForm) {
        this.$refs.categoryForm.clearValidate()
      }
    },

    // 关闭对话框
    handleDialogClose() {
      this.resetForm()
    }
  }
}
</script>

<style scoped>
.cargo-category-list {
  padding: 20px;
}

.list-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.search-form {
  margin-bottom: 20px;
  padding: 20px;
  background-color: #f5f7fa;
  border-radius: 4px;
}

.operation-buttons {
  display: flex;
  gap: 8px;
  justify-content: center;
  align-items: center;
  flex-wrap: nowrap;
}

.operation-buttons .el-button {
  min-width: 65px;
  height: 28px;
  padding: 0 10px;
  font-size: 12px;
  text-align: center;
  display: inline-flex;
  justify-content: center;
  align-items: center;
  white-space: nowrap;
}

.dialog-footer {
  text-align: right;
}
</style>
