<template>
  <div :class="{'has-logo':showLogo}" class="sidebar-container">
    <logo v-if="showLogo" :collapse="isCollapse" />
    <el-scrollbar wrap-class="scrollbar-wrapper">
      <!-- 调试信息 -->
      <div v-if="!userRoutes || userRoutes.length === 0" style="color: white; padding: 20px; text-align: center;">
        暂无菜单数据
        <br>
        <small>Routes: {{ userRoutes ? userRoutes.length : 'undefined' }}</small>
      </div>
      

      
      <el-menu
        v-else
        :default-active="activeMenu"
        :collapse="isCollapse"
        :background-color="variables.menuBg"
        :text-color="variables.menuText"
        :unique-opened="true"
        :active-text-color="variables.menuActiveText"
        :collapse-transition="true"
        mode="vertical"
      >
        <sidebar-item
          v-for="route in userRoutes"
          :key="route.path"
          :item="route"
          :base-path="route.path"
        />
      </el-menu>
    </el-scrollbar>
  </div>
</template>

<script>
import Logo from './Logo'
import SidebarItem from './SidebarItem'
import variables from '@/styles/variables.scss'

export default {
  components: { SidebarItem, Logo },
  computed: {
    activeMenu() {
      const route = this.$route
      const { meta, path } = route
      if (meta.activeMenu) {
        return meta.activeMenu
      }
      return path
    },
    showLogo() {
      return this.$store.state.setting.sidebarLogo
    },
    variables() {
      return variables
    },
    isCollapse() {
      return !this.$store.state.setting.sidebar.opened
    },
    userRoutes() {
      const routes = this.$store.state.account.routes
      if (!routes || routes.length === 0) {
        return []
      }
      
      // 使用正式的路由数据，但确保每个路由都有正确的meta信息
      const processedRoutes = routes.map(route => {
        if (route.meta && route.meta.title) {
          return route
        } else {
          // 如果没有meta信息，添加默认值
          return {
            ...route,
            meta: {
              title: route.name || '未命名',
              icon: 'el-icon-document'
            }
          }
        }
      })
      
      return processedRoutes
    }
  }
}
</script>
