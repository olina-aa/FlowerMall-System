<template>
  <div class="container p-3">
    <!-- 筛选条件 -->
    <el-form :inline="true" :model="queryParams" class="mb-4">
      <el-form-item label="物流状态">
        <el-select v-model="queryParams.logisticsStatus" placeholder="全部状态" clearable>
          <el-option label="待揽件" :value="0" />
          <el-option label="已揽件" :value="1" />
          <el-option label="运输中" :value="2" />
          <el-option label="配送中" :value="3" />
          <el-option label="已签收" :value="4" />
          <el-option label="异常" :value="5" />
        </el-select>
      </el-form-item>

      <el-form-item label="业务员ID">
        <el-input v-model.number="queryParams.courierId" placeholder="请输入业务员ID" clearable />
      </el-form-item>

      <el-form-item label="创建时间">
        <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            @change="handleDateChange"
            clearable
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="getList">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 物流管理员表格 -->
    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="waybillNo" label="物流单号" align="center" />
      <el-table-column prop="courierId" label="业务员ID" align="center" />
      <el-table-column prop="senderName" label="发货人" align="center" />
      <el-table-column prop="receiverName" label="收货人" align="center" />
      <el-table-column prop="receiverPhone" label="收货电话" align="center" />
      <el-table-column label="物流状态" align="center">
        <template #default="scope">
          <el-tag :type="getStatusTag(scope.row.logisticsStatus)">
            {{ getStatusText(scope.row.logisticsStatus) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" align="center" />
    </el-table>

    <!-- 分页 -->
    <el-pagination
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="getList"
        @current-change="getList"
        class="mt-4"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import request from '@/utils/request'

// 查询参数
const queryParams = reactive({
  logisticsId: 1, // 当前登录物流商管理员所属物流商ID
  logisticsStatus: null,
  courierId: null,
  startTime: '',
  endTime: '',
  pageNum: 1,
  pageSize: 10
})

const dateRange = ref([])
const tableData = ref([])
const total = ref(0)

const handleDateChange = (val) => {
  if (val && val.length) {
    queryParams.startTime = val[0]
    queryParams.endTime = val[1]
  } else {
    queryParams.startTime = ''
    queryParams.endTime = ''
  }
}

// 获取列表
const getList = async () => {
  const res = await request.get('/logistics/admin/list', { params: queryParams })
  if (res.code === 200) {
    tableData.value = res.data.list
    total.value = res.data.total
  }
}

// 重置
const resetQuery = () => {
  queryParams.logisticsStatus = null
  queryParams.courierId = null
  queryParams.startTime = ''
  queryParams.endTime = ''
  dateRange.value = []
  queryParams.pageNum = 1
  getList()
}

// 状态文案和标签样式
const getStatusText = (val) => {
  const map = {
    0: '待揽件',
    1: '已揽件',
    2: '运输中',
    3: '配送中',
    4: '已签收',
    5: '异常'
  }
  return map[val] || '未知状态'
}

const getStatusTag = (val) => {
  const map = {
    0: 'info',
    1: '',
    2: 'warning',
    3: 'primary',
    4: 'success',
    5: 'danger'
  }
  return map[val] || ''
}

onMounted(() => {
  getList()
})
</script>

<style scoped>
.container {
  background: #fff;
  border-radius: 4px;
}
</style>