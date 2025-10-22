<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>系统设置</span>
        </div>
      </template>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="基础设置">
          <el-form label-position="left" label-width="100px">
            <el-form-item label="系统名称">
              <el-input v-model="basicSettings.systemName" />
            </el-form-item>
            <el-form-item label="系统描述">
              <el-input v-model="basicSettings.description" type="textarea" :rows="3" />
            </el-form-item>
            <el-form-item label="是否开放注册">
              <el-switch v-model="basicSettings.allowRegister" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="安全设置">
          <el-form label-position="left" label-width="100px">
            <el-form-item label="登录失败次数限制">
              <el-input-number v-model="securitySettings.maxLoginAttempts" :min="1" :max="10" />
            </el-form-item>
            <el-form-item label="会话超时时间(分钟)">
              <el-input-number v-model="securitySettings.sessionTimeout" :min="5" :max="1440" />
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>
      <div class="form-actions">
        <el-button type="primary" @click="saveSettings">保存设置</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const activeTab = ref('0')
const basicSettings = ref({
  systemName: '电竞馆管理系统',
  description: '现代化的电竞馆管理平台',
  allowRegister: true
})

const securitySettings = ref({
  maxLoginAttempts: 5,
  sessionTimeout: 30
})

const saveSettings = () => {
  // 模拟保存设置
  ElMessage.success('设置已保存')
}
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

.form-actions {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>