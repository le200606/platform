<template>
  <div>
    <el-alert
      v-if="errorMessage"
      class="status-alert"
      :title="errorMessage"
      type="error"
      show-icon
      :closable="false"
    />

    <PageToolbar>
      <el-form class="filter-form" :model="query" label-position="top">
        <el-form-item label="订单号">
          <el-input
            v-model="query.orderNo"
            clearable
            placeholder="输入订单号"
            @keyup.enter="searchOrders"
          />
        </el-form-item>
        <el-form-item label="订单状态">
          <el-select v-model="query.orderStatus" clearable placeholder="全部状态">
            <el-option label="待支付" value="CREATED" />
            <el-option label="已支付" value="PAID" />
            <el-option label="已接单" value="ACCEPTED" />
            <el-option label="配送中" value="DELIVERING" />
            <el-option label="已完成" value="COMPLETED" />
            <el-option label="已取消" value="CANCELED" />
          </el-select>
        </el-form-item>
        <el-form-item label="支付状态">
          <el-select v-model="query.payStatus" clearable placeholder="全部支付状态">
            <el-option label="未支付" value="UNPAID" />
            <el-option label="已支付" value="PAID" />
            <el-option label="已退款" value="REFUNDED" />
          </el-select>
        </el-form-item>
        <el-form-item class="toolbar-actions">
          <el-button type="primary" :icon="Search" @click="searchOrders">查询</el-button>
          <el-button :icon="Refresh" @click="resetFilters">重置</el-button>
        </el-form-item>
      </el-form>
    </PageToolbar>

    <section class="dashboard-panel">
      <div class="panel-heading">
        <div>
          <p class="eyebrow">Order List</p>
          <h2>订单列表</h2>
        </div>
        <el-button :icon="Refresh" text bg @click="loadOrders">刷新列表</el-button>
      </div>

      <div class="table-scroll">
        <el-table
          v-if="orders.length > 0"
          v-loading="loading"
          :data="orders"
          class="order-table"
          stripe
        >
          <el-table-column prop="orderNo" label="订单号" min-width="180" />
          <el-table-column prop="shopName" label="店铺" min-width="150">
            <template #default="{ row }">
              {{ row.shopName || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="receiverName" label="收货人" min-width="120" />
          <el-table-column prop="receiverPhone" label="手机号" min-width="140" />
          <el-table-column label="金额" min-width="120">
            <template #default="{ row }">
              {{ formatMoney(row.payAmount) }}
            </template>
          </el-table-column>
          <el-table-column label="订单状态" min-width="120">
            <template #default="{ row }">
              <el-tag :type="orderStatusType(row.orderStatus)" effect="plain" round>
                {{ orderStatusText(row.orderStatus) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="支付状态" min-width="120">
            <template #default="{ row }">
              <el-tag :type="payStatusType(row.payStatus)" effect="plain" round>
                {{ payStatusText(row.payStatus) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createdAt" label="创建时间" min-width="180">
            <template #default="{ row }">
              {{ row.createdAt || '-' }}
            </template>
          </el-table-column>
        </el-table>

        <div v-else v-loading="loading">
          <EmptyState title="暂无订单" description="当前筛选条件下没有订单记录" />
        </div>
      </div>

      <div class="pagination-row">
        <span>共 {{ page.total }} 条</span>
        <el-pagination
          v-model:current-page="query.pageNum"
          v-model:page-size="query.pageSize"
          layout="sizes, prev, pager, next"
          :page-sizes="[10, 20, 50]"
          :total="page.total"
          @size-change="handleSizeChange"
          @current-change="loadOrders"
        />
      </div>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { Refresh, Search } from '@element-plus/icons-vue'
import { getOrderPage } from '../api/order'
import EmptyState from '../components/EmptyState.vue'
import PageToolbar from '../components/PageToolbar.vue'

const loading = ref(false)
const errorMessage = ref('')
const orders = ref([])

const query = reactive({
  pageNum: 1,
  pageSize: 10,
  orderNo: '',
  orderStatus: '',
  payStatus: '',
})

const page = reactive({
  total: 0,
})

function buildParams() {
  return {
    pageNum: query.pageNum,
    pageSize: query.pageSize,
    orderNo: query.orderNo || undefined,
    orderStatus: query.orderStatus || undefined,
    payStatus: query.payStatus || undefined,
  }
}

function applyPage(data) {
  orders.value = Array.isArray(data?.records) ? data.records : []
  page.total = Number(data?.total ?? 0)
  query.pageNum = Number(data?.pageNum ?? query.pageNum)
  query.pageSize = Number(data?.pageSize ?? query.pageSize)
}

function formatMoney(value) {
  const amount = Number(value ?? 0)
  return new Intl.NumberFormat('zh-CN', {
    style: 'currency',
    currency: 'CNY',
    minimumFractionDigits: 2,
  }).format(Number.isFinite(amount) ? amount : 0)
}

function orderStatusText(status) {
  const map = {
    CREATED: '待支付',
    PAID: '已支付',
    ACCEPTED: '已接单',
    DELIVERING: '配送中',
    COMPLETED: '已完成',
    CANCELED: '已取消',
  }
  return map[status] || status || '未知'
}

function orderStatusType(status) {
  const map = {
    CREATED: 'warning',
    PAID: 'primary',
    ACCEPTED: 'success',
    DELIVERING: 'primary',
    COMPLETED: 'success',
    CANCELED: 'info',
  }
  return map[status] || 'info'
}

function payStatusText(status) {
  const map = {
    UNPAID: '未支付',
    PAID: '已支付',
    REFUNDED: '已退款',
  }
  return map[status] || status || '未知'
}

function payStatusType(status) {
  const map = {
    UNPAID: 'warning',
    PAID: 'success',
    REFUNDED: 'info',
  }
  return map[status] || 'info'
}

async function loadOrders() {
  loading.value = true
  errorMessage.value = ''

  try {
    const data = await getOrderPage(buildParams())
    applyPage(data)
  } catch (error) {
    applyPage(null)
    errorMessage.value = error.message || '订单列表加载失败'
  } finally {
    loading.value = false
  }
}

function searchOrders() {
  query.pageNum = 1
  loadOrders()
}

function resetFilters() {
  query.pageNum = 1
  query.pageSize = 10
  query.orderNo = ''
  query.orderStatus = ''
  query.payStatus = ''
  loadOrders()
}

function handleSizeChange() {
  query.pageNum = 1
  loadOrders()
}

onMounted(loadOrders)
</script>
