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
      <el-form class="filter-form shop-filter-form" :model="query" label-position="top">
        <el-form-item label="店铺名称">
          <el-input
            v-model="query.shopName"
            clearable
            placeholder="输入店铺名称"
            @keyup.enter="searchShops"
          />
        </el-form-item>
        <el-form-item label="营业状态">
          <el-select v-model="query.businessStatus" clearable placeholder="全部营业状态">
            <el-option label="营业中" value="OPEN" />
            <el-option label="休息中" value="CLOSED" />
          </el-select>
        </el-form-item>
        <el-form-item label="启用状态">
          <el-select v-model="query.status" clearable placeholder="全部启用状态">
            <el-option label="启用" value="ENABLED" />
            <el-option label="停用" value="DISABLED" />
          </el-select>
        </el-form-item>
        <el-form-item class="toolbar-actions">
          <el-button type="primary" :icon="Search" @click="searchShops">查询</el-button>
          <el-button :icon="Refresh" @click="resetFilters">重置</el-button>
        </el-form-item>
      </el-form>
    </PageToolbar>

    <section class="dashboard-panel">
      <div class="panel-heading">
        <div>
          <p class="eyebrow">Shop List</p>
          <h2>店铺列表</h2>
        </div>
        <el-button :icon="Refresh" text bg @click="loadShops">刷新列表</el-button>
      </div>

      <div class="table-scroll">
        <el-table
          v-if="shops.length > 0"
          v-loading="loading"
          :data="shops"
          class="order-table"
          stripe
        >
          <el-table-column prop="shopName" label="店铺" min-width="190">
            <template #default="{ row }">
              <div class="strong-cell">{{ row.shopName || '-' }}</div>
              <span class="muted-cell">{{ row.merchantName || '未关联商户' }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="phone" label="电话" min-width="130" />
          <el-table-column prop="address" label="地址" min-width="220" show-overflow-tooltip />
          <el-table-column label="营业状态" min-width="110">
            <template #default="{ row }">
              <el-tag :type="businessStatusType(row.businessStatus)" effect="plain" round>
                {{ businessStatusText(row.businessStatus) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="启用状态" min-width="110">
            <template #default="{ row }">
              <el-tag :type="shopStatusType(row.status)" effect="plain" round>
                {{ shopStatusText(row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="商品/分类" min-width="120">
            <template #default="{ row }">
              {{ Number(row.productCount || 0) }} / {{ Number(row.categoryCount || 0) }}
            </template>
          </el-table-column>
          <el-table-column prop="createdAt" label="创建时间" min-width="180">
            <template #default="{ row }">
              {{ row.createdAt || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="操作" fixed="right" width="140">
            <template #default="{ row }">
              <el-button type="primary" text bg :icon="Goods" @click="manageProducts(row)">
                管理商品
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div v-else v-loading="loading">
          <EmptyState title="暂无店铺" description="当前数据库中还没有可管理的店铺" />
        </div>
      </div>

      <div class="pagination-row">
        <span>共 {{ page.total }} 家店铺</span>
        <el-pagination
          v-model:current-page="query.pageNum"
          v-model:page-size="query.pageSize"
          layout="sizes, prev, pager, next"
          :page-sizes="[10, 20, 50]"
          :total="page.total"
          @size-change="handleSizeChange"
          @current-change="loadShops"
        />
      </div>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { Goods, Refresh, Search } from '@element-plus/icons-vue'
import { getShopPage } from '../api/shop'
import EmptyState from '../components/EmptyState.vue'
import PageToolbar from '../components/PageToolbar.vue'

const router = useRouter()
const loading = ref(false)
const errorMessage = ref('')
const shops = ref([])

const query = reactive({
  pageNum: 1,
  pageSize: 10,
  shopName: '',
  businessStatus: '',
  status: '',
})

const page = reactive({
  total: 0,
})

function buildParams() {
  return {
    pageNum: query.pageNum,
    pageSize: query.pageSize,
    shopName: query.shopName || undefined,
    businessStatus: query.businessStatus || undefined,
    status: query.status || undefined,
  }
}

function applyPage(data) {
  shops.value = Array.isArray(data?.records) ? data.records : []
  page.total = Number(data?.total ?? 0)
  query.pageNum = Number(data?.pageNum ?? query.pageNum)
  query.pageSize = Number(data?.pageSize ?? query.pageSize)
}

function businessStatusText(status) {
  const map = {
    OPEN: '营业中',
    CLOSED: '休息中',
  }
  return map[status] || status || '未知'
}

function businessStatusType(status) {
  return status === 'OPEN' ? 'success' : 'info'
}

function shopStatusText(status) {
  const map = {
    ENABLED: '启用',
    DISABLED: '停用',
  }
  return map[status] || status || '未知'
}

function shopStatusType(status) {
  return status === 'ENABLED' ? 'success' : 'danger'
}

async function loadShops() {
  loading.value = true
  errorMessage.value = ''

  try {
    const data = await getShopPage(buildParams())
    applyPage(data)
  } catch (error) {
    applyPage(null)
    errorMessage.value = error.message || '店铺列表加载失败'
  } finally {
    loading.value = false
  }
}

function searchShops() {
  query.pageNum = 1
  loadShops()
}

function resetFilters() {
  query.pageNum = 1
  query.pageSize = 10
  query.shopName = ''
  query.businessStatus = ''
  query.status = ''
  loadShops()
}

function handleSizeChange() {
  query.pageNum = 1
  loadShops()
}

function manageProducts(row) {
  router.push(`/shops/${row.id}/products`)
}

onMounted(loadShops)
</script>
