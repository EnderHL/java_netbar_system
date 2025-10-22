<template>
  <div class="page-content">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <span>区域管理</span>
          <el-button type="primary">新增区域</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="mb-4">
        <el-form-item label="区域名称">
          <el-input v-model="searchForm.zoneName" placeholder="请输入区域名称" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="zoneList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="zoneName" label="区域名称" width="150" />
        <el-table-column prop="description" label="描述" width="200" />
        <el-table-column prop="computerCount" label="电脑数量" width="120" />
        <el-table-column prop="availableCount" label="可用数量" width="120" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="editZone(scope.row)">编辑</el-button>
            <el-button size="small" type="success" @click="viewComputers(scope.row.id)">查看电脑</el-button>
            <el-button size="small" type="danger" @click="deleteZone(scope.row.id)" v-if="scope.row.computerCount === 0">删除</el-button>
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
  zoneName: ''
})

const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(100)

interface ZoneItem {
  id: number
  zoneName: string
  description: string
  computerCount: number
  availableCount: number
}

const zoneList = ref<ZoneItem[]>([])

const loadData = () => {
  // 模拟加载数据
  zoneList.value = [
    { id: 1, zoneName: '区域A', description: '大厅区域A', computerCount: 20, availableCount: 15 },
    { id: 2, zoneName: '区域B', description: '大厅区域B', computerCount: 15, availableCount: 8 },
    { id: 3, zoneName: '区域C', description: '包间区域', computerCount: 10, availableCount: 3 },
    { id: 4, zoneName: '区域D', description: 'VIP区域', computerCount: 5, availableCount: 2 },
  ]
}

const search = () => {
  // 模拟搜索
  loadData()
}

const reset = () => {
  searchForm.value = {
    zoneName: ''
  }
  loadData()
}

const editZone = (zone: ZoneItem) => {
  ElMessage.info('编辑区域: ' + zone.zoneName)
}

const viewComputers = (zoneId: number) => {
  ElMessage.info('查看区域ID: ' + zoneId + ' 的电脑列表')
}

const deleteZone = (id: number) => {
  ElMessage.info('删除区域ID: ' + id)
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