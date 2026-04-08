<template>
  <div class="print-page">
    <div class="toolbar no-print">
      <el-button icon="el-icon-back" @click="$router.back()">返回</el-button>
      <el-button type="primary" icon="el-icon-printer" @click="doPrint">打印</el-button>
    </div>

    <div ref="sheet" class="sheet">
      <div class="header">
        <div class="brand">TMS 运输管理系统</div>
        <div class="meta">
          <div>运单号：{{ wb.id }}</div>
          <div>创建时间：{{ wb.createTime || '-' }}</div>
        </div>
      </div>

      <div class="section">
        <div class="title">发件信息</div>
        <div class="row">姓名：{{ (wb.order && wb.order.senderName) || '-' }}</div>
        <div class="row">电话：{{ (wb.order && wb.order.senderPhone) || '-' }}</div>
        <div class="row">地址：{{ senderAddress }}</div>
      </div>

      <div class="section">
        <div class="title">收件信息</div>
        <div class="row">姓名：{{ (wb.order && wb.order.receiverName) || '-' }}</div>
        <div class="row">电话：{{ (wb.order && wb.order.receiverPhone) || '-' }}</div>
        <div class="row">地址：{{ receiverAddress }}</div>
      </div>

      <div class="section">
        <div class="title">货物信息</div>
        <div class="row">摘要：{{ cargoDesc }}</div>
        <div class="row">件数：{{ goods.quantity || '-' }}，重量：{{ goods.weight || '-' }}kg，体积：{{ goods.volume || '-' }}m³</div>
      </div>

      <div class="section">
        <div class="title">备注</div>
        <div class="row">{{ (wb.order && wb.order.remark) || '-' }}</div>
      </div>

      <div class="footer">
        <div>状态：{{ mapTransportStatus(wb.status) }} / {{ mapSchedulingStatus(wb.schedulingStatus) }}</div>
        <div>打印时间：{{ now }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { getWaybillDetail } from '@/api/waybill'

export default {
  name: 'WaybillPrint',
  data() {
    return {
      wb: {},
      now: '',
      transportStatusMap: { 1:'新建', 2:'已装车', 3:'到达', 4:'到达终端网点' },
      schedulingStatusMap: { 1:'待调度', 2:'未匹配线路', 3:'已调度' }
    }
  },
  computed: {
    senderAddress() { return this.composeAddress((this.wb && this.wb.order), 'sender') },
    receiverAddress() { return this.composeAddress((this.wb && this.wb.order), 'receiver') },
    goods() {
      const o = (this.wb && this.wb.order) || {}
      return {
        quantity: o.quantity || o.goodsQuantity || '',
        weight: o.weight || '',
        volume: o.volume || ''
      }
    },
    cargoDesc() {
      const o = (this.wb && this.wb.order) || {}
      return o.cargoDescription || o.goodsName || '-'
    }
  },
  async created() {
    this.now = new Date().toLocaleString()
    const id = this.$route.params.id
    const res = await getWaybillDetail(id)
    this.wb = res || {}
  },
  methods: {
    mapTransportStatus(code){ return this.transportStatusMap[code] || code },
    mapSchedulingStatus(code){ return this.schedulingStatusMap[code] || code },
    composeAddress(order, prefix) {
      if (!order) return '-'
      const p = (order && order[`${prefix}Province`] && order[`${prefix}Province`].name) || order[`${prefix}ProvinceName`] || ''
      const c = (order && order[`${prefix}City`] && order[`${prefix}City`].name) || order[`${prefix}CityName`] || ''
      const d = (order && order[`${prefix}County`] && order[`${prefix}County`].name) || order[`${prefix}CountyName`] || ''
      const addr = order[`${prefix}Address`] || ''
      return [p,c,d,addr].filter(Boolean).join(' ')
    },
    doPrint() { window.print() }
  }
}
</script>

<style scoped>
/* 打印纸尺寸：100mm x 180mm，预览时按比例显示 */
.print-page { padding: 10px; }
.toolbar { margin-bottom: 10px; }
.sheet { width: 300px; /* 预览宽度（约等于100mm）*/ border: 1px solid #ddd; padding: 8px; }
.header { display:flex; justify-content: space-between; align-items: flex-start; margin-bottom: 6px; }
.brand { font-size: 16px; font-weight: 700; }
.meta { font-size: 12px; text-align: right; }
.section { margin: 6px 0; }
.title { font-weight: 600; margin-bottom: 4px; }
.row { line-height: 1.5; font-size: 12px; word-break: break-all; }
.footer { border-top: 1px dashed #ccc; padding-top: 6px; margin-top: 8px; font-size: 12px; display:flex; justify-content: space-between; }

@media print {
  .no-print { display: none !important; }
  .sheet {
    width: 100mm; height: 180mm; border: none; padding: 6mm; box-sizing: border-box;
  }
  .brand { font-size: 16pt; }
  .meta, .row, .title, .footer { font-size: 10pt; }
}
</style>

