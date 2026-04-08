<template>
  <div class="block">
    <el-timeline>
      <el-timeline-item
        v-for="(item,index) of timeline"
        :key="index"
        :timestamp="item.createTime"
        placement="top"
      >
        <el-card>
          <p>
            <el-icon class="el-icon-link" />
            {{ $t('table.loginLog.requestIp') }}：{{ item.requestIp }}
          </p>
          <p>
            <el-icon class="el-icon-location-outline" />
            {{ $t('table.loginLog.location') }}：{{ item.location }}
          </p>
          <p>
            <el-icon class="el-icon-bangzhu" />
            {{ $t('table.loginLog.browser') }}：{{ item.browser }}
          </p>
          <p>
            <el-icon class="el-icon-monitor" />
            {{ $t('table.loginLog.operatingSystem') }}：{{ item.operatingSystem }}
          </p>
        </el-card>
      </el-timeline-item>
    </el-timeline>
  </div>
</template>

<script>
import loginLogApi from '@/api/LoginLog.js'
export default {
  props: {
    user: {
      type: Object,
      default: () => {
        return {}
      }
    }
  },
  data() {
    return {
      timeline: []
    }
  },
  mounted() {
    // 只有在有有效用户ID时才调用API
    if (this.user && this.user.id) {
      this.getTimeLine()
    }
  },
  methods: {
    getTimeLine() {
      // 再次检查用户ID
      if (!this.user || !this.user.id) {
        this.timeline = []
        return
      }
      
      loginLogApi
        .page({ current: 1, size: 10, userId: this.user.id })
        .then(response => {
          const res = response.data
          if (res && res.data && res.data.records) {
            this.timeline = res.data.records
          } else {
            this.timeline = []
          }
        })
        .catch(error => {
          console.warn('获取登录日志失败:', error)
          // 如果API不存在，设置空数据，不影响用户体验
          this.timeline = []
        })
    }
  }
}
</script>
<style lang="scss" scoped>
.el-card.is-always-shadow {
  box-shadow: none;
}
.el-card {
  border: 1px solid #f1f1f1;
  border-radius: 2px;
}
</style>
