import request from '../utils/http'
import type { Api } from '../types/api'

/**
 * 登录
 * @param params 登录参数
 * @returns 登录响应
 */
export function login(params: Api.Auth.LoginParams) {
  return request.post<Api.Auth.LoginResponse>('/auth/login', params)
}

/**
 * 获取用户信息
 * @returns 用户信息
 */
export function getUserInfo() {
  return request.get<Api.Auth.UserInfo>('/user/info')
}

/**
 * 登出
 */
export function logout() {
  return request.post('/auth/logout')
}