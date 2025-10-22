<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>预约管理</span>
          <el-button type="primary">新增预约</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="用户姓名">
          <el-input v-model="searchForm.username" placeholder="请输入用户姓名" />
        </el-form-item>
        <el-form-item label="预约状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态">
            <el-option label="待使用" value="pending" />
            <el-option label="使用中" value="using" />
            <el-option label="已完成" value="completed" />
            <el-option label="已取消" value="cancelled" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="reservationList" style="width: 100%">
        <el-table-column prop="id" label="预约ID" width="120" />
        <el-table-column prop="username" label="用户姓名" width="120" />
        <el-table-column prop="computerId" label="电脑编号" width="120" />
        <el-table-column prop="startTime" label="开始时间" width="180" />
        <el-table-column prop="endTime" label="结束时间" width="180" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="viewReservation(scope.row)">查看</el-button>
            <el-button size="small" type="danger" @click="cancelReservation(scope.row.id)" v-if="scope.row.status === 'pending'">取消</el-button>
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
  status: ''
})

const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)
interface ReservationItem {
  id: number
  username: string
  computerId: string
  startTime: string
  endTime: string
  status: 'pending' | 'using' | 'completed' | 'cancelled'
}

const reservationList = ref<ReservationItem[]>([])

const loadData = () => {
  // 模拟加载数据
  reservationList.value = [
    { id: 1, username: 'user1', computerId: 'PC001', startTime: '2024-01-01 10:00:00', endTime: '2024-01-01 12:00:00', status: 'pending' },
    { id: 2, username: 'user2', computerId: 'PC002', startTime: '2024-01-01 11:00:00', endTime: '2024-01-01 13:00:00', status: 'using' },
    { id: 3, username: 'user3', computerId: 'PC003', startTime: '2024-01-01 09:00:00', endTime: '2024-01-01 11:00:00', status: 'completed' },
    { id: 4, username: 'user4', computerId: 'PC004', startTime: '2024-01-01 14:00:00', endTime: '2024-01-01 16:00:00', status: 'pending' },
    { id: 5, username: 'user5', computerId: 'PC005', startTime: '2024-01-01 13:00:00', endTime: '2024-01-01 15:00:00', status: 'cancelled' },
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, string> = {
    pending: 'info',
    using: 'success',
    completed: 'primary',
    cancelled: 'danger'
  }
  return typeMap[status] || 'default'
}

const getStatusText = (status: string) => {
  const textMap: Record<string, string> = {
    pending: '待使用',
    using: '使用中',
    completed: '已完成',
    cancelled: '已取消'
  }
  return textMap[status] || status
}

const search = () => {
  // 模拟搜索
  loadData()
}

const reset = () => {
  searchForm.value = {
    username: '',
    status: ''
  }
  loadData()
}

const viewReservation = (reservation: any) => {
  ElMessage.info('查看预约ID: ' + reservation.id)
}

const cancelReservation = (id: number) => {
  ElMessage.info('取消预约ID: ' + id)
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