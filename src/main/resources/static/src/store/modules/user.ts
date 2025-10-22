import { ref, reactive } from 'vue'
import type { Api } from '../../types/api'
import { login as loginApi, getUserInfo } from '../../api/auth'
import { ElMessage } from 'element-plus'

// 用户状态管理
export function useUserStore() {
  // 响应式状态
  const token = ref<string>('')
  const userInfo = reactive<Api.Auth.UserInfo>({
    id: 0,
    username: '',
    role: ''
  })
  const isLogin = ref(false)
  
  // 初始化 - 从localStorage恢复状态
  const init = () => {
    const savedToken = localStorage.getItem('token')
    const savedUserInfo = localStorage.getItem('userInfo')
    
    if (savedToken) {
      token.value = savedToken
      isLogin.value = true
      
      if (savedUserInfo) {
        Object.assign(userInfo, JSON.parse(savedUserInfo))
      }
    }
  }
  
  // 设置token
  const setToken = (newToken: string) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }
  
  // 设置用户信息
  const setUserInfo = (info: Api.Auth.UserInfo) => {
    Object.assign(userInfo, info)
    localStorage.setItem('userInfo', JSON.stringify(info))
    isLogin.value = true
  }
  
  // 执行登录
  const login = async (username: string, password: string) => {
    try {
      const response = await loginApi({ username, password })
      
      if (response.token) {
        setToken(response.token)
        
        // 如果响应中包含userInfo，直接使用
        if (response.userInfo) {
          setUserInfo(response.userInfo)
        } else {
          // 否则获取用户信息
          const info = await getUserInfo()
          setUserInfo(info)
        }
        
        ElMessage.success('登录成功')
        return true
      }
      
      ElMessage.error('登录失败，未获取到token')
      return false
    } catch (error) {
      ElMessage.error('登录失败，请检查用户名和密码')
      return false
    }
  }
  
  // 登出
  const logout = () => {
    token.value = ''
    Object.assign(userInfo, { id: 0, username: '', role: '' })
    isLogin.value = false
    
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    
    ElMessage.success('已退出登录')
  }
  
  // 初始化
  init()
  
  return {
    token,
    userInfo,
    isLogin,
    setToken,
    setUserInfo,
    login,
    logout
  }
}