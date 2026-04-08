<template>
  <div class="custom-report">
    <el-card>
      <div slot="header">
        <span>自定义报表</span>
        <el-button style="float: right" type="primary" @click="showCreateReportDialog">创建报表</el-button>
      </div>
      
      <el-table :data="reportList" style="width: 100%">
        <el-table-column prop="name" label="报表名称" width="200"></el-table-column>
        <el-table-column prop="type" label="报表类型" width="150">
          <template slot-scope="scope">
            <el-tag :type="getTypeTag(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="报表描述" width="250"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'active' ? 'success' : 'info'">
              {{ scope.row.status === 'active' ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="250">
          <template slot-scope="scope">
            <el-button size="mini" @click="viewReport(scope.row)">查看</el-button>
            <el-button size="mini" type="primary" @click="editReport(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteReport(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEditMode ? '编辑自定义报表' : '创建自定义报表'" :visible.sync="createReportDialogVisible" width="800px">
      <el-form :model="reportForm" :rules="reportRules" ref="reportForm" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="报表名称" prop="name">
              <el-input v-model="reportForm.name" placeholder="请输入报表名称"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报表类型" prop="type">
              <el-select v-model="reportForm.type" placeholder="请选择报表类型">
                <el-option label="订单统计报表" value="order"></el-option>
                <el-option label="收入分析报表" value="revenue"></el-option>
                <el-option label="客户分析报表" value="customer"></el-option>
                <el-option label="运输效率报表" value="transport"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="报表描述" prop="description">
              <el-input type="textarea" v-model="reportForm.description" placeholder="请输入报表描述" :rows="3"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="时间范围" prop="timeRange">
              <el-select v-model="reportForm.timeRange" placeholder="请选择时间范围">
                <el-option label="最近7天" value="7days"></el-option>
                <el-option label="最近30天" value="30days"></el-option>
                <el-option label="最近90天" value="90days"></el-option>
                <el-option label="自定义" value="custom"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数据维度" prop="dimensions">
              <el-select v-model="reportForm.dimensions" multiple placeholder="请选择数据维度">
                <el-option label="时间" value="time"></el-option>
                <el-option label="地区" value="region"></el-option>
                <el-option label="客户" value="customer"></el-option>
                <el-option label="货物类型" value="cargo"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="图表类型" prop="chartType">
              <el-radio-group v-model="reportForm.chartType">
                <el-radio label="line">折线图</el-radio>
                <el-radio label="bar">柱状图</el-radio>
                <el-radio label="pie">饼图</el-radio>
                <el-radio label="table">表格</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="createReportDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmCreateReport">{{ isEditMode ? '确认保存' : '确认创建' }}</el-button>
      </div>
    </el-dialog>

    <el-dialog title="报表预览" :visible.sync="viewReportDialogVisible" width="1000px">
      <div class="report-preview">
        <div class="report-header">
          <h3>{{ currentReport.name }}</h3>
          <p>{{ currentReport.description }}</p>
        </div>
        
        <div class="report-filters">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-date-picker v-model="reportDateRange" type="daterange" placeholder="选择日期范围"></el-date-picker>
            </el-col>
            <el-col :span="6">
              <el-select v-model="reportRegion" placeholder="选择地区">
                <el-option label="全部地区" value="all"></el-option>
                <el-option label="华北地区" value="north"></el-option>
                <el-option label="华东地区" value="east"></el-option>
              </el-select>
            </el-col>
            <el-col :span="6">
              <el-button type="primary" @click="generateReport">生成报表</el-button>
            </el-col>
            <el-col :span="6">
              <el-button @click="exportReport">导出报表</el-button>
            </el-col>
          </el-row>
        </div>
        
        <div class="report-content">
          <el-card>
            <div slot="header">图表展示</div>
            <div class="simulate-chart">
              <div v-for="item in previewChartSeries" :key="item.period" class="chart-row">
                <div class="chart-label">{{ item.period }}</div>
                <div class="chart-bar-wrap">
                  <div class="chart-bar" :style="{ width: item.width + '%' }"></div>
                </div>
                <div class="chart-value">{{ item.value }}</div>
              </div>
            </div>
          </el-card>
          <el-row :gutter="16">
            <el-col :span="6" v-for="item in previewSummary" :key="item.label">
              <el-card class="summary-card">
                <div class="summary-label">{{ item.label }}</div>
                <div class="summary-value">{{ item.value }}</div>
              </el-card>
            </el-col>
          </el-row>
          <el-card style="margin-top: 16px;">
            <div slot="header">趋势明细</div>
            <el-table :data="previewTrend" size="mini" style="width: 100%">
              <el-table-column prop="period" label="周期" width="140"></el-table-column>
              <el-table-column prop="metricA" :label="previewMetricLabelA"></el-table-column>
              <el-table-column prop="metricB" :label="previewMetricLabelB"></el-table-column>
              <el-table-column prop="metricC" label="变化率"></el-table-column>
            </el-table>
          </el-card>
          <el-card style="margin-top: 16px;">
            <div slot="header">维度分布</div>
            <el-table :data="previewDimensions" size="mini" style="width: 100%">
              <el-table-column prop="dimension" label="维度" width="180"></el-table-column>
              <el-table-column prop="value" label="指标值" width="140"></el-table-column>
              <el-table-column prop="ratio" label="占比" width="120"></el-table-column>
              <el-table-column prop="remark" label="说明"></el-table-column>
            </el-table>
          </el-card>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Custom',
  data() {
    return {
      reportList: [
        {
          id: 1,
          name: '月度订单统计报表',
          type: '订单统计报表',
          description: '统计每月订单数量、金额等关键指标',
          createTime: '2025-01-01 00:00:00',
          status: 'active'
        },
        {
          id: 2,
          name: '客户收入分析报表',
          type: '收入分析报表',
          description: '分析各客户收入贡献和趋势',
          createTime: '2025-01-02 00:00:00',
          status: 'active'
        }
      ],
      createReportDialogVisible: false,
      viewReportDialogVisible: false,
      currentReport: {},
      reportForm: {
        name: '',
        type: '',
        description: '',
        timeRange: '',
        dimensions: [],
        chartType: 'line'
      },
      reportRules: {
        name: [
          { required: true, message: '请输入报表名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择报表类型', trigger: 'change' }
        ],
        timeRange: [
          { required: true, message: '请选择时间范围', trigger: 'change' }
        ]
      },
      reportDateRange: [],
      reportRegion: 'all',
      previewSummary: [],
      previewTrend: [],
      previewDimensions: [],
      previewChartSeries: [],
      previewMetricLabelA: '指标A',
      previewMetricLabelB: '指标B',
      isEditMode: false,
      editingReportId: null
    }
  },
  methods: {
    getTypeTag(type) {
      const typeMap = {
        '订单统计报表': 'success',
        '收入分析报表': 'warning',
        '客户分析报表': 'info',
        '运输效率报表': 'primary'
      }
      return typeMap[type] || 'info'
    },
    getTypeDisplayName(typeCode) {
      const typeMap = {
        'order': '订单统计报表',
        'revenue': '收入分析报表',
        'customer': '客户分析报表',
        'transport': '运输效率报表'
      }
      return typeMap[typeCode] || typeCode
    },
    getTypeCodeByDisplayName(displayName) {
      const typeMap = {
        '订单统计报表': 'order',
        '收入分析报表': 'revenue',
        '客户分析报表': 'customer',
        '运输效率报表': 'transport'
      }
      return typeMap[displayName] || 'order'
    },
    showCreateReportDialog() {
      this.isEditMode = false
      this.editingReportId = null
      this.resetReportForm()
      this.createReportDialogVisible = true
    },
    viewReport(row) {
      this.currentReport = { ...row }
      this.reportRegion = 'all'
      this.reportDateRange = []
      this.generateReport()
      this.viewReportDialogVisible = true
    },
    editReport(row) {
      this.isEditMode = true
      this.editingReportId = row.id
      this.reportForm = {
        name: row.name || '',
        type: this.getTypeCodeByDisplayName(row.type),
        description: row.description || '',
        timeRange: row.timeRange || '30days',
        dimensions: Array.isArray(row.dimensions) ? [...row.dimensions] : ['time', 'region'],
        chartType: row.chartType || 'line'
      }
      this.createReportDialogVisible = true
    },
    deleteReport(row) {
      this.$confirm(`确认删除报表 ${row.name}？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.reportList = this.reportList.filter(item => item.id !== row.id)
        this.$message.success('删除成功')
      })
    },
    async confirmCreateReport() {
      try {
        const valid = await this.validateReportForm()
        if (!valid) {
          return
        }
        const payload = {
          id: this.isEditMode ? this.editingReportId : Date.now(),
          name: this.reportForm.name,
          type: this.getTypeDisplayName(this.reportForm.type),
          description: this.reportForm.description || '前端模拟生成报表',
          createTime: this.isEditMode
            ? (this.reportList.find(item => item.id === this.editingReportId)?.createTime || new Date().toLocaleString())
            : new Date().toLocaleString(),
          status: 'active',
          chartType: this.reportForm.chartType,
          dimensions: [...this.reportForm.dimensions],
          timeRange: this.reportForm.timeRange
        }
        if (this.isEditMode) {
          this.reportList = this.reportList.map(item => (item.id === this.editingReportId ? payload : item))
          this.$message.success('报表保存成功！')
        } else {
          this.reportList.unshift(payload)
          this.$message.success('报表创建成功！')
        }
        this.createReportDialogVisible = false
        this.resetReportForm()
        this.isEditMode = false
        this.editingReportId = null
      } catch (error) {
        this.$message.error('创建报表失败: ' + (error.message || '未知错误'))
      }
    },
    validateReportForm() {
      return new Promise(resolve => {
        this.$refs.reportForm.validate(valid => resolve(valid))
      })
    },
    resetReportForm() {
      this.reportForm = {
        name: '',
        type: '',
        description: '',
        timeRange: '',
        dimensions: [],
        chartType: 'line'
      }
      this.$nextTick(() => {
        if (this.$refs.reportForm) {
          this.$refs.reportForm.clearValidate()
        }
      })
    },
    generateReport() {
      const reportType = this.currentReport.type || this.getTypeDisplayName(this.reportForm.type)
      const periodBase = this.reportDateRange && this.reportDateRange.length === 2 ? '自定义区间' : '最近30天'
      if (reportType === '收入分析报表') {
        this.previewMetricLabelA = '收入(万元)'
        this.previewMetricLabelB = '毛利(万元)'
        this.previewSummary = [
          { label: '总收入', value: '286.4万' },
          { label: '毛利', value: '72.5万' },
          { label: '毛利率', value: '25.3%' },
          { label: '客单价', value: '0.63万' }
        ]
      } else if (reportType === '客户分析报表') {
        this.previewMetricLabelA = '客户数'
        this.previewMetricLabelB = '活跃客户'
        this.previewSummary = [
          { label: '总客户数', value: '126' },
          { label: '活跃客户', value: '98' },
          { label: '复购率', value: '68.1%' },
          { label: '流失率', value: '4.2%' }
        ]
      } else if (reportType === '运输效率报表') {
        this.previewMetricLabelA = '平均时效(小时)'
        this.previewMetricLabelB = '准时率'
        this.previewSummary = [
          { label: '运输单量', value: '1,243' },
          { label: '平均时效', value: '23.7h' },
          { label: '准时签收', value: '95.8%' },
          { label: '异常率', value: '1.4%' }
        ]
      } else {
        this.previewMetricLabelA = '订单数'
        this.previewMetricLabelB = '完成数'
        this.previewSummary = [
          { label: '总订单', value: '1,628' },
          { label: '完成订单', value: '1,512' },
          { label: '取消订单', value: '39' },
          { label: '完成率', value: '92.9%' }
        ]
      }
      this.previewTrend = [
        { period: `${periodBase}-第1周`, metricA: '220', metricB: '203', metricC: '+6.8%' },
        { period: `${periodBase}-第2周`, metricA: '246', metricB: '228', metricC: '+4.2%' },
        { period: `${periodBase}-第3周`, metricA: '271', metricB: '252', metricC: '+7.6%' },
        { period: `${periodBase}-第4周`, metricA: '289', metricB: '269', metricC: '+5.1%' }
      ]
      const maxValue = Math.max(...this.previewTrend.map(item => Number(item.metricA)), 1)
      this.previewChartSeries = this.previewTrend.map(item => ({
        period: item.period,
        value: item.metricA,
        width: Math.round((Number(item.metricA) / maxValue) * 100)
      }))
      const regionLabel = this.reportRegion === 'all' ? '全部地区' : (this.reportRegion === 'north' ? '华北地区' : '华东地区')
      this.previewDimensions = [
        { dimension: `区域-${regionLabel}`, value: '412', ratio: '31.7%', remark: '主力市场贡献稳定' },
        { dimension: '大客户', value: '356', ratio: '27.4%', remark: 'Top10客户贡献较高' },
        { dimension: '中型客户', value: '501', ratio: '38.5%', remark: '增长潜力最大' },
        { dimension: '新客户', value: '31', ratio: '2.4%', remark: '转化率持续提升' }
      ]
      this.$message.success('报表生成成功！')
    },
    exportReport() {
      this.$message.success('报表导出成功！')
    }
  }
}
</script>

<style scoped>
.custom-report {
  padding: 20px;
}
.dialog-footer {
  text-align: right;
}
.report-preview {
  padding: 20px;
}
.report-header {
  text-align: center;
  margin-bottom: 20px;
}
.report-header h3 {
  margin: 0 0 10px 0;
  color: #303133;
}
.report-header p {
  margin: 0;
  color: #606266;
}
.report-filters {
  margin-bottom: 20px;
  padding: 20px;
  background: #f5f5f5;
  border-radius: 4px;
}
.report-content {
  margin-top: 20px;
}
.summary-card {
  text-align: center;
}
.simulate-chart {
  padding: 8px 0;
}
.chart-row {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}
.chart-label {
  width: 120px;
  color: #606266;
  font-size: 12px;
}
.chart-bar-wrap {
  flex: 1;
  height: 10px;
  border-radius: 8px;
  background: #ebeef5;
  margin: 0 12px;
  overflow: hidden;
}
.chart-bar {
  height: 100%;
  border-radius: 8px;
  background: linear-gradient(90deg, #409EFF, #67c23a);
}
.chart-value {
  width: 60px;
  color: #303133;
  font-weight: 600;
  text-align: right;
}
.summary-label {
  color: #909399;
  font-size: 13px;
}
.summary-value {
  color: #303133;
  font-size: 24px;
  font-weight: 600;
  margin-top: 6px;
}
.chart-container {
  height: 400px;
  background: #f5f5f5;
  border-radius: 4px;
}
.chart-placeholder {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #909399;
}
.chart-placeholder i {
  font-size: 64px;
  margin-bottom: 20px;
}
</style>
