<template>
  <div class="performance" v-loading="loading">
    <el-card>
      <div slot="header">
        <span>绩效报表</span>
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          style="float: right; margin-left: 10px;"
          @change="loadReportData">
        </el-date-picker>
      </div>
      
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-number">{{ reportData.totalOrders }}</div>
            <div class="stat-label">总订单数</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-number">{{ reportData.completedOrders }}</div>
            <div class="stat-label">已完成订单</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-number">{{ reportData.totalRevenue }}</div>
            <div class="stat-label">总收入(万元)</div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card class="stat-card">
            <div class="stat-number">{{ reportData.avgDeliveryTime }}</div>
            <div class="stat-label">平均配送时间(小时)</div>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row :gutter="20" style="margin-top: 20px;">
        <el-col :span="12">
          <el-card>
            <div slot="header">订单趋势</div>
            <el-table :data="trendData" size="mini" style="width: 100%">
              <el-table-column prop="period" label="周期" width="120"></el-table-column>
              <el-table-column prop="orders" label="订单数" width="100"></el-table-column>
              <el-table-column prop="completed" label="完成数" width="100"></el-table-column>
              <el-table-column prop="onTimeRate" label="准时率"></el-table-column>
            </el-table>
          </el-card>
        </el-col>
        <el-col :span="12">
          <el-card>
            <div slot="header">收入分析</div>
            <el-table :data="revenueBreakdown" size="mini" style="width: 100%">
              <el-table-column prop="category" label="收入来源" width="140"></el-table-column>
              <el-table-column prop="revenue" label="收入(万元)" width="120"></el-table-column>
              <el-table-column prop="ratio" label="占比" width="120"></el-table-column>
              <el-table-column prop="growth" label="环比增长"></el-table-column>
            </el-table>
          </el-card>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">区域统计</div>
            <el-table :data="regionStats" style="width: 100%">
              <el-table-column prop="region" label="区域" width="150"></el-table-column>
              <el-table-column prop="orderCount" label="订单数量" width="120"></el-table-column>
              <el-table-column prop="revenue" label="收入(万元)" width="120"></el-table-column>
              <el-table-column prop="avgDeliveryTime" label="平均配送时间(小时)" width="180"></el-table-column>
              <el-table-column prop="satisfaction" label="满意度" width="100">
                <template slot-scope="scope">
                  <el-rate v-model="scope.row.satisfaction" disabled show-score></el-rate>
                </template>
              </el-table-column>
            </el-table>
          </el-card>
        </el-col>
      </el-row>
      <el-row style="margin-top: 20px;">
        <el-col :span="24">
          <el-card>
            <div slot="header">客户贡献排行</div>
            <el-table :data="topCustomers" style="width: 100%">
              <el-table-column prop="rank" label="排名" width="80"></el-table-column>
              <el-table-column prop="customerName" label="客户名称" width="220"></el-table-column>
              <el-table-column prop="orderCount" label="订单数" width="120"></el-table-column>
              <el-table-column prop="revenue" label="收入(万元)" width="140"></el-table-column>
              <el-table-column prop="onTimeRate" label="准时率" width="120"></el-table-column>
              <el-table-column prop="complaintRate" label="异常率"></el-table-column>
            </el-table>
          </el-card>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Performance',
  data() {
    return {
      loading: false,
      dateRange: [],
      reportData: {
        totalOrders: 0,
        completedOrders: 0,
        totalRevenue: 0,
        avgDeliveryTime: 0
      },
      regionStats: [],
      trendData: [],
      revenueBreakdown: [],
      topCustomers: []
    }
  },
  
  mounted() {
    this.loadReportData()
  },
  
  methods: {
    async loadReportData() {
      try {
        this.loading = true
        const source = this.buildSourceData()
        const totalOrders = source.reduce((sum, item) => sum + item.orders, 0)
        const completedOrders = source.reduce((sum, item) => sum + item.completed, 0)
        const totalRevenue = source.reduce((sum, item) => sum + item.revenue, 0)
        const avgDeliveryTime = (source.reduce((sum, item) => sum + item.avgDeliveryTime * item.orders, 0) / totalOrders).toFixed(1)
        this.reportData = {
          totalOrders,
          completedOrders,
          totalRevenue: Number(totalRevenue.toFixed(1)),
          avgDeliveryTime: Number(avgDeliveryTime)
        }
        this.trendData = source.map(item => ({
          period: item.period,
          orders: item.orders,
          completed: item.completed,
          onTimeRate: `${((item.onTimeOrders / item.orders) * 100).toFixed(1)}%`
        }))
        this.regionStats = this.buildRegionStats(source)
        this.revenueBreakdown = this.buildRevenueBreakdown(totalRevenue)
        this.topCustomers = this.buildTopCustomers(totalRevenue)
      } catch (error) {
        this.$message.error('加载报表数据失败')
        this.loadDefaultData()
      } finally {
        this.loading = false
      }
    },
    buildSourceData() {
      const periodList = ['第1周', '第2周', '第3周', '第4周', '第5周', '第6周']
      const days = this.dateRange && this.dateRange.length === 2
        ? Math.max(7, Math.ceil((new Date(this.dateRange[1]).getTime() - new Date(this.dateRange[0]).getTime()) / 86400000) + 1)
        : 30
      const factor = Math.max(1, Math.round(days / 7))
      return periodList.map((period, index) => {
        const orders = 180 + index * 28 + factor * 12
        const completed = Math.round(orders * (0.9 - index * 0.01))
        const onTimeOrders = Math.round(completed * (0.95 - index * 0.008))
        const revenue = 16.5 + index * 2.8 + factor * 1.6
        const avgDeliveryTime = 20.8 + index * 0.9
        return {
          period,
          orders,
          completed,
          onTimeOrders,
          revenue,
          avgDeliveryTime
        }
      })
    },
    loadDefaultRegionStats() {
      this.regionStats = [
        {
          region: '华北地区',
          orderCount: 320,
          revenue: 42.5,
          avgDeliveryTime: 22.3,
          satisfaction: 4.5
        },
        {
          region: '华东地区',
          orderCount: 450,
          revenue: 58.2,
          avgDeliveryTime: 26.1,
          satisfaction: 4.3
        },
        {
          region: '华南地区',
          orderCount: 280,
          revenue: 35.6,
          avgDeliveryTime: 25.8,
          satisfaction: 4.4
        },
        {
          region: '其他地区',
          orderCount: 200,
          revenue: 20.5,
          avgDeliveryTime: 28.2,
          satisfaction: 4.2
        }
      ]
    },
    buildRegionStats(source) {
      const totalOrders = source.reduce((sum, item) => sum + item.orders, 0)
      const totalRevenue = source.reduce((sum, item) => sum + item.revenue, 0)
      const regions = [
        { region: '华北地区', ratio: 0.29, delivery: 21.3, score: 4.6 },
        { region: '华东地区', ratio: 0.33, delivery: 22.8, score: 4.5 },
        { region: '华南地区', ratio: 0.24, delivery: 24.1, score: 4.4 },
        { region: '西南地区', ratio: 0.14, delivery: 25.6, score: 4.3 }
      ]
      return regions.map(item => ({
        region: item.region,
        orderCount: Math.round(totalOrders * item.ratio),
        revenue: Number((totalRevenue * item.ratio).toFixed(1)),
        avgDeliveryTime: item.delivery,
        satisfaction: item.score
      }))
    },
    buildRevenueBreakdown(totalRevenue) {
      return [
        { category: '干线运输', ratio: 0.42, growth: '12.4%' },
        { category: '城配运输', ratio: 0.28, growth: '8.9%' },
        { category: '仓配一体', ratio: 0.17, growth: '10.2%' },
        { category: '增值服务', ratio: 0.13, growth: '6.7%' }
      ].map(item => ({
        category: item.category,
        revenue: Number((totalRevenue * item.ratio).toFixed(1)),
        ratio: `${(item.ratio * 100).toFixed(1)}%`,
        growth: item.growth
      }))
    },
    buildTopCustomers(totalRevenue) {
      const base = [
        { rank: 1, customerName: '京津仓储集团', ratio: 0.14, orders: 186, onTimeRate: '98.2%', complaintRate: '0.6%' },
        { rank: 2, customerName: '华东家电供应链', ratio: 0.11, orders: 165, onTimeRate: '97.4%', complaintRate: '0.8%' },
        { rank: 3, customerName: '南方快消渠道', ratio: 0.09, orders: 139, onTimeRate: '96.9%', complaintRate: '1.1%' },
        { rank: 4, customerName: '西南医药物流', ratio: 0.07, orders: 112, onTimeRate: '96.2%', complaintRate: '1.0%' },
        { rank: 5, customerName: '全国电商云仓', ratio: 0.06, orders: 96, onTimeRate: '95.8%', complaintRate: '1.3%' }
      ]
      return base.map(item => ({
        rank: item.rank,
        customerName: item.customerName,
        orderCount: item.orders,
        revenue: Number((totalRevenue * item.ratio).toFixed(1)),
        onTimeRate: item.onTimeRate,
        complaintRate: item.complaintRate
      }))
    },
    loadDefaultData() {
      this.reportData = {
        totalOrders: 1250,
        completedOrders: 1180,
        totalRevenue: 156.8,
        avgDeliveryTime: 24.5
      }
      this.trendData = [
        { period: '第1周', orders: 182, completed: 170, onTimeRate: '97.1%' },
        { period: '第2周', orders: 210, completed: 195, onTimeRate: '96.8%' },
        { period: '第3周', orders: 238, completed: 220, onTimeRate: '96.2%' },
        { period: '第4周', orders: 260, completed: 243, onTimeRate: '95.9%' }
      ]
      this.revenueBreakdown = this.buildRevenueBreakdown(156.8)
      this.topCustomers = this.buildTopCustomers(156.8)
      this.loadDefaultRegionStats()
    }
  }
}
</script>

<style scoped>
.performance {
  padding: 20px;
}
.stat-card {
  text-align: center;
  padding: 20px;
}
.stat-number {
  font-size: 32px;
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 10px;
}
.stat-label {
  color: #606266;
  font-size: 14px;
}
.chart-container {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.chart-placeholder {
  color: #909399;
  font-size: 16px;
}
</style>
