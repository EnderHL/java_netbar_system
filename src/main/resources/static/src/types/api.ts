// API类型定义
export namespace Api {
  export namespace Auth {
    export interface LoginParams {
      username: string
      password: string
    }
    
    export interface LoginResponse {
      token: string
      userInfo: UserInfo
    }
    
    export interface UserInfo {
      id: number
      username: string
      role: string
      nickname?: string
      avatar?: string
    }
  }
}