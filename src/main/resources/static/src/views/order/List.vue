<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>订单管理</span>
          <div class="header-actions">
            <el-date-picker
              v-model="dateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              style="width: 250px; margin-right: 10px"
            />
            <el-button type="primary" @click="exportData">导出数据</el-button>
          </div>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="订单号">
          <el-input v-model="searchForm.orderId" placeholder="请输入订单号" />
        </el-form-item>
        <el-form-item label="用户姓名">
          <el-input v-model="searchForm.username" placeholder="请输入用户姓名" />
        </el-form-item>
        <el-form-item label="订单状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态">
            <el-option label="待支付" value="pending" />
            <el-option label="已支付" value="paid" />
            <el-option label="已完成" value="completed" />
            <el-option label="已取消" value="cancelled" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="orderList" style="width: 100%">
        <el-table-column prop="orderId" label="订单号" width="180" />
        <el-table-column prop="username" label="用户姓名" width="120" />
        <el-table-column prop="computerId" label="电脑编号" width="120" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="scope">
            <span class="text-danger">¥{{ scope.row.amount }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="hours" label="时长(小时)" width="120" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="viewOrder(scope.row)">查看</el-button>
            <el-button size="small" type="danger" @click="cancelOrder(scope.row.orderId)" v-if="scope.row.status === 'pending'">取消</el-button>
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

const dateRange = ref([])
const searchForm = ref({
  orderId: '',
  username: '',
  status: ''
})

const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)
interface OrderItem {
  orderId: string
  username: string
  computerId: string
  amount: number
  hours: number
  status: 'pending' | 'paid' | 'completed' | 'cancelled'
  createTime: string
}

const orderList = ref<OrderItem[]>([])

const loadData = () => {
  // 模拟加载数据
  orderList.value = [
    { orderId: '2024010001', username: 'user1', computerId: 'PC001', amount: 20, hours: 2, status: 'paid', createTime: '2024-01-01 10:00:00' },
    { orderId: '2024010002', username: 'user2', computerId: 'PC002', amount: 30, hours: 3, status: 'completed', createTime: '2024-01-01 11:00:00' },
    { orderId: '2024010003', username: 'user3', computerId: 'PC003', amount: 15, hours: 1.5, status: 'pending', createTime: '2024-01-01 12:00:00' },
    { orderId: '2024010004', username: 'user4', computerId: 'PC004', amount: 40, hours: 4, status: 'cancelled', createTime: '2024-01-01 13:00:00' },
    { orderId: '2024010005', username: 'user5', computerId: 'PC005', amount: 25, hours: 2.5, status: 'completed', createTime: '2024-01-01 14:00:00' },
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, string> = {
    pending: 'warning',
    paid: 'info',
    completed: 'success',
    cancelled: 'danger'
  }
  return typeMap[status] || 'default'
}

const getStatusText = (status: string) => {
  const textMap: Record<string, string> = {
    pending: '待支付',
    paid: '已支付',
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
    orderId: '',
    username: '',
    status: ''
  }
  dateRange.value = []
  loadData()
}

const exportData = () => {
  ElMessage.success('导出成功')
}

const viewOrder = (order: any) => {
  ElMessage.info('查看订单号: ' + order.orderId)
}

const cancelOrder = (orderId: string) => {
  ElMessage.info('取消订单号: ' + orderId)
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

.header-actions {
  display: flex;
  align-items: center;
}

.table-footer {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.text-danger {
  color: #f56c6c;
}
</style>