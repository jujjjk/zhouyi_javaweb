<template>
  <div class="page-container">
    <div class="search-bar">
      <el-select v-model="selectedCustomerId" placeholder="请选择客户" filterable
                 @change="fetchData" style="width: 250px">
        <el-option v-for="c in customers" :key="c.id" :label="c.name" :value="c.id" />
      </el-select>
      <el-button type="primary" @click="handleAdd" :disabled="!selectedCustomerId" style="margin-left: 10px">
        新增日志
      </el-button>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading" style="margin-top: 15px">
      <template #empty>
        <div class="empty-state">这里是沟通记录页面，您可以查看和记录与客户的每次沟通详情</div>
      </template>
      <el-table-column prop="communicationType" label="沟通方式" width="100" />
      <el-table-column prop="communicationTime" label="沟通时间" width="170" />
      <el-table-column prop="content" label="沟通内容" min-width="300" show-overflow-tooltip />
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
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

    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="沟通方式" prop="communicationType">
          <el-select v-model="form.communicationType">
            <el-option label="电话" value="PHONE" />
            <el-option label="邮件" value="EMAIL" />
            <el-option label="会面" value="MEETING" />
            <el-option label="其他" value="OTHER" />
          </el-select>
        </el-form-item>
        <el-form-item label="沟通时间" prop="communicationTime">
          <el-date-picker v-model="form.communicationTime" type="datetime" placeholder="选择时间"
                          value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="沟通内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="5" />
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
const selectedCustomerId = ref('')
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const dialogTitle = ref('新增日志')
const formRef = ref(null)
const form = reactive({
  id: null,
  customerId: null,
  communicationType: 'PHONE',
  content: '',
  communicationTime: ''
})
const rules = {
  communicationType: [{ required: true, message: '请选择沟通方式', trigger: 'change' }],
  communicationTime: [{ required: true, message: '请选择沟通时间', trigger: 'change' }],
  content: [{ required: true, message: '请输入沟通内容', trigger: 'blur' }]
}

const fetchCustomers = async () => {
  const res = await request.get('/customer/list', { params: { page: 1, pageSize: 9999 } })
  customers.value = res.data.records
}

const fetchData = async () => {
  if (!selectedCustomerId.value) return
  loading.value = true
  try {
    const res = await request.get('/log/list', {
      params: { page: page.value, pageSize: pageSize.value, customerId: selectedCustomerId.value }
    })
    tableData.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增日志'
  Object.assign(form, {
    id: null, customerId: selectedCustomerId.value, communicationType: 'PHONE',
    content: '', communicationTime: ''
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑日志'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  saving.value = true
  try {
    if (form.id) {
      await request.put('/log', form)
      ElMessage.success('更新成功')
    } else {
      await request.post('/log', form)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    fetchData()
  } finally {
    saving.value = false
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该日志吗？', '提示', { type: 'warning' }).then(async () => {
    await request.delete('/log/' + row.id)
    ElMessage.success('删除成功')
    fetchData()
  })
}

onMounted(fetchCustomers)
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
}
</style>
