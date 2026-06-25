<template>
  <div class="page-container">
    <div class="search-bar">
      <el-select v-model="searchCustomerId" placeholder="按客户筛选" clearable filterable
                 @change="fetchData" style="width: 200px">
        <el-option v-for="c in customers" :key="c.id" :label="c.name" :value="c.id" />
      </el-select>
      <el-select v-model="searchStatus" placeholder="任务状态" clearable
                 @change="fetchData" style="width: 150px; margin-left: 10px">
        <el-option label="待办" :value="0" />
        <el-option label="已完成" :value="1" />
        <el-option label="已取消" :value="2" />
      </el-select>
      <el-button type="primary" @click="handleAdd" style="margin-left: 10px">新增任务</el-button>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading" style="margin-top: 15px">
      <template #empty>
        <div class="empty-state">这里是沟通任务页面，您可以安排客户跟进任务并设置提醒时间</div>
      </template>
      <el-table-column prop="taskTitle" label="任务标题" min-width="150" />
      <el-table-column prop="taskDescription" label="任务描述" min-width="200" show-overflow-tooltip />
      <el-table-column prop="scheduledTime" label="计划时间" width="170" />
      <el-table-column prop="reminderTime" label="提醒时间" width="170" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag v-if="row.status === 0" type="warning">待办</el-tag>
          <el-tag v-else-if="row.status === 1" type="success">已完成</el-tag>
          <el-tag v-else type="info">已取消</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="280" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button v-if="row.status === 0" size="small" type="success"
                     @click="handleComplete(row)">完成</el-button>
          <el-button v-if="row.status === 0" size="small" type="warning"
                     @click="handleCancel(row)">取消</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      v-model:current-page="page"
      v-model:page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next"
      @current-change="fetchData"
      style="margin-top: 15px; justify-content: flex-end"
    />

    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="550px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="关联客户" prop="customerId">
          <el-select v-model="form.customerId" placeholder="请选择客户" filterable>
            <el-option v-for="c in customers" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="任务标题" prop="taskTitle">
          <el-input v-model="form.taskTitle" />
        </el-form-item>
        <el-form-item label="任务描述" prop="taskDescription">
          <el-input v-model="form.taskDescription" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="计划时间" prop="scheduledTime">
          <el-date-picker v-model="form.scheduledTime" type="datetime" placeholder="选择计划时间"
                          value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="提醒时间" prop="reminderTime">
          <el-date-picker v-model="form.reminderTime" type="datetime" placeholder="选择提醒时间（可选）"
                          value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

const loading = ref(false)
const saving = ref(false)
const tableData = ref([])
const customers = ref([])
const searchCustomerId = ref('')
const searchStatus = ref('')
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('新增任务')
const formRef = ref(null)
const form = reactive({
  id: null,
  customerId: null,
  taskTitle: '',
  taskDescription: '',
  scheduledTime: '',
  reminderTime: ''
})
const rules = {
  customerId: [{ required: true, message: '请选择客户', trigger: 'change' }],
  taskTitle: [{ required: true, message: '请输入任务标题', trigger: 'blur' }],
  scheduledTime: [{ required: true, message: '请选择计划时间', trigger: 'change' }]
}

const fetchCustomers = async () => {
  const res = await request.get('/customer/list', { params: { page: 1, pageSize: 9999 } })
  customers.value = res.data.records
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await request.get('/task/list', {
      params: {
        page: page.value, pageSize: pageSize.value,
        customerId: searchCustomerId.value || undefined,
        status: searchStatus.value !== '' ? searchStatus.value : undefined
      }
    })
    tableData.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增任务'
  Object.assign(form, {
    id: null, customerId: null, taskTitle: '',
    taskDescription: '', scheduledTime: '', reminderTime: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑任务'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  saving.value = true
  try {
    if (form.id) {
      await request.put('/task', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/task', form)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    fetchData()
  } finally {
    saving.value = false
  }
}

const handleComplete = async (row) => {
  await request.put('/task/status/' + row.id, null, { params: { status: 1 } })
  ElMessage.success('任务已完成')
  fetchData()
}

const handleCancel = async (row) => {
  await request.put('/task/status/' + row.id, null, { params: { status: 2 } })
  ElMessage.success('任务已取消')
  fetchData()
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该任务吗？', '提示', { type: 'warning' }).then(async () => {
    await request.delete('/task/' + row.id)
    ElMessage.success('删除成功')
    fetchData()
  })
}

onMounted(() => {
  fetchCustomers()
  fetchData()
})
</script>

<style scoped>
.page-container {
  background: #fff;
  padding: 20px;
  border-radius: 4px;
}
.search-bar {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 5px;
}
</style>
