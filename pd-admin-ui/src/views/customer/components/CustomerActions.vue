<template>
  <el-card class="action-card">
    <div class="action-buttons">
      <el-button v-has-role="addCustomerRoles" type="primary" @click="handleAdd">
        <i class="el-icon-plus"></i> 新增客户
      </el-button>
      <el-button type="success" :disabled="!hasData" @click="handleExport">
        <i class="el-icon-download"></i> 导出数据
      </el-button>
      <el-tooltip :disabled="isSingleSelection" :content="singleSelectionTip" placement="top">
        <span class="action-item">
          <el-button
            type="info"
            :disabled="!isSingleSelection"
            @click="handleViewSelected"
            aria-label="查看已选客户">
            <i class="el-icon-view"></i> 查看
          </el-button>
        </span>
      </el-tooltip>
      <el-tooltip :disabled="isSingleSelection" :content="singleSelectionTip" placement="top">
        <span class="action-item">
          <el-button
            type="primary"
            :disabled="!isSingleSelection"
            @click="handleEditSelected"
            aria-label="编辑已选客户">
            <i class="el-icon-edit"></i> 编辑
          </el-button>
        </span>
      </el-tooltip>
      <el-tooltip :disabled="hasSelection" :content="multiSelectionTip" placement="top">
        <span class="action-item">
          <el-button
            type="danger"
            :disabled="!hasSelection"
            @click="handleDeleteSelected"
            aria-label="删除已选客户">
            <i class="el-icon-delete"></i> 删除
          </el-button>
        </span>
      </el-tooltip>
      <el-tooltip :disabled="hasSelection" :content="multiSelectionTip" placement="top">
        <span class="action-item">
          <el-dropdown
            trigger="click"
            @command="handleReviewCommand"
            :disabled="!hasSelection">
            <el-button
              type="warning"
              :disabled="!hasSelection"
              aria-label="审核操作">
              审核操作<i class="el-icon-arrow-down el-icon--right"></i>
            </el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="submit-review">
                <i class="el-icon-upload2"></i> 提交审核
              </el-dropdown-item>
              <el-dropdown-item command="approve-review">
                <i class="el-icon-check"></i> 审核通过
              </el-dropdown-item>
              <el-dropdown-item command="reject-review">
                <i class="el-icon-close"></i> 审核拒绝
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </span>
      </el-tooltip>
    </div>
  </el-card>
</template>

<script>
import { ROLE_CODES } from '@/config/roles'
const { hasSelection, isSingleSelection, getSelectionTip } = require('../utils/customerActionPolicy')

export default {
  name: 'CustomerActions',
  props: {
    hasData: {
      type: Boolean,
      default: false
    },
    selectedCount: {
      type: Number,
      default: 0
    }
  },
  data() {
    return {
      addCustomerRoles: [ROLE_CODES.ROLE_SYS_ADMIN]
    }
  },
  computed: {
    hasSelection() {
      return hasSelection(this.selectedCount)
    },
    isSingleSelection() {
      return isSingleSelection(this.selectedCount)
    },
    multiSelectionTip() {
      return getSelectionTip(this.selectedCount, 'multi')
    },
    singleSelectionTip() {
      return getSelectionTip(this.selectedCount, 'single')
    }
  },
  
  methods: {
    handleAdd() {
      this.$emit('add')
    },
    
    handleExport() {
      this.$emit('export')
    },
    handleViewSelected() {
      this.$emit('view-selected')
    },
    handleEditSelected() {
      this.$emit('edit-selected')
    },
    handleDeleteSelected() {
      this.$emit('delete-selected')
    },
    handleReviewCommand(command) {
      this.$emit(command)
    }
  }
}
</script>

<style scoped>
.action-card {
  margin-bottom: 20px;
}

.action-buttons {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
  align-items: center;
  justify-content: flex-start;
}

.action-item {
  display: inline-flex;
}
</style>
