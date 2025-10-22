<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>电脑管理</span>
          <el-button type="primary">新增电脑</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="电脑编号">
          <el-input v-model="searchForm.computerId" placeholder="请输入电脑编号" />
        </el-form-item>
        <el-form-item label="区域">
          <el-select v-model="searchForm.zoneId" placeholder="请选择区域">
            <el-option label="区域A" value="1" />
            <el-option label="区域B" value="2" />
            <el-option label="区域C" value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态">
            <el-option label="空闲" value="idle" />
            <el-option label="使用中" value="using" />
            <el-option label="维护中" value="maintenance" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="computerList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="computerId" label="电脑编号" width="120" />
        <el-table-column prop="zoneId" label="区域ID" width="100" />
        <el-table-column prop="zoneName" label="区域名称" width="120" />
        <el-table-column prop="ipAddress" label="IP地址" width="150" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="lastUsedTime" label="最后使用时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="editComputer(scope.row)">编辑</el-button>
            <el-button size="small" type="success" @click="changeStatus(scope.row)" v-if="scope.row.status !== 'using'">
              {{ scope.row.status === 'idle' ? '开始维护' : '结束维护' }}
            </el-button>
            <el-button size="small" type="danger" @click="deleteComputer(scope.row.id)">删除</el-button>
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
  computerId: '',
  zoneId: '',
  status: ''
})

const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)

interface ComputerItem {
  id: number
  computerId: string
  zoneId: number
  zoneName: string
  ipAddress: string
  status: 'idle' | 'using' | 'maintenance'
  lastUsedTime: string
}

const computerList = ref<ComputerItem[]>([])

const loadData = () => {
  // 模拟加载数据
  computerList.value = [
    { id: 1, computerId: 'PC001', zoneId: 1, zoneName: '区域A', ipAddress: '192.168.1.101', status: 'idle', lastUsedTime: '2024-01-01 10:00:00' },
    { id: 2, computerId: 'PC002', zoneId: 1, zoneName: '区域A', ipAddress: '192.168.1.102', status: 'using', lastUsedTime: '2024-01-01 11:00:00' },
    { id: 3, computerId: 'PC003', zoneId: 2, zoneName: '区域B', ipAddress: '192.168.1.103', status: 'idle', lastUsedTime: '2024-01-01 09:00:00' },
    { id: 4, computerId: 'PC004', zoneId: 2, zoneName: '区域B', ipAddress: '192.168.1.104', status: 'maintenance', lastUsedTime: '2024-01-01 08:00:00' },
    { id: 5, computerId: 'PC005', zoneId: 3, zoneName: '区域C', ipAddress: '192.168.1.105', status: 'idle', lastUsedTime: '2024-01-01 12:00:00' },
  ]
}

const getStatusType = (status: string) => {
  const typeMap: Record<string, string> = {
    idle: 'success',
    using: 'info',
    maintenance: 'warning'
  }
  return typeMap[status] || 'default'
}

const getStatusText = (status: string) => {
  const textMap: Record<string, string> = {
    idle: '空闲',
    using: '使用中',
    maintenance: '维护中'
  }
  return textMap[status] || status
}

const search = () => {
  // 模拟搜索
  loadData()
}

const reset = () => {
  searchForm.value = {
    computerId: '',
    zoneId: '',
    status: ''
  }
  loadData()
}

const editComputer = (computer: ComputerItem) => {
  ElMessage.info('编辑电脑: ' + computer.computerId)
}

const changeStatus = (computer: ComputerItem) => {
  const newStatus = computer.status === 'idle' ? 'maintenance' : 'idle'
  ElMessage.info(`电脑 ${computer.computerId} 状态变更为: ${getStatusText(newStatus)}`)
}

const deleteComputer = (id: number) => {
  ElMessage.info('删除电脑ID: ' + id)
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