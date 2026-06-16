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

    <section class="stats-grid" v-loading="loading">
      <StatCard label="今日订单" :value="overview.todayOrderCount" :icon="Tickets" tone="blue" />
      <StatCard label="今日实收" :value="formatMoney(overview.todayRevenue)" :icon="Wallet" tone="orange" />
      <StatCard label="店铺数量" :value="overview.shopCount" :icon="Shop" tone="green" />
      <StatCard label="商品数量" :value="overview.productCount" :icon="Dish" tone="violet" />
    </section>

    <section class="dashboard-panel">
      <div class="panel-heading">
        <div>
          <p class="eyebrow">Recent Orders</p>
          <h2>最近订单</h2>
        </div>
        <el-button :icon="Refresh" text bg @click="loadDashboard">刷新列表</el-button>
      </div>

      <el-table
        v-if="overview.recentOrders.length > 0"
        :data="overview.recentOrders"
        class="order-table"
        stripe
      >
        <el-table-column prop="orderNo" label="订单号" min-width="170" />
        <el-table-column prop="shopName" label="店铺" min-width="140" />
        <el-table-column prop="receiverName" label="收货人" min-width="120" />
        <el-table-column label="金额" min-width="110">
          <template #default="{ row }">
            {{ formatMoney(row.payAmount) }}
          </template>
        </el-table-column>
        <el-table-column prop="orderStatus" label="状态" min-width="120">
          <template #default="{ row }">
            <el-tag effect="plain" round>{{ row.orderStatus || '未知' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" min-width="180">
          <template #default="{ row }">
            {{ row.createdAt || '-' }}
          </template>
        </el-table-column>
      </el-table>

      <EmptyState v-else title="暂无最近订单" description="数据库当前没有订单记录" />
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { Dish, Refresh, Shop, Tickets, Wallet } from '@element-plus/icons-vue'
import { getDashboardOverview } from '../api/dashboard'
import EmptyState from '../components/EmptyState.vue'
import StatCard from '../components/StatCard.vue'

const loading = ref(false)
const errorMessage = ref('')

const overview = reactive({
  todayOrderCount: 0,
  todayRevenue: 0,
  shopCount: 0,
  productCount: 0,
  recentOrders: [],
})

function applyOverview(data) {
  overview.todayOrderCount = data?.todayOrderCount ?? 0
  overview.todayRevenue = data?.todayRevenue ?? 0
  overview.shopCount = data?.shopCount ?? 0
  overview.productCount = data?.productCount ?? 0
  overview.recentOrders = Array.isArray(data?.recentOrders) ? data.recentOrders : []
}

function formatMoney(value) {
  const amount = Number(value ?? 0)
  return new Intl.NumberFormat('zh-CN', {
    style: 'currency',
    currency: 'CNY',
    minimumFractionDigits: 2,
  }).format(Number.isFinite(amount) ? amount : 0)
}

async function loadDashboard() {
  loading.value = true
  errorMessage.value = ''

  try {
    const data = await getDashboardOverview()
    applyOverview(data)
  } catch (error) {
    applyOverview(null)
    errorMessage.value = error.message || '看板数据加载失败'
  } finally {
    loading.value = false
  }
}

onMounted(loadDashboard)
</script>
