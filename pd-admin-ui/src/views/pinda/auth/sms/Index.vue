<template>
  <div class="app-container">
    <!-- 页面标题和快速操作 -->
    <div class="page-header">
      <h2>短信通知管理</h2>
      <div class="header-actions">
        <el-button type="primary" @click="showSendDialog = true">
          <i class="el-icon-message"></i> 发送短信
        </el-button>
        <el-button type="success" @click="showTemplateDialog = true">
          <i class="el-icon-edit"></i> 管理模板
        </el-button>
        <el-button type="warning" @click="showConfigDialog = true">
          <i class="el-icon-setting"></i> 配置管理
        </el-button>
      </div>
    </div>

    <!-- 统计信息卡片 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="never" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon">
              <i class="el-icon-message"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.totalSent }}</div>
              <div class="stat-label">总发送量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon success">
              <i class="el-icon-success"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.successCount }}</div>
              <div class="stat-label">发送成功</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon warning">
              <i class="el-icon-warning"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.failCount }}</div>
              <div class="stat-label">发送失败</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon info">
              <i class="el-icon-document"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.templateCount }}</div>
              <div class="stat-label">模板数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 短信发送记录表格 -->
    <el-card shadow="never">
      <div slot="header">
        <span>短信发送记录</span>
        <el-button style="float: right; padding: 3px 0" type="text" @click="refreshRecords">
          <i class="el-icon-refresh"></i> 刷新
        </el-button>
      </div>
      
      <!-- 搜索筛选 -->
      <div class="filter-container">
        <el-input
          v-model="searchParams.phone"
          placeholder="手机号码"
          style="width: 200px;"
          class="filter-item"
          clearable
        />
        <el-select
          v-model="searchParams.businessType"
          placeholder="业务类型"
          style="width: 150px;"
          class="filter-item"
          clearable
        >
          <el-option
            v-for="(label, value) in businessTypes"
            :key="value"
            :label="label"
            :value="value"
          />
        </el-select>
        <el-select
          v-model="searchParams.status"
          placeholder="发送状态"
          style="width: 120px;"
          class="filter-item"
          clearable
        >
          <el-option
            v-for="(label, value) in smsStatus"
            :key="value"
            :label="label"
            :value="value"
          />
        </el-select>
        <el-date-picker
          v-model="searchParams.timeRange"
          type="datetimerange"
          range-separator="-"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          style="width: 300px;"
          class="filter-item"
          value-format="yyyy-MM-dd HH:mm:ss"
        />
        <el-button type="primary" @click="searchRecords">搜索</el-button>
        <el-button @click="resetSearch">重置</el-button>
      </div>

      <!-- 记录表格 -->
      <el-table
        ref="recordsTable"
        v-loading="recordsLoading"
        :data="smsRecords"
        :header-cell-style="{background:'#FCFBFF',border:'0'}"
        fit
        highlight-current-row
        style="width: 100%;"
      >
        <el-table-column
          label="手机号码"
          prop="phone"
          width="130px"
        />
        <el-table-column
          label="模板代码"
          prop="templateCode"
          width="150px"
        />
        <el-table-column
          label="业务类型"
          prop="businessType"
          width="120px"
        >
          <template slot-scope="scope">
            {{ businessTypes[scope.row.businessType] || scope.row.businessType }}
          </template>
        </el-table-column>
        <el-table-column
          label="发送状态"
          prop="status"
          width="100px"
          align="center"
        >
          <template slot-scope="scope">
            <el-tag
              :type="getStatusTagType(scope.row.status)"
              size="mini"
            >
              {{ smsStatus[scope.row.status] || scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column
          label="发送时间"
          prop="sendTime"
          width="160px"
          align="center"
        >
          <template slot-scope="scope">
            {{ scope.row.sendTime | parseTime }}
          </template>
        </el-table-column>
        <el-table-column
          label="备注"
          prop="remark"
          min-width="150px"
        />
        <el-table-column
          label="操作"
          width="120px"
          align="center"
        >
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="info"
              @click="viewRecordDetail(scope.row)"
            >查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-show="total > 0"
        :current-page="searchParams.page"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="searchParams.size"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 20px; text-align: right;"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>

    <!-- 发送短信对话框 -->
    <el-dialog
      title="发送短信通知"
      :visible.sync="showSendDialog"
      width="600px"
      @close="resetSendForm"
    >
      <el-form
        ref="sendForm"
        :model="sendForm"
        :rules="sendRules"
        label-width="100px"
      >
        <el-form-item label="发送类型" prop="sendType">
          <el-radio-group v-model="sendForm.sendType">
            <el-radio label="single">单条发送</el-radio>
            <el-radio label="batch">批量发送</el-radio>
          </el-radio-group>
        </el-form-item>
        
        <el-form-item v-if="sendForm.sendType === 'single'" label="手机号码" prop="phone">
          <el-input v-model="sendForm.phone" placeholder="请输入手机号码" />
        </el-form-item>
        
        <el-form-item v-if="sendForm.sendType === 'batch'" label="手机号码" prop="phones">
          <el-input
            v-model="sendForm.phonesText"
            type="textarea"
            :rows="3"
            placeholder="请输入手机号码，多个号码用逗号分隔"
            @input="handlePhonesInput"
          />
        </el-form-item>
        
        <el-form-item label="短信模板" prop="templateCode">
          <el-select v-model="sendForm.templateCode" placeholder="请选择短信模板" style="width: 100%;">
            <el-option
              v-for="template in smsTemplates"
              :key="template.templateCode"
              :label="template.templateName"
              :value="template.templateCode"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="业务类型" prop="businessType">
          <el-select v-model="sendForm.businessType" placeholder="请选择业务类型" style="width: 100%;">
            <el-option
              v-for="(label, value) in businessTypes"
              :key="value"
              :label="label"
              :value="value"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="模板参数" prop="params">
          <el-input
            v-model="sendForm.paramsText"
            type="textarea"
            :rows="3"
            placeholder="请输入JSON格式的模板参数，如：{'userName': '张三'}"
            @input="handleParamsInput"
          />
        </el-form-item>
        
        <el-form-item label="备注" prop="remark">
          <el-input v-model="sendForm.remark" placeholder="请输入备注信息" />
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="showSendDialog = false">取消</el-button>
        <el-button type="primary" @click="submitSendForm" :loading="sendLoading">发送</el-button>
      </div>
    </el-dialog>

    <!-- 模板管理对话框 -->
    <el-dialog
      title="短信模板管理"
      :visible.sync="showTemplateDialog"
      width="800px"
    >
      <div class="template-header">
        <el-button type="primary" @click="showCreateTemplateDialog = true">
          <i class="el-icon-plus"></i> 新增模板
        </el-button>
      </div>
      
      <el-table
        :data="smsTemplates"
        :header-cell-style="{background:'#FCFBFF',border:'0'}"
        fit
        highlight-current-row
        style="width: 100%; margin-top: 20px;"
      >
        <el-table-column label="模板代码" prop="templateCode" width="150px" />
        <el-table-column label="模板名称" prop="templateName" width="150px" />
        <el-table-column label="业务类型" prop="businessType" width="120px">
          <template slot-scope="scope">
            {{ businessTypes[scope.row.businessType] || scope.row.businessType }}
          </template>
        </el-table-column>
        <el-table-column label="模板内容" prop="templateContent" min-width="200px" />
        <el-table-column label="状态" prop="status" width="80px" align="center">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status === '1'" type="success">启用</el-tag>
            <el-tag v-else type="danger">禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150px" align="center">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="editTemplate(scope.row)"
            >编辑</el-button>
            <el-button
              size="mini"
              type="danger"
              @click="deleteTemplate(scope.row)"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>

    <!-- 配置管理对话框 -->
    <el-dialog
      title="短信配置管理"
      :visible.sync="showConfigDialog"
      width="600px"
    >
      <el-form
        ref="configForm"
        :model="configForm"
        :rules="configRules"
        label-width="120px"
      >
        <el-form-item label="短信服务商" prop="provider">
          <el-select v-model="configForm.provider" placeholder="请选择短信服务商" style="width: 100%;">
            <el-option label="阿里云" value="aliyun" />
            <el-option label="腾讯云" value="tencent" />
            <el-option label="华为云" value="huawei" />
          </el-select>
        </el-form-item>
        <el-form-item label="访问密钥ID" prop="accessKeyId">
          <el-input v-model="configForm.accessKeyId" placeholder="请输入访问密钥ID" />
        </el-form-item>
        <el-form-item label="访问密钥" prop="accessKeySecret">
          <el-input
            v-model="configForm.accessKeySecret"
            type="password"
            placeholder="请输入访问密钥"
            show-password
          />
        </el-form-item>
        <el-form-item label="短信签名" prop="signName">
          <el-input v-model="configForm.signName" placeholder="请输入短信签名" />
        </el-form-item>
        <el-form-item label="服务端点" prop="endpoint">
          <el-input v-model="configForm.endpoint" placeholder="请输入服务端点" />
        </el-form-item>
      </el-form>
      
      <div slot="footer" class="dialog-footer">
        <el-button @click="showConfigDialog = false">取消</el-button>
        <el-button type="warning" @click="testConfig">测试配置</el-button>
        <el-button type="primary" @click="saveConfig">保存配置</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import smsNotificationService from '@/utils/SmsNotificationService'

export default {
  name: 'SmsNotificationIndex',
  data() {
    return {
      // 统计数据
      statistics: {
        totalSent: 0,
        successCount: 0,
        failCount: 0,
        templateCount: 0
      },
      
      // 搜索参数
      searchParams: {
        phone: '',
        businessType: '',
        status: '',
        timeRange: [],
        page: 1,
        size: 10
      },
      
      // 短信记录
      smsRecords: [],
      total: 0,
      recordsLoading: false,
      
      // 短信模板
      smsTemplates: [],
      
      // 对话框显示状态
      showSendDialog: false,
      showTemplateDialog: false,
      showCreateTemplateDialog: false,
      showConfigDialog: false,
      
      // 发送表单
      sendForm: {
        sendType: 'single',
        phone: '',
        phonesText: '',
        phones: [],
        templateCode: '',
        businessType: 'SYSTEM_NOTICE',
        paramsText: '{}',
        params: {},
        remark: ''
      },
      
      // 配置表单
      configForm: {
        provider: 'aliyun',
        accessKeyId: '',
        accessKeySecret: '',
        signName: '',
        endpoint: ''
      },
      
      // 加载状态
      sendLoading: false,
      
      // 业务类型映射
      businessTypes: {},
      
      // 短信状态映射
      smsStatus: {}
    }
  },
  
  created() {
    this.initData()
  },
  
  methods: {
    /**
     * 初始化数据
     */
    async initData() {
      // 获取统计数据
      await this.loadStatistics()
      
      // 获取短信记录
      await this.loadSmsRecords()
      
      // 获取短信模板
      await this.loadSmsTemplates()
      
      // 获取短信配置
      await this.loadSmsConfig()
      
      // 获取业务类型和状态映射
      this.businessTypes = smsNotificationService.businessTypes
      this.smsStatus = smsNotificationService.smsStatus
    },
    
    /**
     * 加载统计数据
     */
    async loadStatistics() {
      try {
        const result = await smsNotificationService.getSmsStatistics()
        if (result.success) {
          this.statistics = result.statistics
        }
      } catch (error) {
        console.error('加载统计数据失败:', error)
      }
    },
    
    /**
     * 加载短信记录
     */
    async loadSmsRecords() {
      this.recordsLoading = true
      try {
        const params = { ...this.searchParams }
        if (params.timeRange && params.timeRange.length === 2) {
          params.startTime = params.timeRange[0]
          params.endTime = params.timeRange[1]
        }
        delete params.timeRange
        
        const result = await smsNotificationService.getSmsRecords(params)
        if (result.success) {
          this.smsRecords = result.records
          this.total = result.total
        }
      } catch (error) {
        console.error('加载短信记录失败:', error)
        this.$message.error('加载短信记录失败')
      } finally {
        this.recordsLoading = false
      }
    },
    
    /**
     * 加载短信模板
     */
    async loadSmsTemplates() {
      try {
        const result = await smsNotificationService.getSmsTemplates()
        if (result.success) {
          this.smsTemplates = result.templates
        }
      } catch (error) {
        console.error('加载短信模板失败:', error)
      }
    },
    
    /**
     * 加载短信配置
     */
    async loadSmsConfig() {
      try {
        const result = await smsNotificationService.getSmsConfig()
        if (result.success) {
          this.configForm = { ...result.config }
        }
      } catch (error) {
        console.error('加载短信配置失败:', error)
      }
    },
    
    /**
     * 搜索记录
     */
    searchRecords() {
      this.searchParams.page = 1
      this.loadSmsRecords()
    },
    
    /**
     * 重置搜索
     */
    resetSearch() {
      this.searchParams = {
        phone: '',
        businessType: '',
        status: '',
        timeRange: [],
        page: 1,
        size: 10
      }
      this.loadSmsRecords()
    },
    
    /**
     * 刷新记录
     */
    refreshRecords() {
      this.loadSmsRecords()
    },
    
    /**
     * 处理分页大小变化
     */
    handleSizeChange(val) {
      this.searchParams.size = val
      this.loadSmsRecords()
    },
    
    /**
     * 处理当前页变化
     */
    handleCurrentChange(val) {
      this.searchParams.page = val
      this.loadSmsRecords()
    },
    
    /**
     * 获取状态标签类型
     */
    getStatusTagType(status) {
      const statusMap = {
        'SUCCESS': 'success',
        'FAILED': 'danger',
        'PENDING': 'info',
        'SENDING': 'warning',
        'TIMEOUT': 'danger'
      }
      return statusMap[status] || 'info'
    },
    
    /**
     * 处理手机号输入
     */
    handlePhonesInput() {
      if (this.sendForm.phonesText) {
        this.sendForm.phones = this.sendForm.phonesText
          .split(',')
          .map(phone => phone.trim())
          .filter(phone => phone)
      } else {
        this.sendForm.phones = []
      }
    },
    
    /**
     * 处理参数输入
     */
    handleParamsInput() {
      try {
        if (this.sendForm.paramsText) {
          this.sendForm.params = JSON.parse(this.sendForm.paramsText)
        } else {
          this.sendForm.params = {}
        }
      } catch (error) {
        // 参数格式错误时不更新
      }
    },
    
    /**
     * 提交发送表单
     */
    async submitSendForm() {
      try {
        await this.$refs.sendForm.validate()
        
        this.sendLoading = true
        
        let result
        if (this.sendForm.sendType === 'single') {
          result = await smsNotificationService.sendSingleSms(
            this.sendForm.phone,
            this.sendForm.templateCode,
            this.sendForm.params,
            this.sendForm.businessType,
            this.sendForm.remark
          )
        } else {
          result = await smsNotificationService.sendBatchSms(
            this.sendForm.phones,
            this.sendForm.templateCode,
            this.sendForm.params,
            this.sendForm.businessType,
            this.sendForm.remark
          )
        }
        
        if (result.success) {
          this.$message.success(result.message)
          this.showSendDialog = false
          this.refreshRecords()
          this.loadStatistics()
        } else {
          this.$message.error(result.message)
        }
      } catch (error) {
        console.error('发送短信失败:', error)
        this.$message.error('发送短信失败')
      } finally {
        this.sendLoading = false
      }
    },
    
    /**
     * 重置发送表单
     */
    resetSendForm() {
      this.sendForm = {
        sendType: 'single',
        phone: '',
        phonesText: '',
        phones: [],
        templateCode: '',
        businessType: 'SYSTEM_NOTICE',
        paramsText: '{}',
        params: {},
        remark: ''
      }
      this.$refs.sendForm?.resetFields()
    },
    
    /**
     * 编辑模板
     */
    editTemplate(template) {
      this.templateForm = { ...template }
      this.showCreateTemplateDialog = true
    },
    
    /**
     * 删除模板
     */
    async deleteTemplate(template) {
      try {
        await this.$confirm('确认删除该模板吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        
        const result = await smsNotificationService.deleteSmsTemplate(template.id)
        if (result.success) {
          this.$message.success('删除成功')
          this.loadSmsTemplates()
        } else {
          this.$message.error(result.message)
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('删除模板失败:', error)
          this.$message.error('删除模板失败')
        }
      }
    },
    
    /**
     * 提交模板表单
     */
    async submitTemplateForm() {
      try {
        await this.$refs.templateForm.validate()
        
        let result
        if (this.templateForm.id) {
          result = await smsNotificationService.updateSmsTemplate(
            this.templateForm.id,
            this.templateForm
          )
        } else {
          result = await smsNotificationService.createSmsTemplate(this.templateForm)
        }
        
        if (result.success) {
          this.$message.success(result.message)
          this.showCreateTemplateDialog = false
          this.loadSmsTemplates()
        } else {
          this.$message.error(result.message)
        }
      } catch (error) {
        console.error('保存模板失败:', error)
        this.$message.error('保存模板失败')
      }
    },
    
    /**
     * 重置模板表单
     */
    resetTemplateForm() {
      this.templateForm = {
        id: null,
        templateCode: '',
        templateName: '',
        businessType: '',
        templateContent: '',
        status: '1',
        remark: ''
      }
      this.$refs.templateForm?.resetFields()
    },
    
    /**
     * 测试配置
     */
    async testConfig() {
      try {
        const testPhone = this.$prompt('请输入测试手机号', '测试配置', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          inputPattern: /^1[3-9]\d{9}$/,
          inputErrorMessage: '手机号格式不正确'
        })
        
        if (testPhone.value) {
          const result = await smsNotificationService.testSmsConfig(testPhone.value)
          if (result.success) {
            this.$message.success('配置测试成功')
          } else {
            this.$message.error(result.message)
          }
        }
      } catch (error) {
        if (error !== 'cancel') {
          console.error('测试配置失败:', error)
          this.$message.error('测试配置失败')
        }
      }
    },
    
    /**
     * 保存配置
     */
    async saveConfig() {
      try {
        await this.$refs.configForm.validate()
        
        const result = await smsNotificationService.updateSmsConfig(this.configForm)
        if (result.success) {
          this.$message.success('配置保存成功')
          this.showConfigDialog = false
        } else {
          this.$message.error(result.message)
        }
      } catch (error) {
        console.error('保存配置失败:', error)
        this.$message.error('保存配置失败')
      }
    }
  }
}
</script>

<style scoped>
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
  color: #303133;
}

.header-actions {
  display: flex;
  gap: 10px;
}

.stat-card {
  border: none;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.stat-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  margin-right: 20px;
  font-size: 48px;
  color: #409EFF;
}

.stat-icon.success {
  color: #67C23A;
}

.stat-icon.warning {
  color: #E6A23C;
}

.stat-icon.info {
  color: #909399;
}

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.stat-label {
  color: #606266;
  font-size: 14px;
}

.filter-container {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 10px;
}

.filter-item {
  margin-right: 10px;
}

.template-header {
  margin-bottom: 20px;
}
</style>
