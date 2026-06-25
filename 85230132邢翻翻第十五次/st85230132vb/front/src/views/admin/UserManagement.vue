<template>
  <div class="page-container">
    <el-table :data="tableData" border stripe v-loading="loading">
      <template #empty>
        <div class="empty-state">这里是用户管理页面，管理员可以在此查看和管理所有注册用户</div>
      </template>
      <el-table-column prop="username" label="用户名" width="150" />
      <el-table-column prop="email" label="邮箱" width="200" />
      <el-table-column prop="phone" label="手机号" width="150" />
      <el-table-column label="角色" width="100">
        <template #default="{ row }">
          <el-tag :type="row.role === 'ADMIN' ? 'danger' : 'primary'">
            {{ row.role === 'ADMIN' ? '管理员' : '普通用户' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="注册时间" width="170" />
      <el-table-column label="操作" fixed="right" min-width="150">
        <template #default="{ row }">
          <el-button v-if="row.status === 1" size="small" type="warning"
                     @click="handleToggleStatus(row)">禁用</el-button>
          <el-button v-if="row.status === 0" size="small" type="success"
                     @click="handleToggleStatus(row)">启用</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/api/request'

const loading = ref(false)
const tableData = ref([])

const fetchData = async () => {
  loading.value = true
  try {
    const res = await request.get('/admin/users')
    tableData.value = res.data
  } finally {
    loading.value = false
  }
}

const handleToggleStatus = (row) => {
  const newStatus = row.status === 1 ? 0 : 1
  const action = newStatus === 0 ? '禁用' : '启用'
  ElMessageBox.confirm(`确定要${action}用户「${row.username}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.put('/admin/users/' + row.id + '/status', null, { params: { status: newStatus } })
      ElMessage.success(`${action}成功`)
      fetchData()
    })
}

onMounted(fetchData)
</script>

<style scoped>
.page-container {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
}
</style>
