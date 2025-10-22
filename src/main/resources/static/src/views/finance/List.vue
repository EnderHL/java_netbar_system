<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>财务记录</span>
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
      <el-table :data="financeData" style="width: 100%">
        <el-table-column prop="id" label="订单号" width="180" />
        <el-table-column prop="type" label="交易类型" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.type === 'income' ? 'success' : 'danger'">
              {{ scope.row.type === 'income' ? '收入' : '支出' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="amount" label="金额" width="120" align="right">
          <template #default="{ row }">
            <span :class="row.type === 'income' ? 'text-success' : 'text-danger'">
              {{ row.type === 'income' ? '+' : '-' }}{{ row.amount }}
             </span>
          </template>
        </el-table-column>
        <el-table-column prop="user" label="用户" width="150" />
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="createTime" label="交易时间" width="180" />
        <el-table-column label="操作" width="120">
          <template #default>
            <el-button size="small" type="primary">查看</el-button>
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
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)
interface FinanceItem {
  id: string
  type: 'income' | 'expense'
  amount: number
  user: string
  description: string
  createTime: string
}

const financeData = ref<FinanceItem[]>([])

const loadData = () => {
  // 模拟加载数据
  financeData.value = [
    { id: '2024010001', type: 'income', amount: 100, user: 'user1', description: '上网费用', createTime: '2024-01-01 10:00:00' },
    { id: '2024010002', type: 'income', amount: 150, user: 'user2', description: '上网费用', createTime: '2024-01-01 11:30:00' },
    { id: '2024010003', type: 'expense', amount: 50, user: 'admin', description: '零食购买', createTime: '2024-01-01 14:00:00' },
    { id: '2024010004', type: 'income', amount: 200, user: 'user3', description: '上网费用', createTime: '2024-01-01 16:00:00' },
    { id: '2024010005', type: 'income', amount: 120, user: 'user4', description: '上网费用', createTime: '2024-01-01 18:30:00' },
  ]
}

const exportData = () => {
  ElMessage.success('导出成功')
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

.text-success {
  color: #67c23a;
}

.text-danger {
  color: #f56c6c;
}
</style>