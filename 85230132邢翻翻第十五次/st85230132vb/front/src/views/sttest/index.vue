<template>
  <div class="page-container">
    <div class="search-bar">
      <el-input v-model="input" placeholder="输入客户ID、名称、电话、邮箱等关键字查找" style="width: 360px" clearable
                @keyup.enter="handleClick" />
      <el-button type="primary" @click="handleClick" :loading="loading" style="margin-left: 10px">查找</el-button>
    </div>

    <el-table :data="tableData" border stripe v-loading="loading" style="margin-top: 15px">
      <template #empty>
        <div class="empty-state">这里是客户查找页面，输入客户ID或相关关键字即可快速搜索</div>
      </template>
      <el-table-column prop="id" label="客户ID" width="80" />
      <el-table-column prop="name" label="客户名称" min-width="120" />
      <el-table-column prop="phone" label="电话" width="130" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column prop="company" label="公司" min-width="150" />
      <el-table-column prop="address" label="地址" min-width="150" />
      <el-table-column prop="remark" label="备注" min-width="180" show-overflow-tooltip />
    </el-table>

    <div v-if="hasSearched" style="margin-top: 15px; color: #909399; font-size: 13px">
      共找到 {{ tableData.length }} 条记录
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/api/request'

const input = ref('')
const loading = ref(false)
const tableData = ref([])
const hasSearched = ref(false)

const handleClick = async () => {
  ElMessage.info(`输入的内容是: ${input.value}`)

  loading.value = true
  hasSearched.value = true
  try {
    const res = await request({
      url: '/customer/search',
      method: 'post',
      data: { searchkey: input.value, aaa: input.value }
    })
    tableData.value = res.data.records || []
  } catch (e) {
    console.error('搜索失败', e)
  } finally {
    loading.value = false
  }
}

onMounted(handleClick)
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
.empty-state {
  padding: 40px 0;
  color: #909399;
  font-size: 15px;
}
</style>
