<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>用户资料</span>
        </div>
      </template>
      <el-form label-position="left" label-width="80px" class="profile-form">
        <el-form-item label="用户名">
          <el-input v-model="userInfo.username" disabled />
        </el-form-item>
        <el-form-item label="角色">
          <el-input v-model="userInfo.role" disabled />
        </el-form-item>
        <el-form-item label="状态">
          <el-input v-model="userInfo.status" disabled />
        </el-form-item>
        <el-form-item label="创建时间">
          <el-input v-model="userInfo.createTime" disabled />
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'

const userInfo = ref({
  username: '',
  role: '',
  status: '',
  createTime: ''
})

onMounted(() => {
  // 模拟获取用户信息
  userInfo.value = {
    username: 'admin',
    role: '管理员',
    status: '正常',
    createTime: '2024-01-01 10:00:00'
  }
})
</script>

<style scoped>
.page-content {
  padding: 20px;
  min-height: calc(100vh - 60px);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.profile-form {
  margin-top: 20px;
}
</style>