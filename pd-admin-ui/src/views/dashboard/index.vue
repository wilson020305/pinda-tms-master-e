<template>
  <div class="dashboard-container" v-loading="loading">
    <!-- 错误边界 -->
    <div v-if="hasError" class="error-container">
      <el-alert
        title="页面加载出现问题"
        description="请刷新页面重试，或联系管理员"
        type="warning"
        show-icon
        :closable="true"
        @close="hasError = false">
      </el-alert>
    </div>

    <!-- 正常内容 -->
    <div v-else>
      <!-- 网络状态指示器 -->
      <div class="network-status" v-if="showNetworkStatus">
        <el-alert
          :title="networkStatusMessage"
          :type="networkStatusType"
          :closable="true"
          @close="showNetworkStatus = false"
          show-icon>
        </el-alert>
      </div>

    <!-- 页面标题 -->
    <div class="page-header">
      <h2>系统概览</h2>
      <p>欢迎使用TMS运输管理系统 - 仪表台数据已加载</p>
    </div>

    <div class="role-workbench">
      <el-row :gutter="20" v-if="isOpsRole">
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">待办订单</div>
            <div class="workbench-value">{{ businessUserMetrics.pendingOrders }}</div>
            <el-button type="primary" size="mini" @click="$router.push('/order/list')">进入处理</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">今日任务</div>
            <div class="workbench-value">{{ businessUserMetrics.todayTasks }}</div>
            <el-button type="success" size="mini" @click="$router.push('/transport/dispatch')">查看任务</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">快速录入</div>
            <div class="workbench-desc">订单/费用/回单</div>
            <el-button type="warning" size="mini" @click="$router.push('/order/create')">创建订单</el-button>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" v-else-if="isBusiAdminRole">
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">待审客户</div>
            <div class="workbench-value">{{ businessAdminMetrics.pendingCustomers }}</div>
            <el-button type="primary" size="mini" @click="$router.push('/customer/list')">进入审核</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">异常处理</div>
            <div class="workbench-value">{{ businessAdminMetrics.exceptions }}</div>
            <el-button type="danger" size="mini" @click="$router.push('/transport/dispatch')">处理异常</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">报表中心</div>
            <div class="workbench-desc">运营与绩效分析</div>
            <el-button type="success" size="mini" @click="$router.push('/report/performance')">进入报表</el-button>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" v-else-if="isSysAdminRole">
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">权限概览</div>
            <div class="workbench-desc">账号与角色配置</div>
            <el-button type="primary" size="mini" @click="$router.push('/auth/overview')">进入管理</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">日志审计</div>
            <div class="workbench-desc">操作与异常排查</div>
            <el-button type="warning" size="mini" @click="$router.push('/auth/log')">查看日志</el-button>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6">
          <el-card class="workbench-card" shadow="hover">
            <div class="workbench-title">用户角色分配</div>
            <div class="workbench-desc">用户与角色关系维护</div>
            <el-button type="success" size="mini" @click="$router.push('/auth/user-role')">进入配置</el-button>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon">
              <i class="el-icon-s-home"></i>
            </div>
            <div class="stats-info">
              <div class="stats-number">昌平网点</div>
              <div class="stats-label">北京省/北京市/昌平区/金燕龙</div>
              <div class="stats-details">
                <span>下属机构: 0</span>
                <span>系统员工: 120</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon warning">
              <i class="el-icon-s-cooperation"></i>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ (dashboardData && dashboardData.stats && typeof dashboardData.stats.pendingOrders !== 'undefined') ? dashboardData.stats.pendingOrders : 65 }}</div>
              <div class="stats-label">待分配作业范围</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon danger">
              <i class="el-icon-s-order"></i>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ (dashboardData && dashboardData.stats && typeof dashboardData.stats.totalOrders !== 'undefined') ? dashboardData.stats.totalOrders : 3456 }}</div>
              <div class="stats-label">取件待办</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon success">
              <i class="el-icon-truck"></i>
            </div>
            <div class="stats-info">
              <div class="stats-number">{{ (dashboardData && dashboardData.stats && typeof dashboardData.stats.inTransitOrders !== 'undefined') ? dashboardData.stats.inTransitOrders : 120 }}</div>
              <div class="stats-label">派件待办</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts-row">
      <el-col :xs="24" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>订单趋势</span>
            <el-button style="float: right; padding: 3px 0" type="text">查看详情</el-button>
          </div>
          <div class="chart-container">
            <div id="chart_example" />
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="12">
        <el-card class="chart-card" shadow="hover">
          <div slot="header" class="chart-header">
            <span>订单分布</span>
            <el-button style="float: right; padding: 3px 0" type="text">查看详情</el-button>
          </div>
          <div class="chart-container">
            <div id="chart_example1" />
          </div>
        </el-card>
      </el-col>
    </el-row>
    <!-- 订单总量 订单分布 /-->
    <!-- 任务统计和饼图 -->
    <el-row :gutter="20" class="tasks-row">
      <el-col :xs="24" :lg="8">
        <el-card class="tasks-card" shadow="hover">
          <div slot="header" class="tasks-header">
            <span>任务统计</span>
          </div>
          <div class="tasks-list">
            <div class="task-item">
              <div class="task-icon pickup">
                <i class="el-icon-s-order"></i>
              </div>
              <div class="task-info">
                <div class="task-number">300</div>
                <div class="task-label">取件任务</div>
              </div>
            </div>
            <div class="task-item">
              <div class="task-icon warehouse">
                <i class="el-icon-house"></i>
              </div>
              <div class="task-info">
                <div class="task-number">300</div>
                <div class="task-label">仓库任务</div>
              </div>
            </div>
            <div class="task-item">
              <div class="task-icon delivery">
                <i class="el-icon-truck"></i>
              </div>
              <div class="task-info">
                <div class="task-number">300</div>
                <div class="task-label">派件任务</div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :lg="16">
        <el-card class="pie-chart-card" shadow="hover">
          <div slot="header" class="pie-chart-header">
            <span>任务分布</span>
          </div>
          <div class="pie-chart-container">
            <div id="chart_example2" />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 作业信息 /-->
    </div>
  </div>
</template>
<script>
import echarts from 'echarts'
import 'echarts/map/js/china.js'
import { normalizeRole, ROLE_CODES } from '@/config/roles'

export default {
  name: 'Dashboard',
  data() {
    return {
      loading: false,
      // 错误处理
      hasError: false,
      // 网络状态指示器
      showNetworkStatus: true,
      networkStatusMessage: '正在初始化...',
      networkStatusType: 'info',
      // 仪表板数据 - 提供完整的默认值
      dashboardData: {
        stats: {
          totalOrders: 3456,
          pendingOrders: 65,
          inTransitOrders: 120,
          completedOrders: 3271
        },
        orderTrend: [995, 666, 444, 858, 654, 236, 645, 546, 846, 225, 547, 356],
        orderDistribution: [
          { name: '北京', value: 599 },
          { name: '上海', value: 142 },
          { name: '黑龙江', value: 44 },
          { name: '深圳', value: 92 },
          { name: '湖北', value: 810 },
          { name: '四川', value: 453 }
        ],
        taskDistribution: [
          { name: '取件任务', value: 300 },
          { name: '仓库任务', value: 300 },
          { name: '派件任务', value: 300 },
          { name: '待分配任务', value: 65 }
        ]
      },
      businessUserMetrics: {
        pendingOrders: 18,
        todayTasks: 12
      },
      businessAdminMetrics: {
        pendingCustomers: 9,
        exceptions: 4
      }
    }
  },
  computed: {
    currentRole() {
      const role = this.$store.state.account.userRole || this.$store.state.account.user?.role
      return normalizeRole(role)
    },
    isOpsRole() {
      return [ROLE_CODES.ROLE_OPS, ROLE_CODES.ROLE_FLEET_DISPATCHER].includes(this.currentRole)
    },
    isBusiAdminRole() {
      return [ROLE_CODES.ROLE_OPS_ANALYST, ROLE_CODES.ROLE_RECON_SETTLEMENT].includes(this.currentRole)
    },
    isSysAdminRole() {
      return [ROLE_CODES.ROLE_IAM_ADMIN, ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN].includes(this.currentRole)
    }
  },
  errorCaptured(err, vm, info) {
    const name = (vm && vm.$options && vm.$options.name) || ''
    console.warn('仪表板组件捕获错误:', err.message, info, name)

    // 如果是Element UI相关错误，标记但不阻止渲染
    if (err.message && (err.message.includes('$options') || err.message.includes('form'))) {
      console.warn('Element UI兼容性错误，已忽略')
      return false // 阻止错误继续传播
    }

    // 其他严重错误
    this.hasError = true
    return false
  },
  mounted: function() {
    try {
      this.loadDashboardData()
    } catch (error) {
      console.error('仪表板初始化失败:', error)
      this.hasError = true
    }
  },

  created() {},
  methods: {
    // 加载仪表板数据
    async loadDashboardData() {
      try {
        this.loading = true
        this.showNetworkStatus = true
        this.networkStatusMessage = '正在生成本地仪表盘数据...'
        this.networkStatusType = 'info'
        this.loadDefaultData()
        this.networkStatusMessage = '✅ 首页使用前端虚拟数据'
        this.networkStatusType = 'success'
        
      } catch (error) {
        console.error('加载仪表板数据失败:', error)

        // 检查是否是严重错误
        if (error.message && error.message.includes('$options')) {
          console.warn('Element UI错误，忽略并继续')
        } else {
          this.hasError = true
        }

        // 确保有默认数据
        this.loadDefaultData()
      } finally {
        this.loading = false

        // 3秒后自动隐藏网络状态提示
        setTimeout(() => {
          this.showNetworkStatus = false
        }, 3000)
      }
    },
    
    // 加载默认数据
    loadDefaultData() {
      const randomSeries = Array.from({ length: 12 }, () => Math.floor(200 + Math.random() * 1000))
      const totalOrders = randomSeries.reduce((sum, current) => sum + current, 0)
      const pendingOrders = Math.floor(totalOrders * 0.08)
      const inTransitOrders = Math.floor(totalOrders * 0.12)
      this.dashboardData = {
        stats: {
          totalOrders,
          pendingOrders,
          inTransitOrders,
          completedOrders: totalOrders - pendingOrders - inTransitOrders
        },
        orderTrend: randomSeries,
        orderDistribution: [
          { name: '北京', value: Math.floor(200 + Math.random() * 500) },
          { name: '上海', value: Math.floor(100 + Math.random() * 300) },
          { name: '黑龙江', value: Math.floor(40 + Math.random() * 160) },
          { name: '深圳', value: Math.floor(80 + Math.random() * 220) },
          { name: '湖北', value: Math.floor(120 + Math.random() * 260) },
          { name: '四川', value: Math.floor(100 + Math.random() * 260) }
        ],
        taskDistribution: [
          { name: '取件任务', value: Math.floor(80 + Math.random() * 220) },
          { name: '仓库任务', value: Math.floor(60 + Math.random() * 200) },
          { name: '派件任务', value: Math.floor(100 + Math.random() * 280) },
          { name: '待分配任务', value: Math.floor(20 + Math.random() * 80) }
        ]
      }
      
      // 使用默认数据初始化图表
      this.$nextTick(() => {
        this.initCharts()
      })
    },
    
    initCharts() {
      this.initOrderTrendChart()
      this.initOrderDistributionChart()
      this.initTaskDistributionChart()
    },
    
    initOrderTrendChart() {
      const myChart = echarts.init(document.getElementById('chart_example'))
      const option = {
        title: {
          text: '订单趋势分析',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'normal'
          }
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月'],
          axisTick: {
            alignWithLabel: true
          }
        },
        yAxis: {
          type: 'value',
          name: '订单数量'
        },
        series: [
          {
            name: '订单数量',
            type: 'bar',
            barWidth: '60%',
            data: this.dashboardData.orderTrend || [995, 666, 444, 858, 654, 236, 645, 546, 846, 225, 547, 356],
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#83bff6' },
                { offset: 0.5, color: '#188df0' },
                { offset: 1, color: '#188df0' }
              ])
            }
          }
        ]
      }
      myChart.setOption(option)
      window.addEventListener('resize', () => myChart.resize())
    },
    
    initOrderDistributionChart() {
      const myChart = echarts.init(document.getElementById('chart_example1'))
      const option = {
        title: {
          text: '订单地理分布',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'normal'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} (订单数量)'
        },
        visualMap: {
          min: 0,
          max: 1000,
          left: 'left',
          top: 'bottom',
          text: ['高', '低'],
          calculable: true,
          inRange: {
            color: ['#e0f3f8', '#045fb4']
          }
        },
        series: [
          {
            name: '订单分布',
            type: 'map',
            map: 'china',
            roam: true,
            emphasis: {
              label: {
                show: true
              }
            },
            data: this.dashboardData.orderDistribution || [
              { name: '北京', value: 599 },
              { name: '上海', value: 142 },
              { name: '黑龙江', value: 44 },
              { name: '深圳', value: 92 },
              { name: '湖北', value: 810 },
              { name: '四川', value: 453 }
            ]
          }
        ]
      }
      myChart.setOption(option)
      window.addEventListener('resize', () => myChart.resize())
    },
    
    initTaskDistributionChart() {
      const myChart = echarts.init(document.getElementById('chart_example2'))
      const option = {
        title: {
          text: '任务类型分布',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'normal'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          data: ['取件任务', '仓库任务', '派件任务', '待分配任务']
        },
        series: [
          {
            name: '任务分布',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['60%', '50%'],
            avoidLabelOverlap: false,
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              label: {
                show: true,
                fontSize: '18',
                fontWeight: 'bold'
              }
            },
            labelLine: {
              show: false
            },
            data: this.dashboardData.taskDistribution || [
              { value: 300, name: '取件任务', itemStyle: { color: '#667eea' } },
              { value: 300, name: '仓库任务', itemStyle: { color: '#f093fb' } },
              { value: 300, name: '派件任务', itemStyle: { color: '#a8edea' } },
              { value: 65, name: '待分配任务', itemStyle: { color: '#ff9a9e' } }
            ]
          }
        ]
      }
      myChart.setOption(option)
      window.addEventListener('resize', () => myChart.resize())
    }
  }
}
</script>
<style rel="stylesheet/scss" lang="scss" scoped>
.dashboard-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.page-header {
  margin-bottom: 24px;
  text-align: center;
  
  h2 {
    font-size: 28px;
    color: #303133;
    margin: 0 0 8px 0;
    font-weight: 600;
  }
  
  p {
    font-size: 16px;
    color: #909399;
    margin: 0;
  }
}

.role-workbench {
  margin-bottom: 20px;
}

.workbench-card {
  text-align: center;
  .workbench-title {
    font-size: 16px;
    font-weight: 600;
    margin-bottom: 6px;
  }
  .workbench-value {
    font-size: 28px;
    font-weight: 700;
    margin-bottom: 8px;
  }
  .workbench-desc {
    color: #909399;
    margin-bottom: 8px;
  }
}

.stats-row {
  margin-bottom: 24px;
}

.stats-card {
  .stats-content {
    display: flex;
    align-items: center;
    padding: 20px;
    
    .stats-icon {
      width: 60px;
      height: 60px;
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 16px;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      
      i {
        font-size: 28px;
        color: white;
      }
      
      &.warning {
        background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
      }
      
      &.danger {
        background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 100%);
      }
      
      &.success {
        background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
      }
    }
    
    .stats-info {
      flex: 1;
      
      .stats-number {
        font-size: 24px;
        font-weight: 600;
        color: #303133;
        margin-bottom: 4px;
      }
      
      .stats-label {
        font-size: 14px;
        color: #909399;
        margin-bottom: 8px;
      }
      
      .stats-details {
        display: flex;
        gap: 16px;
        
        span {
          font-size: 12px;
          color: #606266;
        }
      }
    }
  }
}

.charts-row {
  margin-bottom: 24px;
}

.chart-card {
  .chart-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    
    span {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }
  
  .chart-container {
    height: 350px;
    padding: 20px 0;
  }
}

.tasks-row {
  margin-bottom: 24px;
}

.tasks-card {
  .tasks-header {
    span {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }
  
  .tasks-list {
    .task-item {
      display: flex;
      align-items: center;
      padding: 16px 0;
      border-bottom: 1px solid #f0f0f0;
      
      &:last-child {
        border-bottom: none;
      }
      
      .task-icon {
        width: 40px;
        height: 40px;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: 12px;
        
        i {
          font-size: 20px;
          color: white;
        }
        
        &.pickup {
          background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        
        &.warehouse {
          background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
        }
        
        &.delivery {
          background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
        }
      }
      
      .task-info {
        flex: 1;
        
        .task-number {
          font-size: 18px;
          font-weight: 600;
          color: #303133;
          margin-bottom: 2px;
        }
        
        .task-label {
          font-size: 14px;
          color: #909399;
        }
      }
    }
  }
}

.pie-chart-card {
  .pie-chart-header {
    span {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }
  
  .pie-chart-container {
    height: 300px;
    padding: 20px 0;
  }
}

#chart_example,
#chart_example1 {
  height: 100%;
  margin: 0 auto;
}

#chart_example2 {
  height: 100%;
  margin: 0 auto;
}
.box-card {
  padding: 5px 10px;
  .header {
    height: 25px;
    span {
      color: #97a8be;
      font-size: 14px;
    }
    .item {
      color: #97a8be;
      float: right;
      padding: 3px 0;
    }
  }
  // 总销售额
  .total {
    font-size: 30px;
    height: 140px;
    line-height: 100px;
  }
  .trends {
    height: 22px;
    font-size: 14px;
    span {
      display: inline;
      i {
        color: red;
      }
    }
    span:last-child {
      margin-left: 20px;
      display: inline;
      i {
        color: green;
      }
    }
  }
  .chart {
    height: 160px;
  }
  .hr {
    border-top: 1px solid #e8e8e8;
    margin: 0px 0px 10px 0px;
  }
  .footer {
    span {
      font-size: 14px;
      line-height: 22px;
    }
    span:last-child {
      margin-left: 8px;
      color: rgba(0, 0, 0, 0.85);
    }
  }
  // 总销售额 end
}
// 销售额
.sales-card {
  position: relative;
  .header {
    position: absolute;
    right: 20px;
    top: 15px;
    z-index: 1;
  }
  .chart {
    widows: 100%;
    height: 300px;
  }
  .table {
    color: rgba(0, 0, 0, 0.65);
    h4 {
      color: #000;
      font-weight: 500;
    }
    ul {
      list-style: none;
      margin: 0px;
      padding: 0px;
      .row {
        margin-bottom: 10px;
      }
    }
    .circular {
      width: 20px;
      height: 20px;
      background-color: #314659;
      color: #fff;
      text-align: center;
      font-size: 12px;
      line-height: 20px;
      font-weight: 600;
      border-radius: 50%;
    }
    .light {
      background-color: #f5f5f5;
      color: rgba(0, 0, 0, 0.65);
    }
  }
}

// 线上热门搜索
.hots {
  height: 400px;
  position: relative;
  .header {
    color: #97a8be;
    .ops {
      position: absolute;
      right: 20px;
    }
  }
  .pagination {
    position: absolute;
    right: 12px;
    bottom: 5px;
  }
  .chart {
    height: 300px;
  }
}

// 周搜索
.month-card {
  height: 400px;
  .chart {
    height: 300px;
  }
}

// 网络状态指示器样式
.network-status {
  margin-bottom: 20px;

  .el-alert {
    border-radius: 8px;

    &.el-alert--success {
      background-color: #f0f9ff;
      border-color: #67c23a;
    }

    &.el-alert--warning {
      background-color: #fdf6ec;
      border-color: #e6a23c;
    }

    &.el-alert--error {
      background-color: #fef0f0;
      border-color: #f56c6c;
    }

    &.el-alert--info {
      background-color: #f4f4f5;
      border-color: #909399;
    }
  }
}
</style>
