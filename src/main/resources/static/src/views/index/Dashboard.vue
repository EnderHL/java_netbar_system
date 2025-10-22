<template>
  <div class="page-content">
    <div class="welcome-card">
      <h1>欢迎使用网吧管理系统</h1>
      <p>这是您的管理控制台，您可以在这里查看系统概览和管理各项功能。</p>
    </div>
    
    <div class="user-info">
      <el-card shadow="hover">
        <template #header>
          <div class="card-header">
            <span>用户信息</span>
          </div>
        </template>
        <div class="user-details">
          <el-avatar :size="60" src="https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png"></el-avatar>
          <div class="user-meta">
            <h3>{{ username }}</h3>
            <p>{{ role }}</p>
            <p>上次登录时间：{{ lastLoginTime }}</p>
          </div>
        </div>
      </el-card>
    </div>
    
    <div class="stats-section">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card">
            <div class="stat-content">
              <div class="stat-number">{{ totalComputers }}</div>
              <div class="stat-label">电脑总数</div>
            </div>
            <div class="stat-icon">
              <el-icon><Monitor /></el-icon>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card">
            <div class="stat-content">
              <div class="stat-number">{{ onlineComputers }}</div>
              <div class="stat-label">在线电脑</div>
            </div>
            <div class="stat-icon online">
              <el-icon><Cpu /></el-icon>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card">
            <div class="stat-content">
              <div class="stat-number">{{ totalUsers }}</div>
              <div class="stat-label">注册用户</div>
            </div>
            <div class="stat-icon user">
              <el-icon><User /></el-icon>
            </div>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card shadow="hover" class="stat-card">
            <div class="stat-content">
              <div class="stat-number">{{ todayRevenue }}</div>
              <div class="stat-label">今日收入</div>
            </div>
            <div class="stat-icon revenue">
              <el-icon><Wallet /></el-icon>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { Monitor, Cpu, User, Wallet } from '@element-plus/icons-vue'
import { useUserStore } from '@/store/modules/user'

const userStore = useUserStore()

// 用户信息
const username = ref('管理员')
const role = ref('系统管理员')
const lastLoginTime = ref('2024-01-15 10:30:45')

// 统计数据
const totalComputers = ref(50)
const onlineComputers = ref(38)
const totalUsers = ref(256)
const todayRevenue = ref('¥1,258.00')

onMounted(() => {
  // 从store获取用户信息
  if (userStore.userInfo) {
    username.value = userStore.userInfo.username || '管理员'
    role.value = userStore.userInfo.role || '系统管理员'
  }
})
</script>

<style scoped>
.welcome-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 40px;
  border-radius: 8px;
  margin-bottom: 24px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.welcome-card h1 {
  margin: 0 0 12px 0;
  font-size: 32px;
  font-weight: 600;
}

.welcome-card p {
  margin: 0;
  font-size: 16px;
  opacity: 0.9;
}

.user-info {
  margin-bottom: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.user-details {
  display: flex;
  align-items: center;
  padding: 10px 0;
}

.user-meta {
  margin-left: 20px;
}

.user-meta h3 {
  margin: 0 0 4px 0;
  font-size: 20px;
  font-weight: 600;
}

.user-meta p {
  margin: 4px 0;
  color: #606266;
  font-size: 14px;
}

.stats-section {
  margin-top: 24px;
}

.stat-card {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  transition: transform 0.2s, box-shadow 0.2s;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.1);
}

.stat-content {
  flex: 1;
}

.stat-number {
  font-size: 28px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 8px;
}

.stat-label {
  font-size: 14px;
  color: #606266;
}

.stat-icon {
  width: 48px;
  height: 48px;
  background: #f0f9eb;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #67c23a;
  font-size: 24px;
}

.stat-icon.online {
  background: #ecf5ff;
  color: #409eff;
}

.stat-icon.user {
  background: #fdf6ec;
  color: #e6a23c;
}

.stat-icon.revenue {
  background: #fef0f0;
  color: #f56c6c;
}
</style>