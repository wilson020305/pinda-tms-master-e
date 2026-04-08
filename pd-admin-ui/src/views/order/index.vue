<template>
  <div class="order-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>订单管理</h2>
      <p>管理运输订单的创建、分配、跟踪和状态变更</p>
    </div>

    <!-- 统计图表区域 -->
    <el-card class="stats-card" shadow="hover">
      <div slot="header" class="stats-header">
        <span>数据统计概览</span>
        <div class="stats-actions">
          <el-button size="small" @click="refreshStats" icon="el-icon-refresh">刷新统计</el-button>
          <el-button size="small" @click="toggleChartView" icon="el-icon-view">
            {{ showCharts ? '隐藏图表' : '显示图表' }}
          </el-button>
        </div>
      </div>

      <!-- 关键指标卡片 -->
      <div class="key-metrics">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="6">
            <div class="metric-card">
              <div class="metric-icon">
                <i class="el-icon-document"></i>
              </div>
              <div class="metric-content">
                <div class="metric-value">{{ stats.totalOrders }}</div>
                <div class="metric-label">总订单数</div>
              </div>
            </div>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <div class="metric-card">
              <div class="metric-icon">
                <i class="el-icon-money"></i>
              </div>
              <div class="metric-content">
                <div class="metric-value">¥{{ stats.totalRevenue.toFixed(2) }}</div>
                <div class="metric-label">总收入</div>
              </div>
            </div>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <div class="metric-card">
              <div class="metric-icon">
                <i class="el-icon-truck"></i>
              </div>
              <div class="metric-content">
                <div class="metric-value">{{ stats.activeOrders }}</div>
                <div class="metric-label">进行中订单</div>
              </div>
            </div>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <div class="metric-card">
              <div class="metric-icon">
                <i class="el-icon-success"></i>
              </div>
              <div class="metric-content">
                <div class="metric-value">{{ stats.completedOrders }}</div>
                <div class="metric-label">已完成订单</div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 图表展示区域 -->
      <div v-show="showCharts" class="charts-container">
        <el-row :gutter="20">
          <!-- 订单状态分布饼图 -->
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">订单状态分布</div>
              <div class="chart-container" ref="statusChart"></div>
            </div>
          </el-col>

          <!-- 订单数量趋势图 -->
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">订单数量趋势</div>
              <div class="chart-container" ref="trendChart"></div>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <!-- 收入统计柱状图 -->
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">月度收入统计</div>
              <div class="chart-container" ref="revenueChart"></div>
            </div>
          </el-col>

          <!-- 地区分布图 -->
          <el-col :xs="24" :lg="12">
            <div class="chart-card">
              <div class="chart-title">订单地区分布</div>
              <div class="chart-container" ref="regionChart"></div>
            </div>
          </el-col>
        </el-row>
      </div>
    </el-card>

    <!-- 搜索和操作区域 -->
    <el-card class="search-card" shadow="hover">
      <div class="search-form">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="6">
            <el-input
              v-model="searchForm.orderNo"
              placeholder="请输入订单号"
              clearable
              prefix-icon="el-icon-search"
              @input="debounceSearch"
            />
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <el-input
              v-model="searchForm.customerName"
              placeholder="请输入客户名称"
              clearable
              prefix-icon="el-icon-user"
              @input="debounceSearch"
            />
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <el-select v-model="searchForm.status" placeholder="订单状态" clearable @change="debounceSearch">
              <el-option label="全部状态" value=""></el-option>
              <el-option label="待确认" value="待确认"></el-option>
              <el-option label="已确认" value="已确认"></el-option>
              <el-option label="已分配" value="已分配"></el-option>
              <el-option label="运输中" value="运输中"></el-option>
              <el-option label="已送达" value="已送达"></el-option>
              <el-option label="已完成" value="已完成"></el-option>
              <el-option label="已取消" value="已取消"></el-option>
            </el-select>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6">
            <el-date-picker
              v-model="searchForm.dateRange"
              type="daterange"
              range-separator="~"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              @change="debounceSearch"
            />
          </el-col>
        </el-row>
                 <div class="search-actions">
           <el-button type="primary" @click="handleSearch" icon="el-icon-search">搜索</el-button>
           <el-button @click="resetSearch" icon="el-icon-refresh">重置</el-button>
           <el-button @click="toggleAdvancedSearch" icon="el-icon-arrow-down">
             {{ showAdvancedSearch ? '收起' : '高级搜索' }}
           </el-button>
          <el-button type="success" @click="showCreateOrderDialog" icon="el-icon-plus" v-has-action="'order.create'">创建订单</el-button>
         </div>

         <!-- 高级搜索区域 -->
         <div v-show="showAdvancedSearch" class="advanced-search">
           <el-divider content-position="left">高级搜索</el-divider>
           <el-form ref="advancedSearchForm" :model="searchForm" label-width="80px">
           <el-row :gutter="20">
             <el-col :xs="24" :sm="12" :md="6">
               <el-form-item label="货物类型">
                 <el-select v-model="searchForm.goodsType" placeholder="货物类型" clearable @change="debounceSearch">
                   <el-option label="普通货物" value="普通货物" />
                   <el-option label="易碎品" value="易碎品" />
                   <el-option label="液体" value="液体" />
                   <el-option label="危险品" value="危险品" />
                   <el-option label="冷藏品" value="冷藏品" />
                 </el-select>
               </el-form-item>
             </el-col>
             <el-col :xs="24" :sm="12" :md="6">
               <el-form-item label="重量范围">
                 <el-input-number
                   v-model="searchForm.minWeight"
                   placeholder="最小重量"
                   :min="0"
                   :precision="1"
                   style="width: 45%"
                   @change="debounceSearch"
                 />
                 <span style="margin: 0 5px">-</span>
                 <el-input-number
                   v-model="searchForm.maxWeight"
                   placeholder="最大重量"
                   :min="0"
                   :precision="1"
                   style="width: 45%"
                   @change="debounceSearch"
                 />
               </el-form-item>
             </el-col>
             <el-col :xs="24" :sm="12" :md="6">
               <el-form-item label="金额范围">
                 <el-input-number
                   v-model="searchForm.minAmount"
                   placeholder="最小金额"
                   :min="0"
                   :precision="2"
                   style="width: 45%"
                   @change="debounceSearch"
                 />
                 <span style="margin: 0 5px">-</span>
                 <el-input-number
                   v-model="searchForm.maxAmount"
                   placeholder="最大金额"
                   :min="0"
                   :precision="2"
                   style="width: 45%"
                   @change="debounceSearch"
                 />
               </el-form-item>
             </el-col>
             <el-col :xs="24" :sm="12" :md="6">
               <el-form-item label="司机姓名">
                 <el-input
                   v-model="searchForm.driverName"
                   placeholder="请输入司机姓名"
                   clearable
                   @input="debounceSearch"
                 />
               </el-form-item>
             </el-col>
           </el-row>
           </el-form>
         </div>
      </div>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card" shadow="hover">
             <div slot="header" class="table-header">
         <span>订单列表</span>
         <div class="table-actions">
           <el-button
             size="small"
             type="warning"
             @click="batchAssignOrders"
             :disabled="selectedOrders.length === 0"
             icon="el-icon-s-operation"
           >
             批量分配 ({{ selectedOrders.length }})
           </el-button>
           <el-button
             size="small"
             type="danger"
             @click="batchDeleteOrders"
             :disabled="selectedOrders.length === 0"
             icon="el-icon-delete"
           >
             批量删除 ({{ selectedOrders.length }})
           </el-button>
           <el-button size="small" @click="exportData" icon="el-icon-download">导出</el-button>
           <el-button size="small" @click="refreshData" icon="el-icon-refresh">刷新</el-button>
         </div>
       </div>

      <!-- 订单数据表格 -->
             <el-table
         v-loading="tableLoading"
         :data="orderList"
         stripe
         border
         highlight-current-row
         @selection-change="handleSelectionChange"
         style="width: 100%"
       >
        <el-table-column type="selection" width="55" />

        <el-table-column prop="orderNo" label="订单号" width="180">
          <template slot-scope="scope">
            <el-link type="primary" @click="viewOrderDetail(scope.row)">
              {{ scope.row.orderNo }}
            </el-link>
          </template>
        </el-table-column>

        <el-table-column prop="customerName" label="客户名称" width="150" />

        <el-table-column prop="pickupAddress" label="取件地址" min-width="200" show-overflow-tooltip />

        <el-table-column prop="deliveryAddress" label="派件地址" min-width="200" show-overflow-tooltip />

        <el-table-column prop="weight" label="重量(kg)" width="100" align="right">
          <template slot-scope="scope">
            {{ scope.row.weight }}kg
          </template>
        </el-table-column>

        <el-table-column prop="volume" label="体积(m³)" width="100" align="right">
          <template slot-scope="scope">
            {{ scope.row.volume }}m³
          </template>
        </el-table-column>

        <el-table-column prop="amount" label="金额(元)" width="120" align="right">
          <template slot-scope="scope">
            <span class="amount-text">¥{{ scope.row.amount.toFixed(2) }}</span>
          </template>
        </el-table-column>

        <el-table-column prop="status" label="状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)" size="medium">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="createTime" label="创建时间" width="180" />

        <el-table-column label="操作" width="200" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="viewOrderDetail(scope.row)">
              查看
            </el-button>
            <el-button
              size="mini"
              type="warning"
              @click="editOrder(scope.row)"
              v-if="scope.row.status === '待确认' || scope.row.status === '已确认'"
            >
              编辑
            </el-button>
                         <el-button
               size="mini"
               type="success"
               @click="assignOrder(scope.row)"
               v-if="scope.row.status === '已确认'"
             >
               分配
             </el-button>
             <el-button
               size="mini"
               type="info"
               @click="viewOrderTracking(scope.row)"
               v-if="scope.row.status === '已分配' || scope.row.status === '运输中'"
             >
               跟踪
             </el-button>
             <el-button
               size="mini"
               type="danger"
               @click="deleteOrder(scope.row)"
               v-if="scope.row.status === '待确认'"
             >
               删除
             </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页组件 -->
      <div class="pagination-container">
        <div class="load-more-info">
          <span>已显示 {{ orderList.length }} / {{ pagination.total }} 条记录</span>
        </div>
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="pagination.currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pagination.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total"
        />
      </div>
    </el-card>

    <!-- 创建订单对话框 -->
    <el-dialog
      title="创建订单"
      :visible.sync="createOrderDialogVisible"
      width="920px"
      :close-on-click-modal="false"
      @close="resetCreateOrderForm"
    >
      <el-form
        ref="createOrderForm"
        :model="createOrderForm"
        :rules="createOrderRules"
        label-width="120px"
        size="medium"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input
                v-model="createOrderForm.customerName"
                placeholder="请输入客户名称"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户电话" prop="customerPhone">
              <el-input
                v-model="createOrderForm.customerPhone"
                placeholder="请输入客户电话"
                clearable
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="预计金额" prop="amount">
              <el-input-number
                v-model="createOrderForm.amount"
                :min="0"
                :precision="2"
                :step="10"
                placeholder="请输入预计金额"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 货物清单（支持多件货物，逐行类型） -->
        <div class="form-section">
          <div class="form-section-title">货物清单</div>
          <div class="cargo-table">
            <div class="cargo-table-header">
              <el-row type="flex" :gutter="12" align="middle">
                <el-col :span="6">名称</el-col>
                <el-col :span="4">类型</el-col>
                <el-col :span="3">数量</el-col>
                <el-col :span="3">重量(kg)</el-col>
                <el-col :span="3">体积(m³)</el-col>
                <el-col :span="5">备注</el-col>
                <el-col :span="2">操作</el-col>
              </el-row>
            </div>
            <div class="cargo-table-row" v-for="(item, idx) in createOrderForm.cargoList" :key="idx">
              <el-row type="flex" :gutter="12" align="middle" style="width: 100%">
                <el-col :span="6">
                  <el-input v-model="item.name" placeholder="货物名称" clearable />
                </el-col>
                <el-col :span="4">
                  <el-select v-model="item.type" placeholder="类型" style="width: 100%">
                    <el-option label="普通货物" value="普通货物" />
                    <el-option label="易碎品" value="易碎品" />
                    <el-option label="液体" value="液体" />
                    <el-option label="危险品" value="危险品" />
                    <el-option label="冷藏品" value="冷藏品" />
                  </el-select>
                </el-col>
                <el-col :span="3">
                  <el-input v-model="item.quantity" placeholder="数量" class="num-input" />
                </el-col>
                <el-col :span="3">
                  <el-input v-model="item.weight" placeholder="重量" class="num-input" />
                </el-col>
                <el-col :span="3">
                  <el-input v-model="item.volume" placeholder="体积" class="num-input" />
                </el-col>
                <el-col :span="5">
                  <el-input v-model="item.remark" placeholder="备注（可选）" clearable />
                </el-col>
                <el-col :span="2" class="cargo-actions-col">
                  <el-button type="text" class="remove-btn" @click="removeCargo(idx)" v-if="createOrderForm.cargoList.length > 1">移除</el-button>
                </el-col>
              </el-row>
            </div>
            <div style="padding: 10px 12px">
              <el-button type="primary" icon="el-icon-plus" size="mini" @click="addCargo">添加货物</el-button>
            </div>
            <div class="cargo-summary">
              合计：数量 {{ cargoSummary.totalQuantity }} 件，重量 {{ cargoSummary.totalWeight }} kg，体积 {{ cargoSummary.totalVolume }} m³
            </div>
          </div>
        </div>



        <el-form-item label="取件地址" prop="pickupAddress">
          <el-input
            v-model="createOrderForm.pickupAddress"
            placeholder="请输入详细的取件地址"
            clearable
            type="textarea"
            :rows="2"
          />
        </el-form-item>

        <el-form-item label="派件地址" prop="deliveryAddress">
          <el-input
            v-model="createOrderForm.deliveryAddress"
            placeholder="请输入详细的派件地址"
            clearable
            type="textarea"
            :rows="2"
          />
        </el-form-item>

        <el-form-item label="备注信息" prop="remark">
          <el-input
            v-model="createOrderForm.remark"
            placeholder="请输入备注信息（可选）"
            clearable
            type="textarea"
            :rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="createOrderDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitCreateOrder" :loading="submitLoading">
          确认创建
        </el-button>
      </div>
    </el-dialog>

    <!-- 编辑订单对话框 -->
    <el-dialog
      title="编辑订单"
      :visible.sync="editOrderDialogVisible"
      width="800px"
      :close-on-click-modal="false"
      @close="resetEditOrderForm"
    >
      <el-form
        ref="editOrderForm"
        :model="editOrderForm"
        :rules="editOrderRules"
        label-width="120px"
        size="medium"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="订单号" prop="orderNo">
              <el-input
                v-model="editOrderForm.orderNo"
                disabled
                style="background-color: #f5f7fa"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单状态" prop="status">
              <el-select v-model="editOrderForm.status" placeholder="请选择订单状态" style="width: 100%">
                <el-option label="待确认" value="待确认" />
                <el-option label="已确认" value="已确认" />
                <el-option label="已分配" value="已分配" />
                <el-option label="运输中" value="运输中" />
                <el-option label="已送达" value="已送达" />
                <el-option label="已完成" value="已完成" />
                <el-option label="已取消" value="已取消" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input
                v-model="editOrderForm.customerName"
                placeholder="请输入客户名称"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户电话" prop="customerPhone">
              <el-input
                v-model="editOrderForm.customerPhone"
                placeholder="请输入客户电话"
                clearable
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="货物类型" prop="goodsType">
              <el-select v-model="editOrderForm.goodsType" placeholder="请选择货物类型" style="width: 100%">
                <el-option label="普通货物" value="普通货物" />
                <el-option label="易碎品" value="易碎品" />
                <el-option label="液体" value="液体" />
                <el-option label="危险品" value="危险品" />
                <el-option label="冷藏品" value="冷藏品" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预计金额" prop="amount">
              <el-input-number
                v-model="editOrderForm.amount"
                :min="0"
                :precision="2"
                :step="10"
                placeholder="请输入预计金额"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="重量(kg)" prop="weight">
              <el-input-number
                v-model="editOrderForm.weight"
                :min="0"
                :precision="1"
                :step="0.5"
                placeholder="请输入重量"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="体积(m³)" prop="volume">
              <el-input-number
                v-model="editOrderForm.volume"
                :min="0"
                :precision="2"
                :step="0.1"
                placeholder="请输入体积"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="取件地址" prop="pickupAddress">
          <el-input
            v-model="editOrderForm.pickupAddress"
            placeholder="请输入详细的取件地址"
            clearable
            type="textarea"
            :rows="2"
          />
        </el-form-item>

        <el-form-item label="派件地址" prop="deliveryAddress">
          <el-input
            v-model="editOrderForm.deliveryAddress"
            placeholder="请输入详细的派件地址"
            clearable
            type="textarea"
            :rows="2"
          />
        </el-form-item>

        <el-form-item label="备注信息" prop="remark">
          <el-input
            v-model="editOrderForm.remark"
            placeholder="请输入备注信息（可选）"
            clearable
            type="textarea"
            :rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="editOrderDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitEditOrder" :loading="editSubmitLoading">
          确认修改
        </el-button>
      </div>
    </el-dialog>

    <!-- 订单详情对话框 -->
    <el-dialog
      title="订单详情"
      :visible.sync="orderDetailDialogVisible"
      width="900px"
      :close-on-click-modal="false"
    >
      <div class="order-detail">
        <!-- 基本信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="detail-header">
            <span>基本信息</span>
            <el-tag :type="getStatusType(currentOrder.status)" size="medium">
              {{ currentOrder.status }}
            </el-tag>
          </div>
          <el-descriptions :column="3" border>
            <el-descriptions-item label="订单号">
              <el-tag type="primary" size="medium">{{ currentOrder.orderNo }}</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="客户名称">{{ currentOrder.customerName }}</el-descriptions-item>
            <el-descriptions-item label="客户电话">{{ currentOrder.customerPhone }}</el-descriptions-item>
            <el-descriptions-item label="创建时间">{{ currentOrder.createTime }}</el-descriptions-item>
            <el-descriptions-item label="重量">{{ currentOrder.weight }}kg</el-descriptions-item>
            <el-descriptions-item label="体积">{{ currentOrder.volume }}m³</el-descriptions-item>
          </el-descriptions>
        </el-card>

        <!-- 地址信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="detail-header">
            <span>地址信息</span>
          </div>
          <el-row :gutter="20">
            <el-col :span="12">
              <div class="address-item">
                <div class="address-label">
                  <i class="el-icon-location"></i>
                  取件地址
                </div>
                <div class="address-content">{{ currentOrder.pickupAddress }}</div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="address-item">
                <div class="address-label">
                  <i class="el-icon-location-outline"></i>
                  派件地址
                </div>
                <div class="address-content">{{ currentOrder.deliveryAddress }}</div>
              </div>
            </el-col>
          </el-row>
        </el-card>

        <!-- 费用信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="detail-header">
            <span>费用信息</span>
          </div>
          <div class="fee-info">
            <div class="fee-item">
              <span class="fee-label">预计金额：</span>
              <span class="fee-amount">¥{{ currentOrder.amount ? currentOrder.amount.toFixed(2) : '0.00' }}</span>
            </div>
          </div>
        </el-card>

        <!-- 货物信息 -->
        <el-card class="detail-card" shadow="never">
          <div slot="header" class="detail-header">
            <span>货物信息</span>
          </div>
          <el-descriptions :column="2" border>
            <el-descriptions-item label="货物类型">{{ currentOrder.cargoType || '未填写' }}</el-descriptions-item>
            <el-descriptions-item label="货物名称">{{ currentOrder.cargoDescription || '未填写' }}</el-descriptions-item>
            <el-descriptions-item label="重量">{{ formatWeight(currentOrder.weight) }}</el-descriptions-item>
            <el-descriptions-item label="体积">{{ formatVolume(currentOrder.volume) }}</el-descriptions-item>
            <el-descriptions-item label="数量">{{ currentOrder.quantity || 0 }} 件</el-descriptions-item>
            <el-descriptions-item label="特殊要求">{{ currentOrder.specialRequirements || '无特殊要求' }}</el-descriptions-item>
          </el-descriptions>
          <!-- 调试信息 - 已注释
          <div style="margin-top: 10px; padding: 10px; background-color: #f0f0f0; border-radius: 4px;">
            <div style="font-size: 12px; color: #666;">
              <strong>调试信息:</strong><br>
              cargoType: "{{ currentOrder.cargoType }}"<br>
              cargoDescription: "{{ currentOrder.cargoDescription }}"<br>
              weight: {{ currentOrder.weight }}<br>
              volume: {{ currentOrder.volume }}<br>
              quantity: {{ currentOrder.quantity }}<br>
              specialRequirements: "{{ currentOrder.specialRequirements }}"<br>
              <hr style="margin: 5px 0;">
              <strong>完整订单数据:</strong><br>
              <pre style="white-space: pre-wrap; font-size: 10px; max-height: 200px; overflow-y: auto;">{{ JSON.stringify(currentOrder, null, 2) }}</pre>
            </div>
          </div>
          -->
        </el-card>
      </div>

      <div slot="footer" class="dialog-footer">
        <el-button @click="orderDetailDialogVisible = false">关闭</el-button>
        <el-button
          type="primary"
          @click="editOrder(currentOrder)"
          v-if="currentOrder.status === '待确认' || currentOrder.status === '已确认'"
        >
          编辑订单
        </el-button>
      </div>
    </el-dialog>

    <!-- 分配订单对话框 -->
    <el-dialog
      title="分配订单"
      :visible.sync="assignOrderDialogVisible"
      width="800px"
      :close-on-click-modal="false"
      @close="resetAssignOrderForm"
    >
      <div class="assign-order-info">
        <el-alert
          :title="`订单 ${assignOrderForm.orderNo} 分配信息`"
          type="info"
          :closable="false"
          show-icon
        />
      </div>

      <el-form
        ref="assignOrderForm"
        :model="assignOrderForm"
        :rules="assignOrderRules"
        label-width="120px"
        size="medium"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="订单号" prop="orderNo">
              <el-input
                v-model="assignOrderForm.orderNo"
                disabled
                style="background-color: #f5f7fa"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input
                v-model="assignOrderForm.customerName"
                disabled
                style="background-color: #f5f7fa"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="司机姓名" prop="driverName">
              <el-input
                v-model="assignOrderForm.driverName"
                placeholder="请输入司机姓名"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="司机电话" prop="driverPhone">
              <el-input
                v-model="assignOrderForm.driverPhone"
                placeholder="请输入司机电话"
                clearable
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="车牌号码" prop="vehicleNumber">
              <el-input
                v-model="assignOrderForm.vehicleNumber"
                placeholder="请输入车牌号码"
                clearable
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="车辆类型" prop="vehicleType">
              <el-select v-model="assignOrderForm.vehicleType" placeholder="请选择车辆类型" style="width: 100%">
                <el-option label="厢式货车" value="厢式货车" />
                <el-option label="平板车" value="平板车" />
                <el-option label="冷藏车" value="冷藏车" />
                <el-option label="危险品车" value="危险品车" />
                <el-option label="普通货车" value="普通货车" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="预计取件时间" prop="estimatedPickupTime">
              <el-date-picker
                v-model="assignOrderForm.estimatedPickupTime"
                type="datetime"
                placeholder="选择预计取件时间"
                format="yyyy-MM-dd HH:mm"
                value-format="yyyy-MM-dd HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预计送达时间" prop="estimatedDeliveryTime">
              <el-date-picker
                v-model="assignOrderForm.estimatedDeliveryTime"
                type="datetime"
                placeholder="选择预计送达时间"
                format="yyyy-MM-dd HH:mm"
                value-format="yyyy-MM-dd HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="备注信息" prop="assignRemark">
          <el-input
            v-model="assignOrderForm.assignRemark"
            placeholder="请输入分配备注信息（可选）"
            clearable
            type="textarea"
            :rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="assignOrderDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitAssignOrder" :loading="assignSubmitLoading">
          确认分配
        </el-button>
      </div>
    </el-dialog>

    <!-- 订单跟踪对话框 -->
    <el-dialog
      title="订单跟踪"
      :visible.sync="orderTrackingDialogVisible"
      width="900px"
      :close-on-click-modal="false"
    >
      <div class="order-tracking">
        <!-- 订单基本信息 -->
        <el-card class="tracking-card" shadow="never">
          <div slot="header" class="tracking-header">
            <span>订单信息</span>
            <el-tag :type="getStatusType(currentTrackingOrder.status)" size="medium">
              {{ currentTrackingOrder.status }}
            </el-tag>
          </div>
          <el-descriptions :column="3" border>
            <el-descriptions-item label="订单号">
              <el-tag type="primary" size="medium">{{ currentTrackingOrder.orderNo }}</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="客户名称">{{ currentTrackingOrder.customerName }}</el-descriptions-item>
            <el-descriptions-item label="司机姓名">{{ currentTrackingOrder.driverName || '未分配' }}</el-descriptions-item>
            <el-descriptions-item label="车牌号码">{{ currentTrackingOrder.vehicleNumber || '未分配' }}</el-descriptions-item>
            <el-descriptions-item label="预计取件">{{ currentTrackingOrder.estimatedPickupTime || '未设置' }}</el-descriptions-item>
            <el-descriptions-item label="预计送达">{{ currentTrackingOrder.estimatedDeliveryTime || '未设置' }}</el-descriptions-item>
          </el-descriptions>
        </el-card>

        <!-- 跟踪记录 -->
        <el-card class="tracking-card" shadow="never">
          <div slot="header" class="tracking-header">
            <span>跟踪记录</span>
            <el-button size="small" type="primary" @click="showAddTrackingDialog">
              添加跟踪记录
            </el-button>
          </div>

          <el-timeline>
            <el-timeline-item
              v-for="(tracking, index) in trackingRecords"
              :key="index"
              :timestamp="tracking.timestamp"
              :type="getTrackingType(tracking.status)"
              :color="getTrackingColor(tracking.status)"
            >
              <el-card class="tracking-item-card">
                <div class="tracking-item-header">
                  <span class="tracking-status">{{ tracking.status }}</span>
                  <span class="tracking-location">{{ tracking.location }}</span>
                </div>
                <div class="tracking-description">{{ tracking.description }}</div>
                <div class="tracking-operator">操作人：{{ tracking.operator }}</div>
              </el-card>
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </div>

      <div slot="footer" class="dialog-footer">
        <el-button @click="orderTrackingDialogVisible = false">关闭</el-button>
        <el-button
          type="primary"
          @click="assignOrder(currentTrackingOrder)"
          v-if="currentTrackingOrder.status === '已确认'"
        >
          分配订单
        </el-button>
      </div>
    </el-dialog>

    <!-- 添加跟踪记录对话框 -->
    <el-dialog
      title="添加跟踪记录"
      :visible.sync="addTrackingDialogVisible"
      width="600px"
      :close-on-click-modal="false"
      @close="resetTrackingForm"
    >
      <el-form
        ref="trackingForm"
        :model="trackingForm"
        :rules="trackingRules"
        label-width="100px"
        size="medium"
      >
        <el-form-item label="跟踪状态" prop="status">
          <el-select v-model="trackingForm.status" placeholder="请选择跟踪状态" style="width: 100%">
            <el-option label="已取件" value="已取件" />
            <el-option label="运输中" value="运输中" />
            <el-option label="已送达" value="已送达" />
            <el-option label="已完成" value="已完成" />
            <el-option label="异常情况" value="异常情况" />
          </el-select>
        </el-form-item>

        <el-form-item label="当前位置" prop="location">
          <el-input
            v-model="trackingForm.location"
            placeholder="请输入当前位置"
            clearable
          />
        </el-form-item>

        <el-form-item label="跟踪描述" prop="description">
          <el-input
            v-model="trackingForm.description"
            placeholder="请输入详细的跟踪描述"
            clearable
            type="textarea"
            :rows="3"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="操作人" prop="operator">
          <el-input
            v-model="trackingForm.operator"
            placeholder="请输入操作人姓名"
            clearable
          />
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="addTrackingDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitTrackingRecord" :loading="trackingSubmitLoading">
          确认添加
        </el-button>
             </div>
     </el-dialog>

     <!-- 批量分配对话框 -->
     <el-dialog
       title="批量分配订单"
       :visible.sync="batchAssignDialogVisible"
       width="800px"
       :close-on-click-modal="false"
       @close="resetBatchAssignForm"
     >
       <div class="batch-assign-info">
         <el-alert
           :title="`已选择 ${selectedOrders.length} 个订单进行批量分配`"
           type="info"
           :closable="false"
           show-icon
         />
         <div class="selected-orders">
           <el-tag
             v-for="order in selectedOrders"
             :key="order.id"
             closable
             @close="removeSelectedOrder(order)"
             style="margin: 5px"
           >
             {{ order.orderNo }}
           </el-tag>
         </div>
       </div>

       <el-form
         ref="batchAssignForm"
         :model="batchAssignForm"
         :rules="batchAssignRules"
         label-width="120px"
         size="medium"
       >
         <el-row :gutter="20">
           <el-col :span="12">
             <el-form-item label="司机姓名" prop="driverName">
               <el-input
                 v-model="batchAssignForm.driverName"
                 placeholder="请输入司机姓名"
                 clearable
               />
             </el-form-item>
           </el-col>
           <el-col :span="12">
             <el-form-item label="司机电话" prop="driverPhone">
               <el-input
                 v-model="batchAssignForm.driverPhone"
                 placeholder="请输入司机电话"
                 clearable
               />
             </el-form-item>
           </el-col>
         </el-row>

         <el-row :gutter="20">
           <el-col :span="12">
             <el-form-item label="车牌号码" prop="vehicleNumber">
               <el-input
                 v-model="batchAssignForm.vehicleNumber"
                 placeholder="请输入车牌号码"
                 clearable
               />
             </el-form-item>
           </el-col>
           <el-col :span="12">
             <el-form-item label="车辆类型" prop="vehicleType">
               <el-select v-model="batchAssignForm.vehicleType" placeholder="请选择车辆类型" style="width: 100%">
                 <el-option label="厢式货车" value="厢式货车" />
                 <el-option label="平板车" value="平板车" />
                 <el-option label="冷藏车" value="冷藏车" />
                 <el-option label="危险品车" value="危险品车" />
                 <el-option label="普通货车" value="普通货车" />
               </el-select>
             </el-form-item>
           </el-col>
         </el-row>

         <el-row :gutter="20">
           <el-col :span="12">
             <el-form-item label="预计取件时间" prop="estimatedPickupTime">
               <el-date-picker
                 v-model="batchAssignForm.estimatedPickupTime"
                 type="datetime"
                 placeholder="选择预计取件时间"
                 format="yyyy-MM-dd HH:mm"
                 value-format="yyyy-MM-dd HH:mm:ss"
                 style="width: 100%"
               />
             </el-form-item>
           </el-col>
           <el-col :span="12">
             <el-form-item label="预计送达时间" prop="estimatedDeliveryTime">
               <el-date-picker
                 v-model="batchAssignForm.estimatedDeliveryTime"
                 type="datetime"
                 placeholder="选择预计送达时间"
                 format="yyyy-MM-dd HH:mm"
                 value-format="yyyy-MM-dd HH:mm:ss"
                 style="width: 100%"
               />
             </el-form-item>
           </el-col>
         </el-row>

         <el-form-item label="备注信息" prop="assignRemark">
           <el-input
             v-model="batchAssignForm.assignRemark"
             placeholder="请输入分配备注信息（可选）"
             clearable
             type="textarea"
             :rows="3"
             maxlength="200"
             show-word-limit
           />
         </el-form-item>
       </el-form>

       <div slot="footer" class="dialog-footer">
         <el-button @click="batchAssignDialogVisible = false">取消</el-button>
         <el-button type="primary" @click="submitBatchAssign" :loading="batchAssignSubmitLoading">
           确认批量分配
         </el-button>
       </div>
     </el-dialog>
   </div>
</template>

<script>
import { getOrderList, createOrder, deleteOrder, updateOrder, updateOrderStatus, getOrderStatistics } from '@/api/order'
import { filterListByRole } from '@/utils/dataGuard'
export default {
  name: 'OrderManagement',
  data() {
    return {
      // 搜索表单
      searchForm: {
        orderNo: '',
        customerName: '',
        status: '',
        dateRange: [],
        goodsType: '',
        minWeight: null,
        maxWeight: null,
        minAmount: null,
        maxAmount: null,
        driverName: ''
      },

      // 统计相关数据
      stats: {
        totalOrders: 0,
        totalRevenue: 0,
        activeOrders: 0,
        completedOrders: 0
      },
      showCharts: false,
      chartsInitialized: false,

      // 搜索防抖定时器
      searchTimer: null,

      // 懒加载相关
      loadingMore: false,
      displayedOrders: [],
      currentDisplayCount: 20,

      // 自动刷新定时器
      autoRefreshTimer: null,

      // 分页信息
      pagination: {
        currentPage: 1,
        pageSize: 20,
        total: 0
      },

      // 表格加载状态
      tableLoading: false,

      // 创建订单对话框
      createOrderDialogVisible: false,
      submitLoading: false,

      // 编辑订单对话框
      editOrderDialogVisible: false,
      editSubmitLoading: false,

      // 订单详情对话框
      orderDetailDialogVisible: false,
      currentOrder: {},

      // 分配订单对话框
      assignOrderDialogVisible: false,
      assignSubmitLoading: false,

      // 订单跟踪对话框
      orderTrackingDialogVisible: false,
      currentTrackingOrder: {},

      // 添加跟踪记录对话框
      addTrackingDialogVisible: false,
      trackingSubmitLoading: false,

      // 批量操作相关
      selectedOrders: [],
      showAdvancedSearch: false,
      batchAssignDialogVisible: false,
      batchAssignSubmitLoading: false,

      // 创建订单表单
      createOrderForm: {
        customerName: '',
        customerPhone: '',
        amount: 0,
        pickupAddress: '',
        deliveryAddress: '',
        remark: '',
        cargoList: [ { name: '', type: '普通货物', quantity: 1, weight: 0, volume: 0, remark: '' } ]
      },

      // 编辑订单表单
      editOrderForm: {
        orderNo: '',
        customerName: '',
        customerPhone: '',
        amount: 0,
        pickupAddress: '',
        deliveryAddress: '',
        remark: '',
        status: ''
      },

      // 创建订单验证规则
      createOrderRules: {
        customerName: [
          { required: true, message: '请输入客户名称', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        customerPhone: [
          { required: true, message: '请输入客户电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ],
        amount: [
          { required: true, message: '请输入预计金额', trigger: 'blur' },
          { type: 'number', min: 0, message: '金额必须大于0', trigger: 'blur' }
        ],
        pickupAddress: [
          { required: true, message: '请输入取件地址', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ],
        deliveryAddress: [
          { required: true, message: '请输入派件地址', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ]
      },

      // 编辑订单验证规则
      editOrderRules: {
        customerName: [
          { required: true, message: '请输入客户名称', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        customerPhone: [
          { required: true, message: '请输入客户电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ],
        goodsType: [
          { required: true, message: '请选择货物类型', trigger: 'change' }
        ],
        amount: [
          { required: true, message: '请输入预计金额', trigger: 'blur' },
          { type: 'number', min: 0, message: '金额必须大于0', trigger: 'blur' }
        ],
        weight: [
          { required: true, message: '请输入重量', trigger: 'blur' },
          { type: 'number', min: 0, message: '重量必须大于0', trigger: 'blur' }
        ],
        volume: [
          { required: true, message: '请输入体积', trigger: 'blur' },
          { type: 'number', min: 0, message: '体积必须大于0', trigger: 'blur' }
        ],
        pickupAddress: [
          { required: true, message: '请输入取件地址', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ],
        deliveryAddress: [
          { required: true, message: '请输入派件地址', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择订单状态', trigger: 'change' }
        ]
      },

      // 分配订单表单
      assignOrderForm: {
        orderNo: '',
        customerName: '',
        driverName: '',
        driverPhone: '',
        vehicleNumber: '',
        vehicleType: '',
        estimatedPickupTime: '',
        estimatedDeliveryTime: '',
        assignRemark: ''
      },

      // 分配订单验证规则
      assignOrderRules: {
        driverName: [
          { required: true, message: '请输入司机姓名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        driverPhone: [
          { required: true, message: '请输入司机电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ],
        vehicleNumber: [
          { required: true, message: '请输入车牌号码', trigger: 'blur' },
          { min: 5, max: 10, message: '长度在 5 到 10 个字符', trigger: 'blur' }
        ],
        vehicleType: [
          { required: true, message: '请选择车辆类型', trigger: 'change' }
        ],
        estimatedPickupTime: [
          { required: true, message: '请选择预计取件时间', trigger: 'change' }
        ],
        estimatedDeliveryTime: [
          { required: true, message: '请选择预计送达时间', trigger: 'change' }
        ]
      },

      // 跟踪记录表单
      trackingForm: {
        status: '',
        location: '',
        description: '',
        operator: ''
      },

      // 跟踪记录验证规则
      trackingRules: {
        status: [
          { required: true, message: '请选择跟踪状态', trigger: 'change' }
        ],
        location: [
          { required: true, message: '请输入当前位置', trigger: 'blur' },
          { min: 5, max: 100, message: '长度在 5 到 100 个字符', trigger: 'blur' }
        ],
        description: [
          { required: true, message: '请输入跟踪描述', trigger: 'blur' },
          { min: 10, max: 200, message: '长度在 10 到 200 个字符', trigger: 'blur' }
        ],
        operator: [
          { required: true, message: '请输入操作人姓名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ]
      },

      // 跟踪记录数据
      trackingRecords: [
        {
          status: '已取件',
          location: '北京市朝阳区建国门外大街1号',
          description: '司机已到达取件地点，货物已装车完成，准备开始运输',
          operator: '张三',
          timestamp: '2025-01-14 10:30:00'
        },
        {
          status: '运输中',
          location: '北京市朝阳区建国门外大街1号',
          description: '货物已装车，车辆已出发，预计2小时后到达目的地',
          operator: '李四',
          timestamp: '2025-01-14 11:00:00'
        }
      ],

      // 批量分配表单
      batchAssignForm: {
        driverName: '',
        driverPhone: '',
        vehicleNumber: '',
        vehicleType: '',
        estimatedPickupTime: '',
        estimatedDeliveryTime: '',
        assignRemark: ''
      },

      // 批量分配验证规则
      batchAssignRules: {
        driverName: [
          { required: true, message: '请输入司机姓名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        driverPhone: [
          { required: true, message: '请输入司机电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
        ],
        vehicleNumber: [
          { required: true, message: '请输入车牌号码', trigger: 'blur' },
           { min: 5, max: 10, message: '长度在 5 到 10 个字符', trigger: 'blur' }
        ],
        vehicleType: [
          { required: true, message: '请选择车辆类型', trigger: 'change' }
        ],
        estimatedPickupTime: [
          { required: true, message: '请选择预计取件时间', trigger: 'change' }
        ],
        estimatedDeliveryTime: [
          { required: true, message: '请选择预计送达时间', trigger: 'change' }
        ]
      },

      // 订单列表数据（由接口填充）
      orderList: [],

    }
  },
  computed: {
    // 货物合计
    cargoSummary() {
      const list = (this.createOrderForm && this.createOrderForm.cargoList) || []
      const totalQuantity = list.reduce((s, c) => s + (Number(c.quantity) || 0), 0)
      const totalWeight = list.reduce((s, c) => s + (Number(c.weight) || 0), 0)
      const totalVolume = list.reduce((s, c) => s + (Number(c.volume) || 0), 0)
      return {
        totalQuantity,
        totalWeight: Number(totalWeight.toFixed(1)),
        totalVolume: Number(totalVolume.toFixed(3))
      }
    }
  },
  mounted() {
    // 首次加载订单列表与统计
    this.loadOrderList(true)
    this.loadStatistics()

    // 延迟初始化图表，避免DOM未渲染完成
    this.$nextTick(() => {
      this.initCharts()
    })

    // 监听订单列表刷新事件
    this.$bus && this.$bus.$on('refreshOrderList', this.handleRefreshOrderList)

    // 启动自动刷新（每30秒刷新一次统计数据）
    this.startAutoRefresh()

    // 添加页面可见性检测
    document.addEventListener('visibilitychange', this.handleVisibilityChange)
  },

  beforeDestroy() {
    // 清理定时器
    if (this.autoRefreshTimer) {
      clearInterval(this.autoRefreshTimer)
      this.autoRefreshTimer = null
    }
    if (this.searchTimer) {
      clearTimeout(this.searchTimer)
      this.searchTimer = null
    }

    // 移除事件监听器
    this.$bus && this.$bus.$off('refreshOrderList', this.handleRefreshOrderList)
    document.removeEventListener('visibilitychange', this.handleVisibilityChange)
  },
  methods: {
    // 格式化重量
    formatWeight(weight) {
      if (!weight || weight === 0) return '未填写'
      return `${weight} kg`
    },
    
    // 格式化体积
    formatVolume(volume) {
      if (!volume || volume === 0) return '未填写'
      return `${volume} m³`
    },
    
    // 处理订单列表刷新事件
    handleRefreshOrderList() {
      this.loadOrderList()
      this.loadStatistics()
      this.$message.success('订单列表已刷新')
    },

    // 加载订单列表（真实API）
    async loadOrderList(resetPage = false) {
      if (resetPage) {
        this.pagination.currentPage = 1
      }
      try {
        this.tableLoading = true
        const body = this.buildQueryBody()
        const res = await getOrderList(body)
        if (res && res.code === 200 && res.data) {
          const records = Array.isArray(res.data.records) ? res.data.records : []
          // 将后端字段映射为前端展示字段
          const mapped = records.map(r => ({
            id: r.id,
            orderNo: r.orderNo,
            customerName: r.senderName || r.receiverName || '-',
            customerPhone: r.senderPhone || r.receiverPhone || '-',
            pickupAddress: r.senderAddress || '-',
            deliveryAddress: r.receiverAddress || '-',
            weight: Number(r.weight ?? 0),
            volume: Number(r.volume ?? 0),
            amount: Number(r.amount ?? 0),
            statusCode: Number(r.status),
            status: this.mapCodeToStatus(r.status),
            createTime: r.createTime,
            driverName: r.driverName,
            vehicleNumber: r.vehicleNumber,
            ownerId: r.createUser || r.create_user || r.userId || r.memberId || r.ownerId
          }))
          this.orderList = filterListByRole(mapped, { ownerKeys: ['ownerId', 'createUser', 'create_user', 'userId', 'memberId'] })
          this.pagination.total = Number(res.data.total || 0)
        } else {
          this.$message.error(res?.message || '加载订单列表失败')
          this.orderList = []

          this.pagination.total = 0
        }
      } catch (e) {
        console.error('加载订单列表失败:', e)
        this.$message.error('加载订单列表失败：' + (e.message || '网络错误'))
        this.orderList = []
        this.pagination.total = 0
      } finally {
        this.tableLoading = false
      }
    },

    // 启动自动刷新
    startAutoRefresh() {
      this.autoRefreshTimer = setInterval(() => {
        // 只在页面可见时更新统计数据
        if (!document.hidden) {
          this.updateStats()
        }
      }, 30000) // 30秒刷新一次
    },

    // 处理页面可见性变化
    handleVisibilityChange() {
      if (document.hidden) {
        // 页面不可见时，可以暂停一些操作
        console.log('页面不可见，暂停自动刷新')
      } else {
        // 页面可见时，恢复操作
        console.log('页面可见，恢复自动刷新')
        // 立即更新一次统计数据
        this.updateStats()
      }
    },

    // 加载统计数据（真实API，若无则降级本地统计）
    async loadStatistics() {
      try {
        const res = await getOrderStatistics()
        if (res && res.code === 200 && res.data) {
          // 期望后端返回包含以下字段；如不包含则按需映射
          this.stats.totalOrders = Number(res.data.totalOrders || 0)
          this.stats.totalRevenue = Number(res.data.totalRevenue || 0)
          this.stats.activeOrders = Number(res.data.activeOrders || 0)
          this.stats.completedOrders = Number(res.data.completedOrders || 0)
          return
        }
      } catch (e) {
        console.warn('获取统计失败，降级到前端计算:', e)
      }
      // 降级：根据当前列表粗略统计
      this.stats.totalOrders = this.orderList.length
      this.stats.totalRevenue = this.orderList.reduce((sum, item) => sum + (Number(item.amount) || 0), 0)
      this.stats.activeOrders = this.orderList.filter(item => ['已分配', '运输中'].includes(item.status)).length
      this.stats.completedOrders = this.orderList.filter(item => ['已送达', '已完成'].includes(item.status)).length
    },

    // 刷新统计数据
    async refreshStats() {
      await this.loadStatistics()
      this.$message.success('统计数据已刷新')
    },

    // 切换图表显示
    toggleChartView() {
      this.showCharts = !this.showCharts
      if (this.showCharts && !this.chartsInitialized) {
        this.$nextTick(() => {
          this.initCharts()
        })
      }
    },

    // 初始化图表
    initCharts() {
      if (this.chartsInitialized) return

      try {
        this.initStatusChart()
        this.initTrendChart()
        this.initRevenueChart()
        this.initRegionChart()
        this.chartsInitialized = true
      } catch (error) {
        console.error('图表初始化失败:', error)
        this.$message.warning('图表初始化失败，请刷新页面重试')
      }
    },

    // 初始化订单状态分布饼图
    initStatusChart() {
      const chartContainer = this.$refs.statusChart
      if (!chartContainer) return

      // 统计各状态订单数量
      const statusCount = {}
      this.orderList.forEach(item => {
        statusCount[item.status] = (statusCount[item.status] || 0) + 1
      })

      const chartData = Object.entries(statusCount).map(([status, count]) => ({
        name: status,
        value: count
      }))

      // 使用简单的HTML/CSS创建饼图（避免引入额外依赖）
      this.createSimplePieChart(chartContainer, chartData, '订单状态分布')
    },

    // 初始化订单数量趋势图
    initTrendChart() {
      const chartContainer = this.$refs.trendChart
      if (!chartContainer) return

      // 按日期统计订单数量
      const dateCount = {}
      this.orderList.forEach(item => {
        const date = item.createTime.split(' ')[0]
        dateCount[date] = (dateCount[date] || 0) + 1
      })

      const chartData = Object.entries(dateCount).map(([date, count]) => ({
        date,
        count
      }))

      this.createSimpleLineChart(chartContainer, chartData, '订单数量趋势')
    },

    // 初始化收入统计柱状图
    initRevenueChart() {
      const chartContainer = this.$refs.revenueChart
      if (!chartContainer) return

      // 按月份统计收入
      const monthRevenue = {}
      this.orderList.forEach(item => {
        const month = item.createTime.substring(0, 7) // 获取年月
        monthRevenue[month] = (monthRevenue[month] || 0) + item.amount
      })

      const chartData = Object.entries(monthRevenue).map(([month, revenue]) => ({
        month,
        revenue
      }))

      this.createSimpleBarChart(chartContainer, chartData, '月度收入统计')
    },

    // 初始化地区分布图
    initRegionChart() {
      const chartContainer = this.$refs.regionChart
      if (!chartContainer) return

      // 按取件地址地区统计
      const regionCount = {}
      this.orderList.forEach(item => {
        const region = this.extractRegion(item.pickupAddress)
        regionCount[region] = (regionCount[region] || 0) + 1
      })

      const chartData = Object.entries(regionCount).map(([region, count]) => ({
        region,
        count
      }))

      this.createSimpleRegionChart(chartContainer, chartData, '订单地区分布')
    },

    // 提取地区信息
    extractRegion(address) {
      // 简单的地区提取逻辑
      if (address.includes('北京')) return '北京'
      if (address.includes('上海')) return '上海'
      if (address.includes('广州')) return '广州'
      if (address.includes('深圳')) return '深圳'
      if (address.includes('杭州')) return '杭州'
      if (address.includes('南京')) return '南京'
      if (address.includes('成都')) return '成都'
      if (address.includes('重庆')) return '重庆'
      if (address.includes('武汉')) return '武汉'
      if (address.includes('长沙')) return '长沙'
      return '其他'
    },

    // 创建简单饼图
    createSimplePieChart(container, data, title) {
      const total = data.reduce((sum, item) => sum + item.value, 0)
      let currentAngle = 0

      const chartHtml = `
        <div class="simple-chart">
          <div class="chart-title">${title}</div>
          <div class="pie-chart">
            ${data.map(item => {
              const angle = (item.value / total * 360)
              const startAngle = currentAngle
              currentAngle += angle

              return `
                <div class="pie-segment" style="
                  transform: rotate(${startAngle}deg);
                  background: conic-gradient(
                    ${this.getRandomColor()} 0deg ${angle}deg,
                    transparent ${angle}deg
                  );
                "></div>
              `
            }).join('')}
          </div>
          <div class="chart-legend">
            ${data.map(item => {
              const percentage = (item.value / total * 100).toFixed(1)
              return `
                <div class="legend-item">
                  <span class="legend-color" style="background: ${this.getRandomColor()}"></span>
                  <span class="legend-label">${item.name}: ${item.value} (${percentage}%)</span>
                </div>
              `
            }).join('')}
          </div>
        </div>
      `

      container.innerHTML = chartHtml
    },

    // 创建简单折线图
    createSimpleLineChart(container, data, title) {
      // 数据验证和清理
      if (!data || !Array.isArray(data) || data.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无数据</div>
          </div>
        `
        return
      }

      // 确保所有数据项都有有效的count值
      const validData = data.filter(item => item && typeof item.count === 'number' && !isNaN(item.count))

      if (validData.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无有效数据</div>
          </div>
        `
        return
      }

      // 计算最大值，避免除零错误
      const maxCount = Math.max(...validData.map(d => d.count))
      const safeMaxCount = maxCount > 0 ? maxCount : 1

      const chartHtml = `
        <div class="simple-chart">
          <div class="chart-title">${title}</div>
          <div class="line-chart">
            <svg width="100%" height="200" viewBox="0 0 400 200">
              <polyline
                points="${validData.map((item, index) => {
                  const x = validData.length > 1 ? (index / (validData.length - 1)) * 350 + 25 : 200
                  const y = 200 - (item.count / safeMaxCount) * 150 + 25
                  return `${x},${y}`
                }).join(' ')}"
                fill="none"
                stroke="#409eff"
                stroke-width="2"
              />
              ${validData.map((item, index) => {
                const x = validData.length > 1 ? (index / (validData.length - 1)) * 350 + 25 : 200
                const y = 200 - (item.count / safeMaxCount) * 150 + 25
                return `<circle
                  cx="${x}"
                  cy="${y}"
                  r="4"
                  fill="#409eff"
                />`
              }).join('')}
            </svg>
          </div>
          <div class="chart-labels">
            ${validData.map(item => `<span>${item.date || '未知'}</span>`).join('')}
          </div>
        </div>
      `

      container.innerHTML = chartHtml
    },

    // 创建简单柱状图
    createSimpleBarChart(container, data, title) {
      // 数据验证和清理
      if (!data || !Array.isArray(data) || data.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无数据</div>
          </div>
        `
        return
      }

      // 确保所有数据项都有有效的revenue值
      const validData = data.filter(item => item && typeof item.revenue === 'number' && !isNaN(item.revenue))

      if (validData.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无有效数据</div>
          </div>
        `
        return
      }

      // 计算最大值，避免除零错误
      const maxRevenue = Math.max(...validData.map(item => item.revenue))
      const safeMaxRevenue = maxRevenue > 0 ? maxRevenue : 1

      const chartHtml = `
        <div class="simple-chart">
          <div class="chart-title">${title}</div>
          <div class="bar-chart">
            ${validData.map(item => {
              const height = (item.revenue / safeMaxRevenue) * 120
              const safeHeight = isNaN(height) ? 0 : Math.max(0, height)
              return `
                <div class="bar-item">
                  <div class="bar" style="height: ${safeHeight}px; background: ${this.getRandomColor()}"></div>
                  <div class="bar-label">${item.month || '未知'}</div>
                  <div class="bar-value">¥${(item.revenue || 0).toFixed(0)}</div>
                </div>
              `
            }).join('')}
          </div>
        </div>
      `

      container.innerHTML = chartHtml
    },

    // 创建简单地区分布图
    createSimpleRegionChart(container, data, title) {
      // 数据验证和清理
      if (!data || !Array.isArray(data) || data.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无数据</div>
          </div>
        `
        return
      }

      // 确保所有数据项都有有效的count值
      const validData = data.filter(item => item && typeof item.count === 'number' && !isNaN(item.count))

      if (validData.length === 0) {
        container.innerHTML = `
          <div class="simple-chart">
            <div class="chart-title">${title}</div>
            <div class="no-data">暂无有效数据</div>
          </div>
        `
        return
      }

      // 安全计算总数，避免除零错误
      const totalCount = this.orderList && Array.isArray(this.orderList) ? this.orderList.length : validData.reduce((sum, item) => sum + item.count, 0)
      const safeTotalCount = totalCount > 0 ? totalCount : 1

      const chartHtml = `
        <div class="simple-chart">
          <div class="chart-title">${title}</div>
          <div class="region-chart">
            ${validData.map(item => {
              const percentage = ((item.count || 0) / safeTotalCount * 100).toFixed(1)
              const safePercentage = isNaN(parseFloat(percentage)) ? 0 : Math.min(100, Math.max(0, parseFloat(percentage)))
              return `
                <div class="region-item">
                  <div class="region-bar">
                    <div class="region-fill" style="width: ${safePercentage}%; background: ${this.getRandomColor()}"></div>
                  </div>
                  <div class="region-info">
                    <span class="region-name">${item.region || '未知地区'}</span>
                    <span class="region-count">${item.count || 0} (${safePercentage}%)</span>
                  </div>
                </div>
              `
            }).join('')}
          </div>
        </div>
      `

      container.innerHTML = chartHtml
    },

    // 获取随机颜色
    getRandomColor() {
      const colors = ['#409eff', '#67c23a', '#e6a23c', '#f56c6c', '#909399', '#9c27b0', '#ff9800', '#795548']
      return colors[Math.floor(Math.random() * colors.length)]
    },

    // 更新统计数据
    updateStats() {
      this.stats.totalOrders = this.orderList.length
      this.stats.totalRevenue = this.orderList.reduce((sum, item) => sum + item.amount, 0)
      this.stats.activeOrders = this.orderList.filter(item =>
        ['已分配', '运输中'].includes(item.status)
      ).length
      this.stats.completedOrders = this.orderList.filter(item =>
        ['已送达', '已完成'].includes(item.status)
      ).length

      // 如果图表已显示，重新初始化图表
      if (this.showCharts && this.chartsInitialized) {
        this.$nextTick(() => {
          this.initCharts()
        })
      }
    },

    // 防抖搜索
    debounceSearch: function() {
      if (this.searchTimer) {
        clearTimeout(this.searchTimer)
      }
      this.searchTimer = setTimeout(() => {
        this.handleSearch()
      }, 300)
    },

    // 懒加载更多数据
    loadMore() {
      if (this.loadingMore) return

      this.loadingMore = true
      setTimeout(() => {
        this.currentDisplayCount += 20
        this.loadingMore = false
      }, 500)
    },

    // 搜索处理
    handleSearch() {
      this.pagination.currentPage = 1
      this.loadOrderList(true)
    },

    // 重置搜索
    resetSearch() {
      this.searchForm = {
        orderNo: '',
        customerName: '',
        status: '',
        dateRange: [],
        goodsType: '',
        minWeight: null,
        maxWeight: null,
        minAmount: null,
        maxAmount: null,
        driverName: ''
      }
      this.pagination.currentPage = 1
      this.loadOrderList(true)
    },

    // 显示创建订单对话框
    showCreateOrderDialog() {
      // 重置表单数据
      this.resetCreateOrderForm()
      // 显示对话框
      this.createOrderDialogVisible = true
    },


      // 货物行操作（创建订单弹窗）
      addCargo() {
        this.createOrderForm.cargoList = this.createOrderForm.cargoList || []
        this.createOrderForm.cargoList.push({ name: '', type: '普通货物', quantity: 1, weight: 0, volume: 0, remark: '' })
      },
      removeCargo(idx) {
        if (this.createOrderForm.cargoList && this.createOrderForm.cargoList.length > 1) {
          this.createOrderForm.cargoList.splice(idx,1)
        }
      },
      // 旧的 onCargoChanged 汇总逻辑不再需要
      onCargoChanged() {},

    // 提交创建订单（真实API）
    submitCreateOrder() {
      // 基础表单校验
      this.$refs.createOrderForm.validate(async (valid) => {
        if (!valid) {
          this.$message.error('请完善表单信息')
          return
        }
        // 货物清单校验
        const list = (this.createOrderForm && this.createOrderForm.cargoList) || []
        if (!list.length) {
          this.$message.error('至少需要添加一件货物')
          return
        }
        for (let i = 0; i < list.length; i++) {
          const it = list[i]
          if (!it.name || !String(it.name).trim()) {
            this.$message.error(`第${i + 1}行货物名称不能为空`)
            return
          }
          if (!it.type) {
            this.$message.error(`第${i + 1}行请选择货物类型`)
            return
          }
          if (!it.quantity || Number(it.quantity) <= 0) {
            this.$message.error(`第${i + 1}行数量必须大于0`)
            return
          }
        }

        this.submitLoading = true
        try {
          const payload = this.buildCreatePayload()
          const memberId = this.getCurrentMemberId()
          const res = await createOrder(payload, memberId)
          if (res && res.code === 200) {
            this.$message.success('订单创建成功！')
            this.createOrderDialogVisible = false
            this.resetCreateOrderForm()
            await this.loadOrderList(true)
            await this.loadStatistics()
          } else {
            this.$message.error(res?.message || '订单创建失败')
          }
        } catch (e) {
          console.error('订单创建失败:', e)
          this.$message.error('订单创建失败：' + (e.message || '网络错误'))
        } finally {
          this.submitLoading = false
        }
      })
    },

    // 构建创建订单的后端入参（重构：按明细汇总，附带cargoDetails）
    buildCreatePayload() {
      const f = this.createOrderForm || {}
      const list = f.cargoList || []
      const totalQuantity = list.reduce((s, c) => s + (Number(c.quantity) || 0), 0)
      const totalWeight = list.reduce((s, c) => s + (Number(c.weight) || 0), 0)
      const totalVolume = list.reduce((s, c) => s + (Number(c.volume) || 0), 0)
      const mainType = (list.find(i => i.type)?.type) || '普通货物'
      const mapType = (t) => ({
        '普通货物': 'NORMAL',
        '易碎品': 'FRAGILE',
        '液体': 'LIQUID',
        '危险品': 'DANGEROUS',
        '冷藏品': 'REFRIGERATED'
      }[t] || 'OTHER')

      const payload = {
        // 基本信息（默认值）
        orderType: 1,
        pickupType: 1,
        paymentMethod: 1,

        // 发货人（用客户字段兜底）
        senderName: f.customerName || '发货人',
        senderPhone: f.customerPhone || '13800000000',
        senderAddress: f.pickupAddress || '北京市朝阳区示例路1号',
        senderProvinceId: f.senderProvinceId || '110000',
        senderCityId: f.senderCityId || '110100',
        senderCountyId: f.senderCountyId || '110101',

        // 收货人（最小改造：若无单独字段，先复用客户信息）
        receiverName: f.customerName || '收货人',
        receiverPhone: f.customerPhone || '13900000000',
        receiverAddress: f.deliveryAddress || '北京市海淀区示例路2号',
        receiverProvinceId: '110000',
        receiverCityId: '110100',
        receiverCountyId: '110101',

        // 货物信息（按明细汇总）
        cargoType: mapType(mainType),
        cargoDescription: list.map(c => c.name).filter(Boolean).join('、') || (f.remark || ''),
        weight: Number(totalWeight || 0.1),
        volume: Number(totalVolume || 0),
        quantity: Number(totalQuantity || 1),

        // 金额与备注
        amount: Number(f.amount) || 0,
        remark: f.remark || '',

        // 明细（供后端未来使用）
        cargoDetails: list.map(i => ({
          name: i.name || '',
          type: mapType(i.type || '普通货物'),
          quantity: Number(i.quantity) || 0,
          weight: Number(i.weight) || 0,
          volume: Number(i.volume) || 0,
          remark: i.remark || ''
        }))
      }
      return payload
    },

    // 获取当前memberId（最小改造：优先从本地存储/全局状态读取，缺省使用测试值）
    getCurrentMemberId() {
      try {
        // 1) 从本地存储尝试读取
        const fromStorage = localStorage.getItem('memberId') || localStorage.getItem('userId')
        if (fromStorage && typeof fromStorage === 'string') {
          return fromStorage
        }
        // 2) 从全局store尝试读取（若已集成）
        if (this.$store && this.$store.state && this.$store.state.user && this.$store.state.user.id) {
          return this.$store.state.user.id
        }
      } catch (e) {
        // ignore
      }
      // 3) 兜底：测试用固定值（后续接入真实登录后替换）
      return '1'
    },


    // 构建查询Body（与OMS POST /order/page对齐）
    buildQueryBody() {
      return {
        page: this.pagination.currentPage,
        size: this.pagination.pageSize,
        orderNo: this.searchForm.orderNo || undefined,
        status: this.mapStatusToCode(this.searchForm.status),
        senderName: this.searchForm.customerName || undefined,
        receiverName: this.searchForm.customerName || undefined
      }
    },

    // 状态名<->状态码 映射（与后端 pd-aggregation/oms 对齐）
    // 聚合层实体注释示例：1-待处理，2-已确认，3-已取件，4-运输中，5-已到达，6-派送中，7-已签收，8-已评价，9-已取消
    mapStatusToCode(name) {
      if (!name) return undefined
      const dict = {
        '待确认': 0,
        '待处理': 0,
        '已确认': 1,
        '已分配': 1,
        '运输中': 2,
        '发货中': 2,
        '已送达': 3,
        '已到达': 3,
        '已签收': 4,
        '已取消': 5,
        '已拒绝': 6,
        '已退回': 7,
        '异常处理中': 8,
        '已完成': 9
      }
      return dict[name]
    },
    mapGoodsTypeToCode(type) {
      const dict = {
        '普通货物': 'NORMAL',
        '易碎品': 'FRAGILE',
        '液体': 'LIQUID',
        '危险品': 'DANGEROUS',
        '冷藏品': 'REFRIGERATED'
      }
      return dict[type] || 'OTHER'
    },
    mapCodeToStatus(code) {
      const dict = {
        0: '待确认',
        1: '已确认',
        2: '运输中',
        3: '已送达',
        4: '已签收',
        5: '已取消',
        6: '已拒绝',
        7: '已退回',
        8: '异常处理中',
        9: '已完成'
      }
      return dict[code] || code
    },

    // 重置创建订单表单
    resetCreateOrderForm() {

      this.createOrderForm = {
        customerName: '',
        customerPhone: '',
        amount: 0,
        pickupAddress: '',
        deliveryAddress: '',
        remark: '',
        cargoList: [ { name: '', type: '普通货物', quantity: 1, weight: 0, volume: 0, remark: '' } ]
      }
      this.$nextTick(() => {
        this.$refs.createOrderForm && this.$refs.createOrderForm.clearValidate()
      })
    },

    submitEditOrder() {
      this.$refs.editOrderForm.validate(async (valid) => {
        if (!valid) return
        this.submitLoading = true
        try {
          const payload = {
            senderName: this.editOrderForm.customerName,
            senderPhone: this.editOrderForm.customerPhone,
            receiverName: this.editOrderForm.customerName,
            receiverPhone: this.editOrderForm.customerPhone,
            senderAddress: this.editOrderForm.pickupAddress,
            receiverAddress: this.editOrderForm.deliveryAddress,
            amount: Number(this.editOrderForm.amount || 0),
            weight: Number(this.editOrderForm.weight || 0),
            volume: Number(this.editOrderForm.volume || 0),
            cargoType: this.mapGoodsTypeToCode(this.editOrderForm.goodsType),
            remark: this.editOrderForm.remark || '',
            status: this.mapStatusToCode(this.editOrderForm.status)
          }
          const res = await updateOrder(this.editOrderForm.id, payload)
          if (res && res.code === 200) {
            this.$message.success('订单编辑成功')
            this.editOrderDialogVisible = false
            await this.loadOrderList()
            await this.loadStatistics()
          } else {
            this.$message.error(res?.message || '订单编辑失败')
          }
        } catch (e) {
          this.$message.error('订单编辑失败：' + (e.message || '网络错误'))
        } finally {
          this.submitLoading = false
        }
      })
    },

    // 重置编辑订单表单
    resetEditOrderForm() {
      this.editOrderForm = {
        orderNo: '',
        customerName: '',
        customerPhone: '',
        goodsType: '',
        amount: 0,
        weight: 0,
        volume: 0,
        pickupAddress: '',
        deliveryAddress: '',
        remark: '',
        status: ''
      }
      this.$nextTick(() => {
        this.$refs.editOrderForm && this.$refs.editOrderForm.clearValidate()
      })
    },

    // 导出数据
    exportData() {
      const rows = (this.orderList || []).map(item => ({
        订单号: item.orderNo,
        客户名称: item.customerName,
        客户电话: item.customerPhone,
        取件地址: item.pickupAddress,
        派件地址: item.deliveryAddress,
        重量: `${item.weight}kg`,
        体积: `${item.volume}m³`,
        金额: `¥${(Number(item.amount) || 0).toFixed(2)}`,
        状态: item.status,
        创建时间: item.createTime,
        司机姓名: item.driverName || '未分配',
        车牌号码: item.vehicleNumber || '未分配'
      }))
      if (!rows.length) {
        this.$message.info('当前无可导出的数据')
        return
      }
      const headers = Object.keys(rows[0])
      const csv = [headers.join(','), ...rows.map(r => headers.map(h => `"${(r[h] ?? '').toString().replace(/"/g,'""')}"`).join(','))].join('\n')
      const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' })
      const url = URL.createObjectURL(blob)
      const a = document.createElement('a')
      a.href = url
      a.download = `订单导出_${new Date().toISOString().slice(0,10)}.csv`
      a.click()
      URL.revokeObjectURL(url)
    },

    // 刷新数据
    refreshData() {
      this.loadOrderList()
      this.loadStatistics()
    },

    // 分页大小改变
    handleSizeChange(val) {
      this.pagination.pageSize = val
      this.pagination.currentPage = 1
    },

    // 当前页改变
    handleCurrentChange(val) {
      this.pagination.currentPage = val
    },

    // 获取状态类型
    getStatusType(status) {
      const statusMap = {
        '待确认': 'info',
        '已确认': 'warning',
        '已分配': 'primary',
        '运输中': 'success',
        '已送达': 'success',
        '已完成': 'success',
        '已取消': 'danger'
      }
      return statusMap[status] || 'info'
    },

    // 查看订单详情
    viewOrderDetail(row) {
      this.currentOrder = { ...row }
      this.orderDetailDialogVisible = true
    },

    // 编辑订单
    editOrder(row) {
      this.editOrderForm = { ...row }
      this.editOrderDialogVisible = true
    },

    // 分配订单（先弹层收集信息，提交时仅做状态更新，后端缺口后再扩展）
    assignOrder(row) {
      this.assignOrderForm = {
        id: row.id,
        orderNo: row.orderNo,
        customerName: row.customerName,
        driverName: '',
        driverPhone: '',
        vehicleNumber: '',
        vehicleType: '',
        estimatedPickupTime: '',
        estimatedDeliveryTime: '',
        assignRemark: '',
        currentStatusCode: Number(row.statusCode)
      }
      this.assignOrderDialogVisible = true
    },

    // 删除订单（真实API）
    deleteOrder(row) {
      this.$confirm(`确定要删除订单 ${row.orderNo} 吗？`, '确认删除', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const res = await deleteOrder(row.id)
          if (res && res.code === 200) {
            this.$message.success('删除成功')
            await this.loadOrderList()
            await this.loadStatistics()
          } else {
            this.$message.error(res?.message || '删除失败')
          }
        } catch (e) {
          this.$message.error('删除失败：' + (e.message || '网络错误'))
        }
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },

    // 提交分配订单
    submitAssignOrder() {
      this.$refs.assignOrderForm.validate(async (valid) => {
        if (!valid) return
        this.assignSubmitLoading = true
        try {
          const fromStatus = Number(this.assignOrderForm.currentStatusCode)
          const targetStatus = fromStatus === 0 ? 1 : (fromStatus === 1 ? 2 : undefined)
          if (targetStatus === undefined) {
            this.$message.error('当前状态不支持分配操作')
            return
          }
          const res = await updateOrderStatus(this.assignOrderForm.id, {
            status: targetStatus,
            trackingNumber: this.assignOrderForm.vehicleNumber || undefined
          })
          if (res && res.code === 200) {
            this.$message.success('订单分配成功！')
            this.assignOrderDialogVisible = false
            await this.loadOrderList()
            await this.loadStatistics()
          } else {
            this.$message.error(res?.message || '订单分配失败')
          }
        } catch (e) {
          this.$message.error('订单分配失败：' + (e.message || '网络错误'))
        } finally {
          this.assignSubmitLoading = false
        }
      })
    },

    // 重置分配订单表单
    resetAssignOrderForm() {
      this.assignOrderForm = {
        orderNo: '',
        customerName: '',
        driverName: '',
        driverPhone: '',
        vehicleNumber: '',
        vehicleType: '',
        estimatedPickupTime: '',
        estimatedDeliveryTime: '',
        assignRemark: ''
      }
      this.$nextTick(() => {
        this.$refs.assignOrderForm && this.$refs.assignOrderForm.clearValidate()
      })
    },

    // 查看订单跟踪
    viewOrderTracking(row) {
      this.currentTrackingOrder = { ...row }
      this.orderTrackingDialogVisible = true
    },

    // 显示添加跟踪记录对话框
    showAddTrackingDialog() {
      this.addTrackingDialogVisible = true
    },

    // 提交跟踪记录（后端未对接，保留前端演示）
    submitTrackingRecord() {
      this.$refs.trackingForm.validate((valid) => {
        if (!valid) return
        const newTracking = {
          status: this.trackingForm.status,
          location: this.trackingForm.location,
          description: this.trackingForm.description,
          operator: this.trackingForm.operator,
          timestamp: new Date().toLocaleString('zh-CN')
        }
        this.trackingRecords.unshift(newTracking)
        this.addTrackingDialogVisible = false
        this.resetTrackingForm()
        this.$message.success('跟踪记录添加成功（演示）！')
      })
    },

    // 重置跟踪记录表单
    resetTrackingForm() {
      this.trackingForm = {
        status: '',
        location: '',
        description: '',
        operator: ''
      }
      this.$nextTick(() => {
        this.$refs.trackingForm && this.$refs.trackingForm.clearValidate()
      })
    },

    // 获取跟踪类型
    getTrackingType(status) {
      const typeMap = {
        '已取件': 'primary',
        '运输中': 'warning',
        '已送达': 'success',
        '已完成': 'success',
        '异常情况': 'danger'
      }
      return typeMap[status] || 'info'
    },

    // 获取跟踪颜色
    getTrackingColor(status) {
      const colorMap = {
        '已取件': '#409eff',
        '运输中': '#e6a23c',
        '已送达': '#67c23a',
        '已完成': '#67c23a',
        '异常情况': '#f56c6c'
      }
      return colorMap[status] || '#909399'
    },

    // 处理表格选择变化
    handleSelectionChange(selection) {
      this.selectedOrders = selection
    },

    // 移除选中的订单
    removeSelectedOrder(order) {
      const index = this.selectedOrders.findIndex(item => item.id === order.id)
      if (index > -1) {
        this.selectedOrders.splice(index, 1)
      }
    },

    // 切换高级搜索
    toggleAdvancedSearch() {
      this.showAdvancedSearch = !this.showAdvancedSearch
    },

    // 批量分配订单
    batchAssignOrders() {
      if (this.selectedOrders.length === 0) {
        this.$message.warning('请先选择要分配的订单')
        return
      }
      this.batchAssignDialogVisible = true
    },

    // 提交批量分配
    submitBatchAssign() {
      this.$refs.batchAssignForm.validate((valid) => {
        if (valid) {
          this.batchAssignSubmitLoading = true

          // 模拟API调用
          setTimeout(() => {
            // 批量更新订单状态和分配信息
            this.selectedOrders.forEach(order => {
              const index = this.orderList.findIndex(item => item.id === order.id)
              if (index > -1) {
                this.orderList[index] = {
                  ...this.orderList[index],
                  status: '已分配',
                  driverName: this.batchAssignForm.driverName,
                  driverPhone: this.batchAssignForm.driverPhone,
                  vehicleNumber: this.batchAssignForm.vehicleNumber,
                  vehicleType: this.batchAssignForm.vehicleType,
                  estimatedPickupTime: this.batchAssignForm.estimatedPickupTime,
                  estimatedDeliveryTime: this.batchAssignForm.estimatedDeliveryTime
                }
              }
            })

            // 更新统计数据
            this.updateStats()

            this.$message.success(`成功分配 ${this.selectedOrders.length} 个订单！`)
            this.batchAssignDialogVisible = false
            this.selectedOrders = []
            this.resetBatchAssignForm()

            this.batchAssignSubmitLoading = false
          }, 1000)
        } else {
          this.$message.error('请完善表单信息')
          return false
        }
      })
    },

    // 重置批量分配表单
    resetBatchAssignForm() {
      this.batchAssignForm = {
        driverName: '',
        driverPhone: '',
        vehicleNumber: '',
        vehicleType: '',
        estimatedPickupTime: '',
        estimatedDeliveryTime: '',
        assignRemark: ''
      }
      this.$nextTick(() => {
        this.$refs.batchAssignForm && this.$refs.batchAssignForm.clearValidate()
      })
    },

    // 批量删除订单
    batchDeleteOrders() {
      if (this.selectedOrders.length === 0) {
        this.$message.warning('请先选择要删除的订单')
        return
      }

      this.$confirm(`确定要删除选中的 ${this.selectedOrders.length} 个订单吗？`, '确认批量删除', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 模拟批量删除操作
        this.selectedOrders.forEach(order => {
          const index = this.orderList.findIndex(item => item.id === order.id)
          if (index > -1) {
            this.orderList.splice(index, 1)
          }
        })

        // 更新统计数据
        this.updateStats()

        this.$message.success(`成功删除 ${this.selectedOrders.length} 个订单！`)
        this.selectedOrders = []
      }).catch(() => {
        this.$message.info('已取消批量删除')
      })
    },

  }
}
</script>

<style lang="scss" scoped>
.order-container {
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

.search-card {
  margin-bottom: 20px;

  .search-form {
    .search-actions {
      margin-top: 20px;
      text-align: center;

      .el-button {
        margin: 0 10px;
      }
    }
  }
}

.table-card {
  .table-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    span {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
    }

    .table-actions {
      .el-button {
        margin-left: 10px;
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .order-container {
    padding: 10px;
  }

  .search-form {
    .el-col {
      margin-bottom: 15px;
    }
  }

  .table-header {
    flex-direction: column;
    align-items: flex-start;

    .table-actions {
      margin-top: 10px;
    }
  }
}

.assign-order-info {
  margin-bottom: 20px;
}

.order-tracking {
  .tracking-card {
    margin-bottom: 20px;

    .tracking-header {
      display: flex;
      justify-content: space-between;
      align-items: center;

      span {
        font-size: 16px;
        font-weight: 600;
        color: #303133;
      }
    }
  }

  .tracking-item-card {
    .tracking-item-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 8px;

      .tracking-status {
        font-weight: 600;
        color: #303133;
      }

      .tracking-location {
        color: #606266;
        font-size: 14px;
      }
    }

    .tracking-description {
      color: #303133;
      line-height: 1.6;
      margin-bottom: 8px;
    }

    .tracking-operator {
      color: #909399;
      font-size: 12px;
      text-align: right;
    }
  }
}

.advanced-search {
  margin-top: 20px;
  padding: 20px;
  background-color: #f8f9fa;
  border-radius: 4px;

  .el-divider {
    margin: 0 0 20px 0;
  }
}

.batch-assign-info {
  margin-bottom: 20px;

  .selected-orders {
    margin-top: 15px;

    .el-tag {
      margin: 5px;
    }
  }
}

.pagination-container {
  margin-top: 20px;
  text-align: right;

  .load-more-info {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 15px;
    padding: 10px 15px;
    background-color: #f8f9fa;
    border-radius: 4px;
    border-left: 4px solid #409eff;

    span {
      color: #606266;
      font-size: 14px;
    }

    .el-button {
      color: #409eff;

      &:hover {
        color: #66b1ff;
      }
    }
  }
}

.amount-text {
  color: #f56c6c;
  font-weight: 600;
}

.order-detail {
  .detail-card {
    margin-bottom: 20px;

    .detail-header {
      display: flex;
      justify-content: space-between;
      align-items: center;

      span {
        font-size: 16px;
        font-weight: 600;
        color: #303133;
      }
    }
  }

  .address-item {
    .address-label {
      font-weight: 600;
      color: #606266;
      margin-bottom: 8px;

      i {
        margin-right: 5px;
        color: #409eff;
      }
    }

    .address-content {
      color: #303133;
      line-height: 1.6;
      padding: 10px;
      background-color: #f5f7fa;
      border-radius: 4px;
      min-height: 40px;
    }
  }

  .fee-info {
    .fee-item {
      display: flex;
      align-items: center;
      padding: 15px 0;

      .fee-label {
        font-weight: 600;
        color: #606266;
        margin-right: 10px;
      }

      .fee-amount {
        font-size: 18px;
        color: #f56c6c;
        font-weight: 600;
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .order-container {
    padding: 10px;
  }

  .search-form {
    .el-col {
      margin-bottom: 15px;
    }
  }

  .table-header {
    flex-direction: column;
    align-items: flex-start;

    .table-actions {
      margin-top: 10px;
    }
  }

  .pagination-container {
    text-align: center;
  }
}

// 统计图表样式
.stats-card {
  margin-bottom: 20px;

  .stats-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    span {
      font-size: 18px;
      font-weight: 600;
      color: #303133;
    }

    .stats-actions {
      .el-button {
        margin-left: 10px;
      }
    }
  }
}

.key-metrics {
  margin-bottom: 30px;

  .metric-card {
    display: flex;
    align-items: center;
    padding: 20px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 8px;
    color: white;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    transition: transform 0.3s ease;

    &:hover {
      transform: translateY(-2px);
    }

    .metric-icon {
      font-size: 32px;
      margin-right: 15px;
      opacity: 0.8;
    }

    .metric-content {
      .metric-value {
        font-size: 24px;
        font-weight: 600;
        margin-bottom: 5px;
      }

      .metric-label {
        font-size: 14px;
        opacity: 0.9;
      }
    }
  }

  .el-col:nth-child(2) .metric-card {
    background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  }

  .el-col:nth-child(3) .metric-card {
    background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  }

  .el-col:nth-child(4) .metric-card {
    background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  }
}

.charts-container {
  .chart-card {
    background: white;
    border-radius: 8px;
    padding: 20px;
    margin-bottom: 20px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

    .chart-title {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
      margin-bottom: 15px;
      text-align: center;
    }

    .chart-container {
      min-height: 200px;
      display: flex;
      align-items: center;
      justify-content: center;
    }
  }
}

// 简单图表样式
.simple-chart {
  width: 100%;

  .chart-title {
    font-size: 14px;
    font-weight: 600;
    color: #303133;
    margin-bottom: 15px;
    text-align: center;
  }

  .no-data {
    text-align: center;
    color: #909399;
    font-size: 14px;
    padding: 40px 20px;
    background-color: #f5f7fa;
    border-radius: 4px;
    border: 1px dashed #dcdfe6;

    &::before {
      content: "📊";
      display: block;
      font-size: 24px;
      margin-bottom: 8px;
    }
  }

  .pie-chart {
    position: relative;
    width: 120px;
    height: 120px;
    margin: 0 auto 20px;
    border-radius: 50%;
    overflow: hidden;

    .pie-segment {
      position: absolute;
      width: 100%;
      height: 100%;
      border-radius: 50%;
    }
  }

  .chart-legend {
    .legend-item {
      display: flex;
      align-items: center;
      margin-bottom: 8px;

      .legend-color {
        width: 12px;
        height: 12px;
        border-radius: 2px;
        margin-right: 8px;
      }

      .legend-label {
        font-size: 12px;
        color: #606266;
      }
    }
  }

  .line-chart {
    margin-bottom: 20px;

    svg {
      width: 100%;
      height: 200px;
    }
  }

  .chart-labels {
    display: flex;
    justify-content: space-between;
    font-size: 12px;
    color: #909399;
  }

  .bar-chart {
    display: flex;
    justify-content: space-around;
    align-items: flex-end;
    height: 150px;
    margin-bottom: 20px;

    .bar-item {
      text-align: center;

      .bar {
        width: 30px;
        background: #409eff;
        border-radius: 2px 2px 0 0;
        margin-bottom: 8px;
        transition: all 0.3s ease;

        &:hover {
          transform: scaleY(1.1);
        }
      }

      .bar-label {
        font-size: 12px;
        color: #606266;
        margin-bottom: 4px;
      }

      .bar-value {
        font-size: 11px;
        color: #909399;
      }
    }
  }

  .region-chart {
    .region-item {
      margin-bottom: 15px;

      .region-bar {
        height: 8px;
        background: #f0f0f0;
        border-radius: 4px;
        overflow: hidden;
        margin-bottom: 8px;

        .region-fill {
          height: 100%;
          border-radius: 4px;
          transition: width 0.5s ease;
        }
      }

      .region-info {
        display: flex;
        justify-content: space-between;
        align-items: center;

        .region-name {
          font-size: 14px;
          color: #303133;
          font-weight: 500;
        }

        .region-count {
          font-size: 12px;
          color: #909399;
        }
      }
    }
  }
}

.assign-order-info {
  margin-bottom: 20px;
}
</style>


<style scoped>
.cargo-list {
  width: 100%;
}
.cargo-row + .cargo-row {
  margin-top: 10px;
}
.cargo-row-grid {
  flex-wrap: nowrap;
  gap: 12px; /* 控件之间留出可见空隙 */
}
.cargo-row-grid .el-col {
  display: flex;
  min-width: 0;
}
.cargo-row-grid .el-col > * {
  width: 100%;
}
/* 数字输入框统一宽度，并与其它控件留间距 */
.num-input {
  margin-right: 12px; /* 组与组之间的外边距 */
}
.num-input .el-input-group__prepend {
  width: 48px; /* 统一前置标签宽度：数量/重量/体积 */
  padding: 0 8px;
  text-align: center;
  display: flex;
  align-items: center;
  justify-content: center;
  white-space: nowrap;
}
.num-input .el-input__inner {
  width: 120px; /* 数量/重量/体积输入区统一宽度 */
}
/* 普通输入控件最小宽度放开，交由上面规则控制 */
.cargo-row-grid .el-input {
  min-width: 0;
}
.cargo-actions-col {
  display: flex;
  align-items: center;
  justify-content: flex-start;
  gap: 8px;
}
.cargo-actions-col .add-btn {
  padding: 8px 12px;
}
.cargo-actions-col .remove-btn {
  padding: 8px 6px;
}
/* 强制按钮文字一直显示 */
.cargo-actions-col .el-button span,
.dialog-footer .el-button span {
  opacity: 1 !important;
  visibility: visible !important;
}
/* 解决按钮文字不可见（被压缩）问题 */
.el-button--text,
.el-button--primary,
.dialog-footer .el-button {
  white-space: nowrap;
}

/* 新版货物表格样式 */
.cargo-table { border: 1px solid #EBEEF5; border-radius: 4px; }
.cargo-table-header { background: #F5F7FA; padding: 12px; border-bottom: 1px solid #EBEEF5; font-weight: 600; color: #606266; }
.cargo-table-row { padding: 8px 12px; border-bottom: 1px solid #F0F2F5; }
.cargo-summary { background: #F8F9FA; padding: 10px 12px; border-top: 2px solid #E4E7ED; color: #606266; }
.form-section { margin: 18px 0; }
.form-section-title { font-size: 14px; font-weight: 600; color: #303133; margin-bottom: 12px; padding-bottom: 8px; border-bottom: 1px solid #E4E7ED; }
</style>
