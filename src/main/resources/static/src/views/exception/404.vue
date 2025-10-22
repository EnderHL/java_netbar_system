<template>
  <div class="exception-container">
    <div class="exception-content">
      <div class="exception-icon">
        <el-icon class="icon-404"><WarningFilled /></el-icon>
      </div>
      <div class="exception-text">
        <h1>404</h1>
        <p>抱歉，您访问的页面不存在</p>
        <el-button type="primary" @click="goHome" class="mt-4">返回首页</el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { WarningFilled } from '@element-plus/icons-vue'

const router = useRouter()

const goHome = () => {
  router.push('/')
}
</script>

<style lang="scss" scoped>
.exception-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  background-color: var(--el-bg-color);
}

.exception-content {
  text-align: center;
  padding: 40px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.exception-icon {
  margin-bottom: 20px;

  .icon-404 {
    font-size: 80px;
    color: var(--el-color-warning);
  }
}

.exception-text h1 {
  font-size: 60px;
  font-weight: 700;
  color: var(--el-text-color-primary);
  margin: 0 0 16px 0;
}

.exception-text p {
  font-size: 16px;
  color: var(--el-text-color-secondary);
  margin-bottom: 24px;
}
</style>