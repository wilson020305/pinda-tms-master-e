<template>
  <div class="login-container">
    <el-form
      ref="loginForm"
      :model="loginForm"
      :rules="rules"
      autocomplete="off"
      class="login-form"
      label-position="left"
    >
      <div class="title-container">
        <img src="../../assets/logo1.png" />
      </div>
      <span v-if="login.type === 'up'">
        <el-form-item v-show="isMultiTenant" prop="tenant">
          <el-input
            ref="tenant"
            v-model="loginForm.tenant"
            :placeholder="$t('login.tenant')"
            autocomplete="off"
            name="tenant"
            prefix-icon="el-icon-user"
            type="text"
            style="width:300px"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>
        <el-form-item prop="username" style="width:255px">
          <el-input
            ref="username"
            v-model="loginForm.username"
            :placeholder="$t('login.username')"
            autocomplete="off"
            name="username"
            prefix-icon="el-icon-user"
            type="text"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>
        <el-form-item prop="password" style="width:255px">
          <el-input
            ref="password"
            v-model="loginForm.password"
            :placeholder="$t('login.password')"
            :show-password="true"
            autocomplete="off"
            name="password"
            prefix-icon="el-icon-key"
            type="password"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>
        <div class="quick-login-title">快速选择角色账号</div>
        <ul class="quick-login-roles">
          <li v-for="account in quickRoleAccounts" :key="account.role">
            <el-button
              size="mini"
              plain
              @click="fillQuickLogin(account)"
            >{{ account.name }}一键填充</el-button>
          </li>
        </ul>
        <!-- 验证码功能已注释掉
        <el-form-item class="code-input" prop="code">
          <el-input
            ref="code"
            v-model="loginForm.code"
            :placeholder="$t('login.code')"
            autocomplete="off"
            name="code"
            prefix-icon="el-icon-lock"
            style="width: 70%"
            type="text"
            @keyup.enter.native="handleLogin"
          />
        </el-form-item>
        <img :src="imageCode" alt="codeImage" class="code-image" @click="getCodeImage" />
        -->
        <el-button
          :loading="loading"
          style="width:100%;margin-bottom:14px;background-image: linear-gradient(to right, #D92E2C,#F86E2B);border:0px"
          type="primary"
          @click.native.prevent="handleLogin"
        >{{ $t("login.logIn") }}</el-button>

      </span>
      <span v-if="login.type === 'social'">
        {{ $t("login.chooseToSignIn") }}
        <div>
          <template v-for="(l, index) in logo">
            <div :key="index" class="logo-wrapper">
              <img
                :class="{ radius: l.radius }"
                :src="resolveLogo(l.img)"
                alt
                @click="socialLogin(l.name)"
              />
            </div>
          </template>
        </div>
      </span>
      <span v-if="login.type === 'bind'" style="margin-top: -1rem">
        <el-tabs v-model="tabActiveName" @tab-click="handleTabClick">
          <el-tab-pane :label="$t('common.bindLogin')" name="bindLogin">
            <el-form-item prop="bindAccount">
              <el-input
                ref="bindAccount"
                v-model="loginForm.bindAccount"
                :placeholder="$t('login.account')"
                autocomplete="off"
                name="bindAccount"
                prefix-icon="el-icon-user"
                type="text"
              />
            </el-form-item>
            <el-form-item prop="bindPassword">
              <el-input
                ref="bindPassword"
                v-model="loginForm.bindPassword"
                :placeholder="$t('login.password')"
                :show-password="true"
                autocomplete="off"
                name="bindPassword"
                prefix-icon="el-icon-key"
                type="password"
              />
            </el-form-item>
            <el-button
              :loading="loading"
              style="width:100%;margin-bottom:14px;"
              type="primary"
              @click.native.prevent="bindLogin"
            >{{ $t("common.bindLogin") }}</el-button>
          </el-tab-pane>
          <el-tab-pane :label="$t('common.signLogin')" name="signLogin">
            <el-form-item prop="signAccount">
              <el-input
                ref="signAccount"
                v-model="loginForm.signAccount"
                :placeholder="$t('login.account')"
                autocomplete="off"
                name="signAccount"
                prefix-icon="el-icon-user"
                type="text"
              />
            </el-form-item>
            <el-form-item prop="signPassword">
              <el-input
                ref="signPassword"
                v-model="loginForm.signPassword"
                :placeholder="$t('login.password')"
                :show-password="true"
                autocomplete="off"
                name="signPassword"
                prefix-icon="el-icon-key"
                type="password"
              />
            </el-form-item>
            <el-button
              :loading="loading"
              style="width:100%;margin-bottom:14px;"
              type="primary"
              @click.native.prevent="signLogin"
            >{{ $t("common.signLogin") }}</el-button>
          </el-tab-pane>
        </el-tabs>
      </span>
      <!--<el-dropdown class="login-type" placement="top-end">-->
      <!--<span class="el-dropdown-link">-->
      <!--<el-link type="primary">{{ $t("login.ortherLoginType") }}</el-link>-->
      <!--</span>-->
      <!--<el-dropdown-menu slot="dropdown">-->
      <!--<el-dropdown-item-->
      <!--:disabled="login.type === 'up'"-->
      <!--@click.native="login.type = 'up'"-->
      <!--&gt;{{ $t("login.type.up") }}</el-dropdown-item-->
      <!--&gt;-->
      <!--<el-dropdown-item-->
      <!--:disabled="login.type === 'social'"-->
      <!--@click.native="login.type = 'social'"-->
      <!--&gt;{{ $t("login.type.social") }}</el-dropdown-item-->
      <!--&gt;-->
      <!--</el-dropdown-menu>-->
      <!--</el-dropdown>-->
    </el-form>
  </div>
</template>

<script>
import db from '@/utils/localstorage'
import { normalizeRole, ROLE_CODES } from '@/config/roles'
import { getRolePermissions } from '@/config/permissions'

export default {
  name: 'Login',
  data() {
    return {
      //是否启用多租户
      isMultiTenant:
        process.env.VUE_APP_IS_MULTI_TENANT === 'true' ? true : false,
      tabActiveName: 'bindLogin',
      login: {
        type: 'up'
      },
      logo: [
        { img: 'gitee.png', name: 'gitee', radius: true },
        { img: 'github.png', name: 'github', radius: true },
        { img: 'tencent_cloud.png', name: 'tencent_cloud', radius: true },
        { img: 'qq.png', name: 'qq', radius: false },
        { img: 'dingtalk.png', name: 'dingtalk', radius: true },
        { img: 'microsoft.png', name: 'microsoft', radius: false }
      ],
      loginForm: {
        username: '',
        password: '',
        tenant: '0000',
        // code: '', // 验证码字段已注释掉
        bindAccount: '',
        bindPassword: '',
        signAccount: '',
        signPassword: ''
      },
      rules: {
        username: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'blur'
        },
        tenant: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'blur'
        },
        password: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'blur'
        },
        // 验证码验证规则已注释掉
        // code: {
        //   required: true,
        //   message: this.$t('rules.require'),
        //   trigger: 'blur'
        // },
        bindAccount: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'blur'
        },
        bindPassword: {
          required: true,
          message: this.$t('rules.require'),
          trigger: 'blur'
        },
        signAccount: [
          {
            required: true,
            message: this.$t('rules.require'),
            trigger: 'blur'
          },
          {
            min: 4,
            max: 10,
            message: this.$t('rules.range4to10'),
            trigger: 'blur'
          }
        ],
        signPassword: [
          {
            required: true,
            message: this.$t('rules.require'),
            trigger: 'blur'
          },
          {
            min: 6,
            max: 20,
            message: this.$t('rules.range6to20'),
            trigger: 'blur'
          }
        ]
      },
      authUser: null,
      loading: false,
      showDialog: false,
      redirect: undefined,
      otherQuery: {},
      // randomId: randomNum(24, 16), // 验证码随机ID已注释掉
      // imageCode: '', // 验证码图片已注释掉
      page: {
        width: window.screen.width * 0.5,
        height: window.screen.height * 0.5
      },
      quickRoleAccounts: [
        { username: 'fleet_dispatcher', password: '123456', name: '运力调度专员', role: ROLE_CODES.ROLE_FLEET_DISPATCHER },
        { username: 'recon_settlement', password: '123456', name: '对账结算专员', role: ROLE_CODES.ROLE_RECON_SETTLEMENT },
        { username: 'customer_partner_ops', password: '123456', name: '客户与伙伴专员', role: ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS },
        { username: 'masterdata_admin', password: '123456', name: '主数据管理员', role: ROLE_CODES.ROLE_MASTERDATA_ADMIN },
        { username: 'ops_analyst', password: '123456', name: '运营分析主管', role: ROLE_CODES.ROLE_OPS_ANALYST },
        { username: 'iam_admin', password: '123456', name: 'IAM权限管理员', role: ROLE_CODES.ROLE_IAM_ADMIN },
        { username: 'platform_super_admin', password: '123456', name: '平台超级管理员', role: ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN }
      ]
    }
  },
  created() {},
  mounted() {
    db.clear()
    // this.getCodeImage() // 验证码获取已注释掉
  },
  destroyed() {
    window.removeEventListener('message', this.resolveSocialLogin)
  },
  methods: {
    // 验证码获取方法已注释掉
    // getCodeImage() {
    //   loginApi
    //     .getCaptcha(this.randomId)
    //     .then(response => {
    //       const res = response.data
    //       if (res.byteLength <= 100) {
    //         this.$message({
    //           message: this.$t('tips.systemError'),
    //       type: 'error'
    //     })
    //   }
    //   return (
    //     'data:image/png;base64,' +
    //     btoa(
    //       new Uint8Array(res).reduce(
    //         (data, byte) => data + String.fromCharCode(byte),
    //         ''
    //       )
    //     )
    //   )
    // })
    // .then(res => {
    //   this.imageCode = res
    // })
    // .catch(e => {
    //   if (e.toString().indexOf('429') !== -1) {
    //     this.$message({
    //       message: this.$t('tips.tooManyRequest'),
    //       type: 'error'
    //     })
    //   } else {
    //     this.$message({
    //       message: this.$t('tips.getCodeImageFailed'),
    //       type: 'error'
    //     })
    //   }
    // })
    // },

    handleTabClick(tab) {
      this.tabActiveName = tab.name
    },
    resolveLogo(logo) {
      return require(`@/assets/logo/${logo}`)
    },
    socialLogin(oauthType) {
      this.$message.info(`已切换为纯前端登录模式，${oauthType} 登录已模拟`)
    },
    resolveSocialLogin(e) {
      const data = e.data
      const that = this
      if (data.message === 'not_bind') {
        that.login.type = 'bind'
        const authUser = data.data
        that.authUser = authUser
        that
          .$confirm(
            that.$t('common.current') +
            authUser.source +
            that.$t('common.socialAccount') +
            authUser.nickname +
            that.$t('common.socialTips'),
            that.$t('common.tips'),
            {
              confirmButtonText: that.$t('common.signLogin'),
              cancelButtonText: that.$t('common.bindLogin'),
              type: 'warning'
            }
          )
          .then(() => {
            that.tabActiveName = 'signLogin'
          })
          .catch(() => {
            that.tabActiveName = 'bindLogin'
          })
      } else if (data.message === 'social_login_success') {
        that.saveLoginData(data.data)
        that.getUserDetailInfo()
        that.loginSuccessCallback(data.account)
      } else {
        // do nothing
      }
    },
    bindLogin() {
      let account_c = false
      let password_c = false
      this.$refs.loginForm.validateField('bindAccount', e => {
        if (!e) {
          account_c = true
        }
      })
      this.$refs.loginForm.validateField('bindPassword', e => {
        if (!e) {
          password_c = true
        }
      })
      if (account_c && password_c) {
        this.loading = true
        const bindAccount = this.loginForm.bindAccount
        this.mockLoginByAccount(bindAccount)
      }
    },
    signLogin() {
      let account_c = false
      let password_c = false
      this.$refs.loginForm.validateField('signAccount', e => {
        if (!e) {
          account_c = true
        }
      })
      this.$refs.loginForm.validateField('signPassword', e => {
        if (!e) {
          password_c = true
        }
      })
      if (account_c && password_c) {
        this.loading = true
        const signAccount = this.loginForm.signAccount
        this.mockLoginByAccount(signAccount)
      }
    },
    fillQuickLogin(account) {
      this.loginForm.username = account.username
      this.loginForm.password = account.password
      this.$nextTick(() => {
        if (this.$refs.loginForm) {
          this.$refs.loginForm.clearValidate(['username', 'password'])
        }
      })
    },
    handleLogin() {
      // 检查用户名为空
      if (!this.loginForm.username || this.loginForm.username.trim() === '') {
        this.$message({
          message: '请输入用户名',
          type: 'warning'
        })
        return
      }

      // 检查密码为空
      if (!this.loginForm.password || this.loginForm.password.trim() === '') {
        this.$message({
          message: '请输入密码',
          type: 'warning'
        })
        return
      }

      this.loading = true

      // 🎯 模拟登录账户 - 用于前端测试
      const testAccounts = this.quickRoleAccounts

      const testAccount = testAccounts.find(account =>
        account.username === this.loginForm.username &&
        account.password === this.loginForm.password
      )

      if (testAccount) {
        this.mockLogin(testAccount.username, testAccount.name, testAccount.role)
        return
      }
      const raw = this.loginForm.username.toLowerCase()
      const role = raw.includes('platform') ? ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN
        : raw.includes('iam') ? ROLE_CODES.ROLE_IAM_ADMIN
          : raw.includes('recon') ? ROLE_CODES.ROLE_RECON_SETTLEMENT
            : raw.includes('customer') ? ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS
              : raw.includes('master') ? ROLE_CODES.ROLE_MASTERDATA_ADMIN
                : raw.includes('analyst') ? ROLE_CODES.ROLE_OPS_ANALYST
                  : ROLE_CODES.ROLE_FLEET_DISPATCHER
      const roleNameMap = {
        [ROLE_CODES.ROLE_FLEET_DISPATCHER]: '运力调度专员',
        [ROLE_CODES.ROLE_RECON_SETTLEMENT]: '对账结算专员',
        [ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS]: '客户与伙伴专员',
        [ROLE_CODES.ROLE_MASTERDATA_ADMIN]: '主数据管理员',
        [ROLE_CODES.ROLE_OPS_ANALYST]: '运营分析主管',
        [ROLE_CODES.ROLE_IAM_ADMIN]: 'IAM权限管理员',
        [ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN]: '平台超级管理员'
      }
      const name = roleNameMap[role] || '运力调度专员'
      this.mockLogin(this.loginForm.username, name, role)
    },
    mockLoginByAccount(account) {
      const raw = (account || '').toLowerCase()
      const role = raw.includes('platform') ? ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN
        : raw.includes('iam') ? ROLE_CODES.ROLE_IAM_ADMIN
          : raw.includes('recon') ? ROLE_CODES.ROLE_RECON_SETTLEMENT
            : raw.includes('customer') ? ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS
              : raw.includes('master') ? ROLE_CODES.ROLE_MASTERDATA_ADMIN
                : raw.includes('analyst') ? ROLE_CODES.ROLE_OPS_ANALYST
                  : ROLE_CODES.ROLE_FLEET_DISPATCHER
      const roleNameMap = {
        [ROLE_CODES.ROLE_FLEET_DISPATCHER]: '运力调度专员',
        [ROLE_CODES.ROLE_RECON_SETTLEMENT]: '对账结算专员',
        [ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS]: '客户与伙伴专员',
        [ROLE_CODES.ROLE_MASTERDATA_ADMIN]: '主数据管理员',
        [ROLE_CODES.ROLE_OPS_ANALYST]: '运营分析主管',
        [ROLE_CODES.ROLE_IAM_ADMIN]: 'IAM权限管理员',
        [ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN]: '平台超级管理员'
      }
      const name = roleNameMap[role] || '运力调度专员'
      this.mockLogin(account || 'fleet_dispatcher', name, role)
    },
    mockLogin(username, name, role) {
      const token = {
        token: 'mock-jwt-token-' + Date.now(),
        expire: 7200
      }
      const user = {
        id: 1,
        username,
        name,
        role,
        avatar: 'https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif'
      }
      this.saveLoginData(token)
      this.saveUserInfo(user)
      this.$message({
        message: `欢迎 ${name}！正在跳转...`,
        type: 'success'
      })
      setTimeout(() => {
        this.loading = false
        this.$router.push({ path: this.redirect || '/dashboard' })
      }, 600)
    },
    saveLoginData(token) {
      this.$store.commit('account/setTenant', this.loginForm.tenant)
      this.$store.commit('account/setToken', token.token)
      const current = new Date()
      const expireTime = current.setTime(
        current.getTime() + 1000 * token.expire
      )
      this.$store.commit('account/setExpireTime', expireTime)
    },
    saveUserInfo(user, permissionsList = []) {
      this.$store.commit('account/setUser', user)
      const rawRole = user?.role || user?.roleCode || user?.roleName || user?.userRole || (user?.account === 'admin' || user?.username === 'admin' ? 'admin' : '')
      const role = normalizeRole(rawRole)
      const finalPermissions = Array.isArray(permissionsList) && permissionsList.length > 0
        ? permissionsList
        : getRolePermissions(role)
      this.$store.commit('account/setPermissions', finalPermissions)
      this.$store.commit('account/setUserRole', role)
      this.$store.dispatch('account/syncAccessByRole', { role })
    },
    loginSuccessCallback(user) {
      console.log('登录成功回调:', user)
      // 登录成功后的回调，记录登录日志，最后登录时间等
      // 暂时注释掉有问题的枚举接口调用
      // this.$get(`system/user/success/${user.username}`).catch((e) => { console.log(e) })
      
      // 可以在这里添加其他登录成功后的逻辑
      // 比如获取用户信息、权限等
    }
  }
}
</script>

<style lang="scss">
$bg: #283443;
$light_gray: #fff;
$cursor: #555;

@supports (-webkit-mask: none) and (not (cater-color: $cursor)) {
  .login-container .el-input input {
    color: $cursor;
  }
}
/* reset element-ui css */
.login-container {
  .el-input {
    display: inline-block;
    input {
      background: transparent;
      border: 0;
      -webkit-appearance: none;
      border-radius: 0;
      color: #000000;
      height: 28px;
      caret-color: $cursor;

      &:-webkit-autofill {
        box-shadow: 0 0 0 1000px $bg inset !important;
        -webkit-text-fill-color: $cursor !important;
      }
    }
  }

  .el-form-item {
    border: 1px solid #dedede;
    border-radius: 2px;
    color: #454545;
    transition: all 0.3s;
    &:hover {
      border-color: #57a3f3;
    }
  }
}
</style>
<style lang="scss" scoped>
$bg: #2d3a4b;
$dark_gray: #aaa;
$light_gray: #eee;

.login-container {
  background: url(../../assets/background.png) 60% no-repeat;
  // background-color: #2d3a4b;
  background-size: cover;
  width: 65%;
  height: 100vh;
  .login-info {
    position: absolute;
    left: 15%;
    top: 44%;
    margin-top: -100px;
    color: #fff;
    .title {
      font-size: 1.8rem;
      font-weight: 600;
    }
    .sub-title {
      font-size: 1.5rem;
      margin: 0.3rem 0 0.7rem 1rem;
    }
    .desc {
      font-size: 0.96rem;
      line-height: 1.9rem;
    }
  }
  .login-form {
    position: absolute;
    top: 50%;
    left: 80%;
    margin: -180px 0 0 -160px;
    width: 320px;
    height: 440px;
    padding: 36px;
    background: #fff;
    border-radius: 3px;
    .code-input {
      width: 50%;
      display: inline-block;
      vertical-align: middle;
    }
    .code-image {
      display: inline-block;
      vertical-align: top;
      cursor: pointer;
    }
    .quick-login-title {
      font-size: 12px;
      color: #606266;
      margin-bottom: 8px;
    }
    .quick-login-roles {
      display: flex;
      flex-wrap: wrap;
      gap: 8px;
      margin-bottom: 12px;
      list-style: none;
      padding: 0;
      li {
        margin: 0;
      }
    }
    .login-type {
      text-align: right;
      display: inline-block;
      width: 100%;
    }
    .logo-wrapper {
      display: inline-block;
      margin: 10px 0;
      img {
        width: 1.9rem;
        display: inline-block;
        margin: 0.8rem 0.8rem -0.8rem 0.8rem;
        cursor: pointer;
        &.radius {
          border-radius: 50%;
        }
      }
    }
  }
  .login-footer {
    position: fixed;
    bottom: 1rem;
    width: 100%;
    text-align: center;
    color: white;
    font-size: 0.85rem;
    line-height: 1rem;
    height: 1rem;
  }
  .tips {
    font-size: 14px;
    color: #fff;
    margin-bottom: 10px;

    span {
      &:first-of-type {
        margin-right: 16px;
      }
    }
  }

  .title-container {
    position: relative;
    margin-bottom: 20px;
    .title {
      font-size: 20px;
      color: rgba(0, 0, 0, 0.85);
      margin: 0 auto 40px auto;
      text-align: center;
      font-weight: bold;
    }

    .set-language {
      color: #aaa;
      position: absolute;
      top: 3px;
      font-size: 18px;
      right: 0;
      cursor: pointer;
    }
  }

  .thirdparty-button {
    position: absolute;
    right: 0;
    bottom: 6px;
  }

  @media only screen and (max-width: 470px) {
    .thirdparty-button {
      display: none;
    }
  }

  @media screen and (max-width: 1100px) {
    .login-info {
      left: 8%;
    }
  }

  @media screen and (max-width: 970px) {
    .login-form {
      left: 50%;
    }
    .login-info {
      display: none;
    }
  }
}
</style>
