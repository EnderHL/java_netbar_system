<template>
  <div class="layout-top-bar">
    <div class="menu">
      <div class="left">
        <!-- 菜单折叠按钮 -->
        <div class="btn-box">
          <div class="btn menu-btn" @click="toggleSidebar">
            <el-icon><component :is="menuOpen ? Fold : Expand" /></el-icon>
          </div>
        </div>
        
        <!-- 刷新按钮 -->
        <div class="btn-box">
          <div class="btn refresh-btn" @click="refreshPage">
            <el-icon><RefreshRight /></el-icon>
          </div>
        </div>

        <!-- 面包屑导航 -->
        <div class="breadcrumb-wrap">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-for="(item, index) in breadcrumbItems" :key="index">
              {{ item }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
      </div>

      <div class="right">
        <!-- 全屏按钮 -->
        <div class="btn-box" @click="toggleFullScreen">
          <div class="btn screen-btn">
            <el-icon v-if="isFullscreen">
              <full-screen />
            </el-icon>
            <el-icon v-else>
              <monitor-icon />
            </el-icon>
          </div>
        </div>
        
        <!-- 通知按钮 -->
        <div class="btn-box">
          <el-dropdown>
            <div class="btn notice-btn">
              <el-icon><Bell /></el-icon>
              <span v-if="notificationCount > 0" class="badge">{{ notificationCount }}</span>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item disabled>通知中心</el-dropdown-item>
                <el-dropdown-item v-if="notificationCount === 0">暂无通知</el-dropdown-item>
                <el-dropdown-item v-else v-for="(item, index) in notifications" :key="index">
                  {{ item }}
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>

        <!-- 设置按钮 -->
        <div class="btn-box">
          <div class="btn setting-btn" @click="openSettings">
            <el-icon><Setting /></el-icon>
          </div>
        </div>

        <!-- 用户头像、菜单 -->
        <div class="user">
          <el-dropdown @command="handleUserMenuCommand">
            <div class="user-avatar">
              <img 
                :src="userInfo.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" 
                alt="用户头像"
              />
              <span class="user-name">{{ userInfo.username }}</span>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>
                  <span>个人中心</span>
                </el-dropdown-item>
                <el-dropdown-item command="settings">
                  <el-icon><Setting /></el-icon>
                  <span>账户设置</span>
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><Logout /></el-icon>
                  <span>退出登录</span>
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox } from 'element-plus'
import {
  Fold,
  Expand,
  RefreshRight,
  Monitor as MonitorIcon,
  FullScreen,
  Bell,
  Setting,
  User
} from '@element-plus/icons-vue'
import { useUserStore } from '@/store/modules/user'
import { useMenuStore } from '@/store/modules/menu'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const menuStore = useMenuStore()

// 响应式数据
const menuOpen = ref(true)
const isFullscreen = ref(false)
const notificationCount = ref(3)
const notifications = ref([
  '新用户注册成功',
  '有3台电脑需要维护',
  '系统将于今晚23:00进行维护'
])

// 用户信息
interface UserInfo {
  username: string
  avatar: string
  id?: number
  role?: string
  nickname?: string
}

const userInfo = ref<UserInfo>({
  username: '',
  avatar: ''
})

// 计算面包屑数据
const breadcrumbItems = computed(() => {
  const path = route.path
  const items = path.split('/').filter(item => item)
  const titles: string[] = []
  
  // 查找对应的菜单标题
  const findTitle = (path: string) => {
    for (const menu of menuStore.menuList) {
      if (menu.path === `/${path}`) {
        return menu.meta.title
      }
      if (menu.children) {
        const subMenu = menu.children.find((sub: any) => sub.path === `/${items[0]}/${path}`)
        if (subMenu) {
          return subMenu.meta.title
        }
      }
    }
    return path
  }
  
  items.forEach((item, index) => {
    if (index > 0) { // 跳过第一个，因为首页已经在breadcrumb中
      titles.push(findTitle(item))
    }
  })
  
  return titles
})

// 切换侧边栏
const toggleSidebar = () => {
  menuOpen.value = !menuOpen.value
  // 触发自定义事件，让父组件知道菜单状态变化
  window.dispatchEvent(new CustomEvent('toggleMenu', { detail: menuOpen.value }))
}

// 刷新页面
const refreshPage = () => {
  router.go(0)
}

// 切换全屏
const toggleFullScreen = () => {
  if (!document.fullscreenElement) {
    document.documentElement.requestFullscreen().then(() => {
      isFullscreen.value = true
    }).catch(err => {
      console.error('无法进入全屏模式:', err)
    })
  } else {
    if (document.exitFullscreen) {
      document.exitFullscreen().then(() => {
        isFullscreen.value = false
      }).catch(err => {
        console.error('无法退出全屏模式:', err)
      })
    }
  }
}

// 打开设置
const openSettings = () => {
  router.push('/settings')
}

// 处理用户菜单命令
const handleUserMenuCommand = (command: string) => {
  switch (command) {
    case 'profile':
      router.push('/user/profile')
      break
    case 'settings':
      router.push('/user/settings')
      break
    case 'logout':
      handleLogout()
      break
  }
}

// 处理退出登录
const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '退出确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 清除用户信息
    userStore.logout()
    // 跳转到登录页
    router.push('/login')
  }).catch(() => {
    // 取消操作
  })
}

// 监听全屏变化
onMounted(() => {
  document.addEventListener('fullscreenchange', () => {
    isFullscreen.value = !!document.fullscreenElement
  })
  
  // 获取用户信息
  if (userStore.userInfo) {
    const storeUserInfo = userStore.userInfo
    userInfo.value = {
      username: storeUserInfo.username || '',
      avatar: storeUserInfo.avatar || '',
      id: storeUserInfo.id,
      role: storeUserInfo.role,
      nickname: storeUserInfo.nickname
    }
  }
})
</script>

<style lang="scss" scoped>
.layout-top-bar {
  background: #fff;
  border-bottom: 1px solid var(--el-border-color);
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  position: relative;
  z-index: 100;

  .menu {
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 64px;
    padding: 0 16px;

    .left,
    .right {
      display: flex;
      align-items: center;
    }

    .left {
      .btn-box {
        margin-right: 10px;

        &:first-child .btn {
          margin-left: 0;
        }
      }

      .breadcrumb-wrap {
        margin-left: 20px;
        font-size: 14px;

        :deep(.el-breadcrumb__item__inner) {
          color: var(--el-text-color-regular);

          &:hover {
            color: var(--el-color-primary);
          }
        }

        :deep(.el-breadcrumb__item:last-child .el-breadcrumb__item__inner) {
          color: var(--el-text-color-primary);
          font-weight: 500;
        }
      }
    }

    .right {
      .btn-box {
        margin-left: 10px;

        &:first-child .btn {
          margin-right: 0;
        }
      }

      .user {
        margin-left: 20px;

        .user-avatar {
          display: flex;
          align-items: center;
          cursor: pointer;
          padding: 5px;
          border-radius: 4px;
          transition: background-color 0.2s;

          &:hover {
            background-color: var(--el-fill-color-hover);
          }

          img {
            width: 32px;
            height: 32px;
            border-radius: 50%;
            margin-right: 8px;
          }

          .user-name {
            font-size: 14px;
            color: var(--el-text-color-regular);
          }
        }
      }
    }

    .btn-box {
      .btn {
        width: 40px;
        height: 40px;
        display: flex;
        align-items: center;
        justify-content: center;
        border-radius: 4px;
        cursor: pointer;
        transition: all 0.2s;
        position: relative;

        &:hover {
          background-color: var(--el-fill-color-hover);
          color: var(--el-color-primary);
        }

        .el-icon {
          font-size: 18px;
          color: var(--el-text-color-regular);
        }

        &.notice-btn {
          .badge {
            position: absolute;
            top: 8px;
            right: 8px;
            min-width: 16px;
            height: 16px;
            padding: 0 4px;
            background-color: var(--el-color-danger);
            color: #fff;
            font-size: 12px;
            line-height: 16px;
            text-align: center;
            border-radius: 8px;
          }
        }
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .layout-top-bar {
    .menu {
      padding: 0 10px;

      .left {
        .breadcrumb-wrap {
          display: none;
        }
      }

      .right {
        .user {
          .user-name {
            display: none;
          }
        }
      }
    }
  }
}
</style>