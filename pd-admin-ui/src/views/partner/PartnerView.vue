<template>
  <div class="partner-view">
    <el-card class="detail-card" v-loading="loading">
      <div slot="header" class="card-header">
        <span>合作伙伴详情</span>
        <div class="header-actions">
          <el-button @click="handleBack">返回</el-button>
          <el-button type="primary" @click="handleEdit">
            <i class="el-icon-edit"></i> 编辑
          </el-button>
        </div>
      </div>

      <!-- 基本信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-info"></i> 基本信息
        </div>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>合作伙伴名称：</label>
              <span>{{ partnerDetail.partner_name || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>合作伙伴编码：</label>
              <span>{{ partnerDetail.partner_code || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>合作伙伴类型：</label>
              <el-tag :type="getTypeTagType(partnerDetail.partner_type)">
                {{ getTypeLabel(partnerDetail.partner_type) }}
              </el-tag>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>合作等级：</label>
              <el-tag :type="getLevelTagType(partnerDetail.cooperation_level)">
                {{ getLevelLabel(partnerDetail.cooperation_level) }}
              </el-tag>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>信用评级：</label>
              <el-tag :type="getRatingTagType(partnerDetail.credit_rating)">
                {{ partnerDetail.credit_rating || '-' }}
              </el-tag>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>服务区域：</label>
              <span>{{ partnerDetail.service_area || '-' }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 联系信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-phone"></i> 联系信息
        </div>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>联系人：</label>
              <span>{{ partnerDetail.contact_person || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>联系电话：</label>
              <span>{{ partnerDetail.contact_phone || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>联系邮箱：</label>
              <span>{{ partnerDetail.contact_email || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>联系地址：</label>
              <span>{{ partnerDetail.contact_address || '-' }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 业务信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-office-building"></i> 业务信息
        </div>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>营业执照号：</label>
              <span>{{ partnerDetail.business_license || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>法人代表：</label>
              <span>{{ partnerDetail.legal_person || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>经营范围：</label>
              <div class="detail-content">
                {{ partnerDetail.business_scope || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="24">
            <div class="detail-item">
              <label>备注说明：</label>
              <div class="detail-content">
                {{ partnerDetail.remark || '-' }}
              </div>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 系统信息 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-time"></i> 系统信息
        </div>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>创建时间：</label>
              <span>{{ partnerDetail.create_time || '-' }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>更新时间：</label>
              <span>{{ partnerDetail.update_time || '-' }}</span>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20" class="detail-row">
          <el-col :span="12">
            <div class="detail-item">
              <label>状态：</label>
              <el-tag :type="partnerDetail.status === 'active' ? 'success' : 'danger'">
                {{ partnerDetail.status === 'active' ? '正常' : '停用' }}
              </el-tag>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="detail-item">
              <label>最后活跃时间：</label>
              <span>{{ partnerDetail.last_active_time || '-' }}</span>
            </div>
          </el-col>
        </el-row>
      </el-card>

      <!-- 业务扩展：合同 / KPI / 资质审核 -->
      <el-card class="section-card" shadow="never">
        <div slot="header" class="section-header">
          <i class="el-icon-document"></i> 业务扩展
        </div>
        <el-tabs v-model="activeTab">
          <!-- 合同管理 -->
          <el-tab-pane label="合同" name="agreements">
            <div class="toolbar">
              <el-button type="primary" size="mini" @click.stop="openAgreementDialog()">新增合同</el-button>
            </div>
            <el-table :data="agreements" size="small" border>
              <el-table-column prop="agreementCode" label="合同编号" width="120"/>
              <el-table-column prop="agreementName" label="合同名称"/>
              <el-table-column prop="agreementType" label="类型" width="90"/>
              <el-table-column prop="startDate" label="开始" width="100"/>
              <el-table-column prop="endDate" label="结束" width="100"/>
              <el-table-column prop="status" label="状态" width="100"/>
              <el-table-column label="操作" width="220">
                <template slot-scope="scope">
                  <el-button size="mini" @click="editAgreement(scope.row)">编辑</el-button>
                  <el-button size="mini" type="success" @click="changeAgreementStatus(scope.row,'SIGNED')">签署</el-button>
                  <el-button size="mini" type="warning" @click="changeAgreementStatus(scope.row,'EXPIRED')">到期</el-button>
                  <el-button size="mini" type="danger" @click="removeAgreement(scope.row)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>

          <!-- KPI评估 -->
          <el-tab-pane label="KPI评估" name="kpi">
            <div class="toolbar">
              <el-button type="primary" size="mini" @click.stop="openPerformanceDialog()">新增KPI</el-button>
            </div>
            <el-table :data="performances" size="small" border>
              <el-table-column prop="evaluationPeriod" label="周期" width="100"/>
              <el-table-column prop="overallScore" label="综合" width="80"/>
              <el-table-column prop="serviceQualityScore" label="服务" width="80"/>
              <el-table-column prop="deliveryTimelinessScore" label="及时" width="80"/>
              <el-table-column prop="evaluationLevel" label="等级" width="90"/>
              <el-table-column label="操作" width="160">
                <template slot-scope="scope">
                  <el-button size="mini" @click="editPerformance(scope.row)">编辑</el-button>
                  <el-button size="mini" type="danger" @click="removePerformance(scope.row)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>

          <!-- 资质审核 -->
          <el-tab-pane label="资质审核" name="application">
            <div class="toolbar">
              <el-button type="primary" size="mini" @click.stop="openApplicationDialog()">提交申请</el-button>
            </div>
            <el-table :data="applications" size="small" border>
              <el-table-column prop="applicationCode" label="申请编号" width="120"/>
              <el-table-column prop="partnerName" label="名称"/>
              <el-table-column prop="partnerType" label="类型" width="90">
                <template slot-scope="scope">{{ getTypeLabel((scope.row.partnerType && scope.row.partnerType.code) ? scope.row.partnerType.code.toLowerCase() : String(scope.row.partnerType).toLowerCase()) }}</template>
              </el-table-column>
              <el-table-column prop="status" label="状态" width="110"/>
              <el-table-column prop="createTime" label="创建时间" width="160"/>
              <el-table-column label="操作" width="220">
                <template slot-scope="scope">
                  <el-button size="mini" type="success" @click="reviewApplication(scope.row,'APPROVED')">通过</el-button>
                  <el-button size="mini" type="danger" @click="reviewApplication(scope.row,'REJECTED')">驳回</el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </el-card>

      <!-- 合同弹窗 -->
      <el-dialog title="新增/编辑合同" :visible.sync="agreementDialogVisible" width="600px">
        <el-form ref="agreementFormRef" :model="agreementForm" :rules="agreementRules" label-width="100px">
          <el-form-item label="合同编号">
            <el-input v-model="agreementForm.agreement_code" placeholder="自动或手动填写"></el-input>
          </el-form-item>
          <el-form-item label="合同名称">
            <el-input v-model="agreementForm.agreement_name"></el-input>
          </el-form-item>
          <el-form-item label="类型">
            <el-select v-model="agreementForm.agreement_type">
              <el-option label="服务" value="SERVICE"/>
              <el-option label="运输" value="TRANSPORT"/>
              <el-option label="供应" value="SUPPLY"/>
            </el-select>
          </el-form-item>
          <el-form-item label="起止日期">
            <el-date-picker v-model="agreementForm.start_date" type="date" value-format="yyyy-MM-dd" placeholder="开始" style="width:46%"/>
            <span style="display:inline-block;width:8%"></span>
            <el-date-picker v-model="agreementForm.end_date" type="date" value-format="yyyy-MM-dd" placeholder="结束" style="width:46%"/>
          </el-form-item>
          <el-form-item label="状态">
            <el-select v-model="agreementForm.status">
              <el-option label="草稿" value="DRAFT"/>
              <el-option label="待签署" value="PENDING_SIGN"/>
              <el-option label="已签署" value="SIGNED"/>
            </el-select>
          </el-form-item>
          <el-form-item label="内容">
            <el-input type="textarea" v-model="agreementForm.content" :rows="5"/>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="agreementDialogVisible=false">取消</el-button>
          <el-button type="primary" @click="submitAgreement()">保存</el-button>
        </div>
      </el-dialog>

      <!-- KPI弹窗 -->
      <el-dialog title="新增/编辑KPI" :visible.sync="performanceDialogVisible" width="600px">
        <el-form :model="performanceForm" label-width="120px">
          <el-form-item label="周期(YYYY-MM)">
            <el-input v-model="performanceForm.evaluation_period" placeholder="如 2025-08"/>
          </el-form-item>
          <el-form-item label="综合得分">
            <el-input-number v-model="performanceForm.overall_score" :min="0" :max="100"/>
          </el-form-item>
          <el-form-item label="服务质量">
            <el-input-number v-model="performanceForm.service_quality_score" :min="0" :max="100"/>
          </el-form-item>
          <el-form-item label="及时性">
            <el-input-number v-model="performanceForm.delivery_timeliness_score" :min="0" :max="100"/>
          </el-form-item>
          <el-form-item label="等级">
            <el-select v-model="performanceForm.evaluation_level">
              <el-option label="优秀" value="EXCELLENT"/>
              <el-option label="良好" value="GOOD"/>
              <el-option label="一般" value="AVERAGE"/>
              <el-option label="较差" value="POOR"/>
            </el-select>
          </el-form-item>
          <el-form-item label="评语">
            <el-input type="textarea" v-model="performanceForm.evaluation_comment" :rows="3"/>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="performanceDialogVisible=false">取消</el-button>
          <el-button type="primary" @click="submitPerformance()">保存</el-button>
        </div>
      </el-dialog>

      <!-- 资质弹窗 -->
      <el-dialog title="提交资质申请" :visible.sync="applicationDialogVisible" width="600px">
        <el-form :model="applicationForm" label-width="120px">
          <el-form-item label="申请编号">
            <el-input v-model="applicationForm.application_code"/>
          </el-form-item>
          <el-form-item label="名称">
            <el-input v-model="applicationForm.partner_name"/>
          </el-form-item>
          <el-form-item label="类型">
            <el-select v-model="applicationForm.partner_type">
              <el-option label="客户" value="CUSTOMER"/>
              <el-option label="司机" value="DRIVER"/>
              <el-option label="运营商" value="OPERATOR"/>
              <el-option label="供应商" value="SUPPLIER"/>
            </el-select>
          </el-form-item>
          <el-form-item label="联系人">
            <el-input v-model="applicationForm.contact_person"/>
          </el-form-item>
          <el-form-item label="联系电话">
            <el-input v-model="applicationForm.contact_phone"/>
          </el-form-item>
          <el-form-item label="联系邮箱">
            <el-input v-model="applicationForm.contact_email"/>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="applicationDialogVisible=false">取消</el-button>
          <el-button type="primary" @click="submitApplication()">提交</el-button>
        </div>
      </el-dialog>


    </el-card>
  </div>
</template>

<script>
import PartnerApi from '@/api/Partner'
import AgreementApi from '@/api/Agreement'
import PerformanceApi from '@/api/Performance'
import ApplicationApi from '@/api/ApplicationPartner'

export default {
  name: 'PartnerView',
  data() {
    return {
      loading: false,
      partnerId: null,
      partnerDetail: {},
      activeTab: 'agreements',
      agreements: [],
      performances: [],
      applications: [],
      typeOptions: [],
      // 合同
      agreementDialogVisible: false,
      agreementForm: { id: null, agreement_code: '', agreement_name: '', agreement_type: 'TRANSPORT', start_date: '', end_date: '', status: 'DRAFT', content: '' },
      agreementRules: {
        agreement_name: [{ required: true, message: '请填写合同名称', trigger: 'blur' }],
        agreement_type: [{ required: true, message: '请选择合同类型', trigger: 'change' }],
        start_date: [{ required: true, message: '请选择开始日期', trigger: 'change' }],
        end_date: [{ required: true, message: '请选择结束日期', trigger: 'change' }]
      },
      // KPI
      performanceDialogVisible: false,
      performanceForm: { id: null, evaluation_period: '', overall_score: null, service_quality_score: null, delivery_timeliness_score: null, evaluation_level: 'GOOD', evaluation_comment: '' },
      // 资质
      applicationDialogVisible: false,
      applicationForm: { application_code: '', partner_name: '', partner_type: '', contact_person: '', contact_phone: '', contact_email: '' }
    }
  },

  async mounted() {
    this.partnerId = this.$route.params.id
    if (this.partnerId) {
      await this.loadPartnerDetail()
    } else {
      this.$message.error('缺少合作伙伴ID参数')
      this.$router.push('/partner/list')
    }
  },

  methods: {
    // 加载合作伙伴详情
    async loadPartnerDetail() {
      this.loading = true
      try {
        const response = await PartnerApi.getPartnerDetail(this.partnerId)
        if (response.data) {
          this.partnerDetail = response.data
          await this.loadAgreements()
          await this.loadPerformances()
          try {
            await this.loadApplications()
          } catch (e) {
            console.warn('加载资质申请失败（忽略继续渲染）：', e)
            this.applications = []
          }
        } else {
          this.$message.error('获取合作伙伴信息失败')
          this.$router.push('/partner/list')
        }
      } catch (error) {
        console.error('加载合作伙伴详情失败:', error)
        if (error.response && error.response.status === 404) {
          this.$message.error('合作伙伴不存在')
        } else {
          this.$message.error('加载合作伙伴信息失败')
        }
        this.$router.push('/partner/list')
      } finally {
        this.loading = false
      }
    },


    async openAgreementDialog() {
      this.agreementForm = { id: null, agreement_code: '', agreement_name: '', agreement_type: 'TRANSPORT', start_date: '', end_date: '', status: 'DRAFT', content: '' }
      this.agreementDialogVisible = true
    },
    async editAgreement(row) {
      const typeReverse = { '服务': 'SERVICE', '运输': 'TRANSPORT', '供应': 'SUPPLY' }
      const statusReverse = { '草稿': 'DRAFT', '待签署': 'PENDING_SIGN', '已签署': 'SIGNED', '已到期': 'EXPIRED', '已终止': 'TERMINATED' }
      this.agreementForm = {
        id: row.id || null,
        agreement_code: row.agreementCode || '',
        agreement_name: row.agreementName || '',
        agreement_type: typeReverse[row.agreementType] || row.agreementType || 'TRANSPORT',
        start_date: row.startDate || '',
        end_date: row.endDate || '',
        status: statusReverse[row.status] || row.status || 'DRAFT',
        content: row.content || ''
      }
      this.agreementDialogVisible = true
    },
    async changeAgreementStatus(row, status) {
      try {
        await this.$confirm(`确认将合同【${row.agreementName || row.agreement_name}】状态变更为 ${status} ?`, '提示')
        await AgreementApi.changeStatus(row.id, status)
        this.$message.success('状态已更新')
        await this.loadAgreements()
      } catch (e) { if (e !== 'cancel') this.$message.error('操作失败') }
    },
    async removeAgreement(row) {
      try {
        await this.$confirm(`确认删除合同【${row.agreementName || row.agreement_name}】?`, '提示')
        await AgreementApi.remove(this.partnerId, row.id)
        this.$message.success('已删除')
        await this.loadAgreements()
      } catch (e) { if (e !== 'cancel') this.$message.error('删除失败') }
    },

    // ---------------- 合同 ----------------


    async removePerformance(row) {
      try {
        await this.$confirm(`确认删除该KPI记录?`, '提示')
        await PerformanceApi.remove(this.partnerId, row.id)
        this.$message.success('已删除')
        await this.loadPerformances()
      } catch (e) { if (e !== 'cancel') this.$message.error('删除失败') }
    },

    async submitAgreement() {
      try {
        // 前置校验（Element-UI）
        await new Promise((resolve, reject) => {
          if (!this.$refs.agreementFormRef) return resolve()
          this.$refs.agreementFormRef.validate(valid => valid ? resolve() : reject('校验失败'))
        })

        const f = this.agreementForm
        const payload = {
          id: f.id || undefined,
          agreementCode: f.agreement_code || undefined,
          agreementName: f.agreement_name || undefined,
          agreementType: f.agreement_type || undefined,
          startDate: f.start_date || undefined,
          endDate: f.end_date || undefined,
          status: f.status || undefined,
          content: f.content || undefined
        }
        if (!payload.agreementName) { this.$message.warning('请填写合同名称'); return }
        if (!payload.agreementType) { this.$message.warning('请选择合同类型'); return }
        if (!payload.startDate || !payload.endDate) { this.$message.warning('请选择起止日期'); return }

        if (payload.id) {
          await AgreementApi.update(this.partnerId, payload.id, payload)
        } else {
          await AgreementApi.create(this.partnerId, payload)
        }
        this.$message.success('保存成功')
        this.agreementDialogVisible = false
        await this.loadAgreements()
      } catch (e) { if (e !== 'cancel') this.$message.error('保存失败') }
    },

    async openPerformanceDialog() {
      this.performanceForm = { id: null, evaluation_period: '', overall_score: null, service_quality_score: null, delivery_timeliness_score: null, evaluation_level: 'GOOD', evaluation_comment: '' }
      this.performanceDialogVisible = true
    },
    async editPerformance(row) {
      const levelReverse = { '优秀': 'EXCELLENT', '良好': 'GOOD', '一般': 'AVERAGE', '较差': 'POOR' }
      this.performanceForm = {
        id: row.id || null,
        evaluation_period: row.evaluationPeriod || row.evaluation_period || '',
        overall_score: row.overallScore || row.overall_score || null,
        service_quality_score: row.serviceQualityScore || row.service_quality_score || null,
        delivery_timeliness_score: row.deliveryTimelinessScore || row.delivery_timeliness_score || null,
        evaluation_level: levelReverse[row.evaluationLevel] || row.evaluationLevel || 'GOOD',
        evaluation_comment: row.evaluationComment || row.evaluation_comment || ''
      }
      this.performanceDialogVisible = true
    },
    async submitPerformance() {
      try {
        const f = this.performanceForm
        const payload = {
          id: f.id || undefined,
          evaluationPeriod: f.evaluation_period || undefined,
          overallScore: f.overall_score || undefined,
          serviceQualityScore: f.service_quality_score || undefined,
          deliveryTimelinessScore: f.delivery_timeliness_score || undefined,
          evaluationLevel: f.evaluation_level || undefined,
          evaluationComment: f.evaluation_comment || undefined
        }
        if (!payload.evaluationPeriod) { this.$message.warning('请填写周期(YYYY-MM)'); return }
        if (payload.id) {
          await PerformanceApi.update(this.partnerId, payload.id, payload)
        } else {
          await PerformanceApi.create(this.partnerId, payload)
        }
        this.$message.success('保存成功')
        this.performanceDialogVisible = false
        await this.loadPerformances()
      } catch (e) { this.$message.error('保存失败') }
    },

    async openApplicationDialog() {
      this.applicationForm = { application_code: '', partner_name: this.partnerDetail.partner_name || '', partner_type: 'OPERATOR', contact_person: this.partnerDetail.contact_person || '', contact_phone: this.partnerDetail.contact_phone || '', contact_email: this.partnerDetail.contact_email || '' }
      this.applicationDialogVisible = true
    },
    async submitApplication() {
      try {
        const f = this.applicationForm
        const payload = {
          applicationCode: f.application_code || undefined,
          partnerName: f.partner_name || undefined,
          partnerType: f.partner_type || undefined,
          contactPerson: f.contact_person || undefined,
          contactPhone: f.contact_phone || undefined,
          contactEmail: f.contact_email || undefined
        }
        if (!payload.partnerName) { this.$message.warning('请填写名称'); return }
        if (!payload.partnerType) { this.$message.warning('请选择类型'); return }
        // 控制台打印便于核对（可在确认后移除）
        // console.log('submit application payload', payload)
        await ApplicationApi.submit(payload)
        this.$message.success('提交成功')
        this.applicationDialogVisible = false
        await this.loadApplications()
      } catch (e) { this.$message.error('提交失败') }
    },




    async reviewApplication(row, decision) {
      try {
        await this.$confirm(`确认将申请【${row.application_code}】审核为 ${decision}?`, '提示')
        await ApplicationApi.review(row.id, decision, '')
        this.$message.success('审核已完成')
        await this.loadApplications()
      } catch (e) { if (e !== 'cancel') this.$message.error('审核失败') }
    },

    async loadAgreements() {
      const res = await AgreementApi.page(this.partnerId, { current: 1, size: 10 })
      this.agreements = res?.data?.records || []
    },
    async loadPerformances() {
      const res = await PerformanceApi.page(this.partnerId, { current: 1, size: 10 })
      this.performances = res?.data?.records || []
    },
    async loadApplications() {
      const res = await ApplicationApi.page({ current: 1, size: 10, name: this.partnerDetail.partner_name })
      this.applications = res?.data?.records || []
    }
,
    // 获取类型标签
    getTypeLabel(type) {
      const typeMap = {
        'customer': '客户',
        'driver': '司机',
        'operator': '运营商',
        'supplier': '供应商',
        // 兼容旧值
        'carrier': '运营商'
      }
      return typeMap[type] || '未知'
    },

    getTypeTagType(type) {
      const tagMap = {
        'customer': 'success',
        'driver': 'primary',
        'operator': 'warning',
        'supplier': 'info',
        // 兼容旧值
        'carrier': 'warning'
      }
      return tagMap[type] || 'info'
    },

    // 获取等级标签
    getLevelLabel(level) {
      const levelMap = {
        'normal': '普通',
        'premium': '优质',
        'strategic': '战略'
      }
      return levelMap[level] || '未知'
    },

    getLevelTagType(level) {
      const tagMap = {
        'normal': 'info',
        'premium': 'success',
        'strategic': 'warning'
      }
      return tagMap[level] || 'info'
    },

    // 获取评级标签
    getRatingTagType(rating) {
      if (rating === 'A+') return 'success'
      if (rating === 'A') return 'primary'
      if (rating === 'A-') return 'warning'
      if (rating === 'B+') return 'warning'
      if (rating === 'B') return 'warning'
      if (rating === 'B-') return 'danger'
      if (rating === 'C') return 'danger'
      return 'info'
    },

    // 返回列表
    handleBack() {
      this.$router.push('/partner/list')
    },

    // 编辑合作伙伴
    handleEdit() {
      this.$router.push(`/partner/edit/${this.partnerId}`)
    }
  }
}
</script>

<style scoped>
.partner-view {
  padding: 20px;
}

.detail-card {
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

.section-card {
  margin-bottom: 20px;
}

.section-header {
  font-weight: bold;
  color: #303133;
}

.detail-row {
  margin-bottom: 15px;
}

.detail-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 10px;
}

.detail-item label {
  font-weight: bold;
  color: #606266;
  min-width: 120px;
  margin-right: 10px;
}

.detail-item span {
  color: #303133;
  flex: 1;
}

.detail-content {
  color: #303133;
  flex: 1;
  line-height: 1.6;
  white-space: pre-wrap;
}
</style>
