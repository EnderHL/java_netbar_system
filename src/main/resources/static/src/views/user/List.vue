<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>用户管理</span>
          <el-button type="primary">新增用户</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="用户名">
          <el-input v-model="searchForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="searchForm.role" placeholder="请选择角色">
            <el-option label="管理员" value="admin" />
            <el-option label="普通用户" value="user" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="userList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" width="180" />
        <el-table-column prop="email" label="邮箱" width="200" />
        <el-table-column prop="role" label="角色" width="120" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-switch v-model="scope.row.status" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="editUser(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteUser(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="table-footer">
        <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const searchForm = ref({
  username: '',
  role: ''
})

const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)
interface UserItem {
  id: number
  username: string
  email: string
  role: string
  status: boolean
  createTime: string
}

const userList = ref<UserItem[]>([])

const loadData = () => {
  // 模拟加载数据
  userList.value = [
    { id: 1, username: 'admin', email: 'admin@example.com', role: '管理员', status: true, createTime: '2024-01-01 10:00:00' },
    { id: 2, username: 'user1', email: 'user1@example.com', role: '普通用户', status: true, createTime: '2024-01-02 10:00:00' },
    { id: 3, username: 'user2', email: 'user2@example.com', role: '普通用户', status: true, createTime: '2024-01-03 10:00:00' },
    { id: 4, username: 'user3', email: 'user3@example.com', role: '普通用户', status: false, createTime: '2024-01-04 10:00:00' },
    { id: 5, username: 'user4', email: 'user4@example.com', role: '普通用户', status: true, createTime: '2024-01-05 10:00:00' },
  ]
}

const search = () => {
  // 模拟搜索
  loadData()
}

const reset = () => {
  searchForm.value = {
    username: '',
    role: ''
  }
  loadData()
}

const editUser = (user: any) => {
  // 编辑用户
  ElMessage.info('编辑用户: ' + user.username)
}

const deleteUser = (id: number) => {
  // 删除用户
  ElMessage.info('删除用户ID: ' + id)
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
  loadData()
}

const handleCurrentChange = (val: number) => {
  pageNum.value = val
  loadData()
}

onMounted(() => {
  loadData()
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

.table-footer {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>