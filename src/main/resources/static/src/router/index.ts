import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import { useUserStore } from '../store/modules/user'
import { ElMessage } from 'element-plus'

// 路由配置
const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    meta: { title: '登录' },
    component: () => import('../views/auth/login/index.vue'),
  },
  {
    path: '/',
    component: () => import('../views/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: '/dashboard',
        name: 'Dashboard',
        meta: { 
          title: '首页',
          requiresAuth: true,
          keepAlive: true
        },
        component: () => import('../views/index/Dashboard.vue'),
      },
      {
        path: '/computer/list',
        name: 'ComputerList',
        meta: { 
          title: '电脑列表',
          requiresAuth: true
        },
        component: () => import('../views/computer/List.vue'),
      },
      {
        path: '/computer/zone',
        name: 'ComputerZone',
        meta: { 
          title: '区域管理',
          requiresAuth: true
        },
        component: () => import('../views/computer/Zone.vue'),
      },
      {
        path: '/user',
        name: 'User',
        meta: { 
          title: '用户管理',
          requiresAuth: true
        },
        component: () => import('../views/user/List.vue'),
      },
      {
        path: '/reservation',
        name: 'Reservation',
        meta: { 
          title: '预约管理',
          requiresAuth: true
        },
        component: () => import('../views/reservation/List.vue'),
      },
      {
        path: '/order',
        name: 'Order',
        meta: { 
          title: '订单管理',
          requiresAuth: true
        },
        component: () => import('../views/order/List.vue'),
      },
      {
        path: '/finance',
        name: 'Finance',
        meta: { 
          title: '财务管理',
          requiresAuth: true
        },
        component: () => import('../views/finance/List.vue'),
      },
      {
        path: '/user/profile',
        name: 'UserProfile',
        meta: { 
          title: '个人中心',
          requiresAuth: true
        },
        component: () => import('../views/user/Profile.vue'),
      },
      {
        path: '/settings',
        name: 'Settings',
        meta: { 
          title: '系统设置',
          requiresAuth: true
        },
        component: () => import('../views/system/Settings.vue'),
      },
    ],
  },
  // 404页面
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    meta: { title: '页面不存在' },
    component: () => import('../views/exception/404.vue'),
  },
]

// 创建路由实例
const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((_from, to, next) => {
  // 设置页面标题
  document.title = `${to.meta.title || '网吧管理系统'}`
  
  const userStore = useUserStore()
  const token = userStore.token
  
  // 排除登录页面
  if (to.path === '/login') {
    if (token) {
      next('/')
    } else {
      next()
    }
    return
  }
  
  // 需要登录的页面
  if (to.meta.requiresAuth && !token) {
    ElMessage.warning('请先登录')
    next('/login')
    return
  }
  
  next()
})

export default router