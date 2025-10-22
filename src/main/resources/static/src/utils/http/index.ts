import axios from 'axios'
import type { AxiosResponse, InternalAxiosRequestConfig } from 'axios'
import { ElMessage } from 'element-plus'

/** 请求配置常量 */
const REQUEST_TIMEOUT = 15000

/** 创建Axios实例 */
const axiosInstance = axios.create({
  timeout: REQUEST_TIMEOUT,
  baseURL: import.meta.env.VITE_API_URL || '/api',
  withCredentials: import.meta.env.VITE_WITH_CREDENTIALS === 'true',
  validateStatus: (status) => status >= 200 && status < 300
})

/** 请求拦截器 */
axiosInstance.interceptors.request.use(
  (request: InternalAxiosRequestConfig) => {
    // 添加token
    const token = localStorage.getItem('token')
    if (token) {
      request.headers.set('Authorization', `Bearer ${token}`)
    }
    
    return request
  },
  (error) => {
    ElMessage.error('请求配置错误')
    return Promise.reject(error)
  }
)

/** 响应拦截器 */
axiosInstance.interceptors.response.use(
  (response: AxiosResponse<any>) => {
    return response.data
  },
  (error) => {
    if (error.response?.status === 401) {
      ElMessage.error('请先登录')
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      window.location.href = '/login'
    } else {
      ElMessage.error(error.response?.data?.message || '请求失败')
    }
    return Promise.reject(error)
  }
)

/** 请求方法封装 */
export default {
  get<T = any>(url: string, params?: any) {
    return axiosInstance.get<T, T>(url, { params })
  },
  
  post<T = any>(url: string, data?: any) {
    return axiosInstance.post<T, T>(url, data)
  },
  
  put<T = any>(url: string, data?: any) {
    return axiosInstance.put<T, T>(url, data)
  },
  
  delete<T = any>(url: string, params?: any) {
    return axiosInstance.delete<T, T>(url, { params })
  }
}