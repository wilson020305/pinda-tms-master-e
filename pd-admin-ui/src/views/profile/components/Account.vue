<template>
  <el-form
    ref="form"
    :model="formUser"
    :rules="rules"
    class="form"
    label-position="right"
    label-width="80px"
  >
    <el-form-item :label="$t('table.user.name')" prop="name">
      <el-input v-model="formUser.name" />
    </el-form-item>
    <el-form-item :label="$t('table.user.email')" prop="email">
      <el-input v-model="formUser.email" />
    </el-form-item>
    <el-form-item :label="$t('table.user.mobile')" prop="mobile">
      <el-input v-model="formUser.mobile" />
    </el-form-item>
    <el-form-item :label="$t('table.user.sex')" prop="sexCode">
      <el-select v-model="formUser.sexCode" placeholder value>
        <el-option v-for="(item, key, index) in enums.Sex" :key="index" :label="item" :value="key" />
      </el-select>
    </el-form-item>
    <el-form-item :label="$t('table.user.workDescribe')" prop="workDescribe">
      <el-input v-model="formUser.workDescribe" rows="3" type="textarea" />
    </el-form-item>
    <el-form-item>
      <el-button plain type="primary" @click="submit">{{ $t('common.edit') }}</el-button>
    </el-form-item>
  </el-form>
</template>

<script>
import { validMobile } from '@/utils/my-validate'
import userApi from '@/api/User.js'

export default {
  components: {},
  props: {
    user: {
      type: Object,
      default: () => {
        return {
          name: '',
          email: ''
        }
      }
    }
  },
  data() {
    return {
      formUser: {
        name: '',
        email: '',
        mobile: '',
        sexCode: '',
        workDescribe: ''
      },
      rules: {
        name: { required: true, message: this.$t('rules.require'), trigger: 'blur' },
        email: {
          type: 'email',
          message: this.$t('rules.email'),
          trigger: 'blur'
        },
        mobile: {
          validator: (rule, value, callback) => {
            if (value !== '' && !validMobile(value)) {
              callback(this.$t('rules.mobile'))
            } else {
              callback()
            }
          },
          trigger: 'blur'
        },
        sexCode: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'change'
        },
        workDescribe: { max: 255, message: this.$t('tips.workDescribeTooLong'), trigger: 'blur' }
      }
    }
  },
  computed: {
    enums() {
      return this.$store.state.common.enums
    }
  },
  watch: {
    user: {
      immediate: true,
      deep: true,
      handler(val) {
        const u = val || {}
        this.formUser = {
          name: u.name || '',
          email: u.email || '',
          mobile: u.mobile || '',
          sexCode: u.sex && u.sex.code ? u.sex.code : '',
          workDescribe: u.workDescribe || ''
        }
      }
    }
  },
  methods: {
    submit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const payload = {
            ...this.user,
            ...this.formUser,
            sex: this.formUser.sexCode ? { code: this.formUser.sexCode } : null
          }
          delete payload.sexCode
          payload.account = null
          payload.status = null
          payload.avatar = null

          userApi.update({ ...payload }).then(response => {
            const res = response.data
            if (res.isSuccess) {
              this.$message({
                message: this.$t('tips.updateSuccess'),
                type: 'success'
              })
            }
            this.$store.commit('account/setUser', payload)
            this.$emit('update:user', payload)
          })
        } else {
          return false
        }
      })
    }
  }
}
</script>
<style lang="scss" scoped>
.form {
  padding: 10px 0 0 0;
}
</style>
