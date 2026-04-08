<template>
  <el-card class="search-card">
    <el-form :model="searchForm" :inline="true" class="search-form">
      <el-form-item label="客户名称">
        <el-input 
          v-model="searchForm.name" 
          placeholder="请输入客户名称" 
          clearable
          @keyup.enter.native="handleSearch">
        </el-input>
      </el-form-item>
      <el-form-item label="联系电话">
        <el-input 
          v-model="searchForm.phone" 
          placeholder="请输入联系电话" 
          clearable
          @keyup.enter.native="handleSearch">
        </el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
        <el-button @click="handleReset">重置</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script>
export default {
  name: 'CustomerSearch',
  data() {
    return {
      searchForm: {
        name: '',
        phone: ''
      }
    }
  },
  
  methods: {
    handleSearch() {
      this.$emit('search', this.searchForm)
    },
    
    handleReset() {
      this.searchForm = { name: '', phone: '' }
      this.$emit('search', this.searchForm)
    }
  }
}
</script>

<style scoped>
.search-card {
  margin-bottom: 20px;
}

.search-form {
  margin-bottom: 0;
}
</style>
