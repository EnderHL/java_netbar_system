<template>
  <div class="layout-sidebar" :class="{ 'menu-collapsed': !menuOpen }">
    <div class="menu-left" :class="menuOpen ? 'menu-open' : 'menu-close'">
      <el-scrollbar style="height: calc(100vh - 10px)">
        <div class="header" @click="navigateToHome">
          <div class="logo">
            <el-icon><Setting /></el-icon>
          </div>
          <p :style="{ opacity: menuOpen ? 1 : 0, transition: 'opacity 0.3s' }">
            网吧管理系统
          </p>
        </div>

        <el-menu
          :collapse="!menuOpen"
          :default-active="routerPath"
          :unique-opened="true"
          :background-color="'#001529'"
          :text-color="'#fff'"
          :active-text-color="'#409eff'"
          :collapse-transition="false"
          @select="handleMenuSelect"
        >
          <template v-for="menu in menuList" :key="menu.path">
            <!-- 有子菜单 -->
            <el-sub-menu v-if="menu.children && menu.children.length > 0" :index="menu.path">
              <template #title>
                <el-icon><component :is="menu.meta.icon" /></el-icon>
                <span>{{ menu.meta.title }}</span>
              </template>
              <template v-for="subMenu in menu.children" :key="subMenu.path">
                <el-menu-item :index="subMenu.path">
                  <el-icon v-if="subMenu.meta.icon"><component :is="subMenu.meta.icon" /></el-icon>
                  <span>{{ subMenu.meta.title }}</span>
                </el-menu-item>
              </template>
            </el-sub-menu>
            <!-- 无子菜单 -->
            <el-menu-item v-else :index="menu.path">
              <el-icon><component :is="menu.meta.icon" /></el-icon>
              <span>{{ menu.meta.title }}</span>
            </el-menu-item>
          </template>
        </el-menu>
      </el-scrollbar>

      <div class="menu-toggle" @click="toggleMenu">
        <el-icon v-if="menuOpen">
          <arrow-left />
        </el-icon>
        <el-icon v-else>
          <arrow-right />
        </el-icon>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { 
  Setting, 
  HomeFilled, 
  Monitor, 
  UserFilled, 
  Ticket, 
  Calendar, 
  Management, 
  ArrowLeft, 
  ArrowRight,
  Cpu,
  Wallet
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const menuOpen = ref(true)

// 菜单数据
const menuList = ref([
  {
    path: '/dashboard',
    meta: {
      title: '首页',
      icon: HomeFilled
    }
  },
  {
    path: '/computer',
    meta: {
      title: '电脑管理',
      icon: Cpu
    },
    children: [
      {
        path: '/computer/list',
        meta: {
          title: '电脑列表',
          icon: Monitor
        }
      },
      {
        path: '/computer/zone',
        meta: {
          title: '区域管理',
          icon: Management
        }
      }
    ]
  },
  {
    path: '/user',
    meta: {
      title: '用户管理',
      icon: UserFilled
    }
  },
  {
    path: '/reservation',
    meta: {
      title: '预约管理',
      icon: Calendar
    }
  },
  {
    path: '/order',
    meta: {
      title: '订单管理',
      icon: Ticket
    }
  },
  {
    path: '/finance',
    meta: {
      title: '财务管理',
      icon: Wallet
    }
  }
])

// 路由路径
const routerPath = computed(() => {
  const path = route.path
  // 如果是子路由，返回完整路径，否则返回当前路径
  const currentMenu = menuList.value.find(menu => 
    menu.children && menu.children.some(subMenu => subMenu.path === path)
  )
  return currentMenu ? path : path
})

// 处理菜单选择
const handleMenuSelect = (key: string) => {
  router.push(key)
}

// 切换菜单显示状态
const toggleMenu = () => {
  menuOpen.value = !menuOpen.value
}

// 导航到首页
const navigateToHome = () => {
  router.push('/dashboard')
}
</script>

<style lang="scss" scoped>
.layout-sidebar {
  height: 100vh;
  transition: width 0.3s ease;
  background: #001529;
  overflow: hidden;

  &.menu-collapsed {
    width: 54px;
  }

  .menu-left {
    height: 100%;
    transition: width 0.3s ease;

    &.menu-open {
      width: 220px;
    }

    &.menu-close {
      width: 54px;
    }

    .header {
      display: flex;
      align-items: center;
      padding: 0 16px;
      height: 64px;
      cursor: pointer;

      .logo {
        display: flex;
        align-items: center;
        justify-content: center;
        width: 32px;
        height: 32px;
        background: #409eff;
        border-radius: 4px;
        margin-right: 10px;

        el-icon {
          color: #fff;
          font-size: 20px;
        }
      }

      p {
        color: #fff;
        font-size: 18px;
        font-weight: 600;
        white-space: nowrap;
      }
    }

    :deep(.el-menu) {
      border-right: none;
      height: calc(100vh - 130px);
      overflow: hidden;

      .el-menu-item {
        transition: background-color 0.2s;
        height: 50px;
        line-height: 50px;
        padding: 0 20px;

        &:hover {
          background-color: rgba(255, 255, 255, 0.1);
        }

        &.is-active {
          background-color: rgba(64, 158, 255, 0.2);
          color: #409eff;
        }

        .el-icon {
          margin-right: 10px;
        }
      }

      .el-sub-menu__title {
        height: 50px;
        line-height: 50px;
        transition: background-color 0.2s;

        &:hover {
          background-color: rgba(255, 255, 255, 0.1);
        }

        .el-icon {
          margin-right: 10px;
        }
      }

      .el-sub-menu .el-menu {
        background-color: #000c17;

        .el-menu-item {
          height: 45px;
          line-height: 45px;
          padding: 0 30px;
          font-size: 14px;
        }
      }
    }

    .menu-toggle {
      position: absolute;
      bottom: 20px;
      left: 50%;
      transform: translateX(-50%);
      width: 40px;
      height: 40px;
      background: rgba(255, 255, 255, 0.1);
      border-radius: 4px;
      display: flex;
      align-items: center;
      justify-content: center;
      cursor: pointer;
      transition: all 0.3s;

      &:hover {
        background: rgba(255, 255, 255, 0.2);
      }

      .el-icon {
        color: #fff;
        font-size: 16px;
      }
    }
  }
}
</style>