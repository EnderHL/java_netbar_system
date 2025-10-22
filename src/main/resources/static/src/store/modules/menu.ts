import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { HomeFilled, Monitor, UserFilled, Ticket, Calendar, Management, Cpu, Wallet } from '@element-plus/icons-vue'

export const useMenuStore = defineStore('menu', () => {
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

  // 获取所有菜单项（扁平化）
  const allMenuItems = computed(() => {
    const items: any[] = []
    
    const flattenMenus = (menus: any[]) => {
      menus.forEach(menu => {
        items.push(menu)
        if (menu.children && menu.children.length > 0) {
          flattenMenus(menu.children)
        }
      })
    }
    
    flattenMenus(menuList.value)
    return items
  })

  // 根据路径获取菜单信息
  const getMenuByPath = (path: string) => {
    return allMenuItems.value.find(item => item.path === path)
  }

  // 根据路径获取面包屑数据
  const getBreadcrumbByPath = (path: string) => {
    const breadcrumb: any[] = []
    
    // 查找当前路径的菜单
    const currentMenu = getMenuByPath(path)
    if (currentMenu) {
      breadcrumb.push(currentMenu)
      
      // 查找父菜单
      for (const menu of menuList.value) {
        if (menu.children && menu.children.some((child: any) => child.path === path)) {
          breadcrumb.unshift(menu)
          break
        }
      }
    }
    
    return breadcrumb
  }

  return {
    menuList,
    allMenuItems,
    getMenuByPath,
    getBreadcrumbByPath
  }
})