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

    <section class="shop-summary">
      <el-button :icon="ArrowLeft" text bg @click="backToShops">返回店铺列表</el-button>
      <div class="shop-summary-main">
        <div>
          <p class="eyebrow">Shop Catalog</p>
          <h2>{{ shopDetail?.shopName || '店铺商品' }}</h2>
          <p>{{ shopDetail?.address || '正在读取店铺信息' }}</p>
        </div>
        <div class="summary-metrics">
          <span>商品 {{ Number(shopDetail?.productCount || 0) }}</span>
          <span>分类 {{ Number(shopDetail?.categoryCount || 0) }}</span>
          <el-tag :type="businessStatusType(shopDetail?.businessStatus)" effect="plain" round>
            {{ businessStatusText(shopDetail?.businessStatus) }}
          </el-tag>
        </div>
      </div>
    </section>

    <PageToolbar>
      <el-form class="filter-form product-filter-form" :model="query" label-position="top">
        <el-form-item label="商品名称">
          <el-input
            v-model="query.productName"
            clearable
            placeholder="输入商品名称"
            @keyup.enter="searchProducts"
          />
        </el-form-item>
        <el-form-item label="商品分类">
          <el-select v-model="query.categoryId" clearable placeholder="全部分类">
            <el-option
              v-for="item in categories"
              :key="item.id"
              :label="item.categoryName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="商品状态">
          <el-select v-model="query.status" clearable placeholder="全部状态">
            <el-option label="上架" value="ON_SALE" />
            <el-option label="下架" value="OFF_SALE" />
          </el-select>
        </el-form-item>
        <el-form-item class="toolbar-actions">
          <el-button type="primary" :icon="Search" @click="searchProducts">查询</el-button>
          <el-button :icon="Refresh" @click="resetFilters">重置</el-button>
        </el-form-item>
      </el-form>
    </PageToolbar>

    <section class="dashboard-panel">
      <div class="panel-heading">
        <div>
          <p class="eyebrow">Product List</p>
          <h2>商品列表</h2>
        </div>
        <div class="panel-actions">
          <el-button :icon="Refresh" text bg @click="loadProducts">刷新列表</el-button>
          <el-button type="primary" :icon="Plus" @click="openCreateDrawer">新增商品</el-button>
        </div>
      </div>

      <div class="table-scroll">
        <el-table
          v-if="products.length > 0"
          v-loading="loading"
          :data="products"
          class="order-table"
          stripe
        >
          <el-table-column label="商品" min-width="220">
            <template #default="{ row }">
              <div class="product-cell">
                <div class="product-thumb">
                  <img v-if="row.image" :src="row.image" :alt="row.productName" />
                  <el-icon v-else><Dish /></el-icon>
                </div>
                <div>
                  <div class="strong-cell">{{ row.productName || '-' }}</div>
                  <span class="muted-cell">{{ row.categoryName || '未分类' }}</span>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="价格" min-width="110">
            <template #default="{ row }">
              {{ formatMoney(row.price) }}
            </template>
          </el-table-column>
          <el-table-column prop="stock" label="库存" min-width="90" />
          <el-table-column prop="sales" label="销量" min-width="90" />
          <el-table-column label="状态" min-width="110">
            <template #default="{ row }">
              <el-tag :type="productStatusType(row.status)" effect="plain" round>
                {{ productStatusText(row.status) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createdAt" label="创建时间" min-width="180">
            <template #default="{ row }">
              {{ row.createdAt || '-' }}
            </template>
          </el-table-column>
          <el-table-column label="操作" fixed="right" width="250">
            <template #default="{ row }">
              <div class="table-action-group">
                <el-button :icon="Edit" text bg @click="openEditDrawer(row)">编辑</el-button>
                <el-button :icon="SwitchButton" text bg @click="toggleStatus(row)">
                  {{ row.status === 'ON_SALE' ? '下架' : '上架' }}
                </el-button>
                <el-button :icon="Delete" text bg type="danger" @click="confirmDelete(row)">
                  删除
                </el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>

        <div v-else v-loading="loading">
          <EmptyState title="暂无商品" description="当前店铺还没有商品，新增后会显示在这里" />
        </div>
      </div>

      <div class="pagination-row">
        <span>共 {{ page.total }} 个商品</span>
        <el-pagination
          v-model:current-page="query.pageNum"
          v-model:page-size="query.pageSize"
          layout="sizes, prev, pager, next"
          :page-sizes="[10, 20, 50]"
          :total="page.total"
          @size-change="handleSizeChange"
          @current-change="loadProducts"
        />
      </div>
    </section>

    <el-drawer
      v-model="drawerVisible"
      :title="drawerMode === 'create' ? '新增商品' : '编辑商品'"
      size="460px"
      destroy-on-close
    >
      <el-form ref="formRef" class="drawer-form" :model="form" :rules="rules" label-position="top">
        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="form.productName" maxlength="128" show-word-limit placeholder="输入商品名称" />
        </el-form-item>
        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="form.categoryId" class="full-control" placeholder="选择分类">
            <el-option
              v-for="item in categories"
              :key="item.id"
              :label="item.categoryName"
              :value="item.id"
            />
          </el-select>
          <p v-if="categories.length === 0" class="form-tip">当前店铺暂无可用分类，请先准备商品分类数据。</p>
        </el-form-item>
        <el-form-item label="图片地址">
          <el-input v-model="form.image" maxlength="255" placeholder="可选，输入图片 URL" />
        </el-form-item>
        <el-form-item label="商品描述">
          <el-input
            v-model="form.description"
            type="textarea"
            maxlength="512"
            show-word-limit
            :rows="4"
            placeholder="可选，输入商品描述"
          />
        </el-form-item>
        <div class="form-grid-2">
          <el-form-item label="价格" prop="price">
            <el-input-number v-model="form.price" class="full-control" :min="0" :precision="2" :step="1" />
          </el-form-item>
          <el-form-item label="库存" prop="stock">
            <el-input-number v-model="form.stock" class="full-control" :min="0" :precision="0" :step="1" />
          </el-form-item>
        </div>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio-button label="OFF_SALE">下架</el-radio-button>
            <el-radio-button label="ON_SALE">上架</el-radio-button>
          </el-radio-group>
        </el-form-item>
      </el-form>

      <template #footer>
        <div class="drawer-footer">
          <el-button @click="drawerVisible = false">取消</el-button>
          <el-button type="primary" :loading="saving" :disabled="categories.length === 0" @click="submitForm">
            保存
          </el-button>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  ArrowLeft,
  Delete,
  Dish,
  Edit,
  Plus,
  Refresh,
  Search,
  SwitchButton,
} from '@element-plus/icons-vue'
import { getShopDetail } from '../api/shop'
import {
  createShopProduct,
  deleteShopProduct,
  getShopCategoryOptions,
  getShopProductDetail,
  getShopProductPage,
  updateShopProduct,
  updateShopProductStatus,
} from '../api/shopProduct'
import EmptyState from '../components/EmptyState.vue'
import PageToolbar from '../components/PageToolbar.vue'

const route = useRoute()
const router = useRouter()
const shopId = computed(() => Number(route.params.shopId))

const loading = ref(false)
const saving = ref(false)
const errorMessage = ref('')
const shopDetail = ref(null)
const categories = ref([])
const products = ref([])
const drawerVisible = ref(false)
const drawerMode = ref('create')
const editingProductId = ref(null)
const formRef = ref(null)

const query = reactive({
  pageNum: 1,
  pageSize: 10,
  productName: '',
  categoryId: '',
  status: '',
})

const page = reactive({
  total: 0,
})

const form = reactive({
  productName: '',
  categoryId: '',
  image: '',
  description: '',
  price: 0,
  stock: 0,
  status: 'OFF_SALE',
})

const rules = {
  productName: [{ required: true, message: '请输入商品名称', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择商品分类', trigger: 'change' }],
  price: [{ required: true, message: '请输入商品价格', trigger: 'change' }],
  stock: [{ required: true, message: '请输入商品库存', trigger: 'change' }],
  status: [{ required: true, message: '请选择商品状态', trigger: 'change' }],
}

function buildParams() {
  return {
    pageNum: query.pageNum,
    pageSize: query.pageSize,
    productName: query.productName || undefined,
    categoryId: query.categoryId || undefined,
    status: query.status || undefined,
  }
}

function applyPage(data) {
  products.value = Array.isArray(data?.records) ? data.records : []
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

function productStatusText(status) {
  const map = {
    ON_SALE: '上架',
    OFF_SALE: '下架',
  }
  return map[status] || status || '未知'
}

function productStatusType(status) {
  return status === 'ON_SALE' ? 'success' : 'info'
}

function resetForm() {
  editingProductId.value = null
  form.productName = ''
  form.categoryId = categories.value[0]?.id || ''
  form.image = ''
  form.description = ''
  form.price = 0
  form.stock = 0
  form.status = 'OFF_SALE'
}

function buildFormPayload() {
  return {
    productName: form.productName,
    categoryId: form.categoryId,
    image: form.image || null,
    description: form.description || null,
    price: form.price,
    stock: form.stock,
    status: form.status,
  }
}

async function loadShopDetail() {
  shopDetail.value = await getShopDetail(shopId.value)
}

async function loadCategories() {
  const data = await getShopCategoryOptions(shopId.value)
  categories.value = Array.isArray(data) ? data : []
}

async function loadProducts() {
  loading.value = true
  errorMessage.value = ''

  try {
    const data = await getShopProductPage(shopId.value, buildParams())
    applyPage(data)
  } catch (error) {
    applyPage(null)
    errorMessage.value = error.message || '商品列表加载失败'
  } finally {
    loading.value = false
  }
}

async function loadPageData() {
  loading.value = true
  errorMessage.value = ''

  try {
    await Promise.all([loadShopDetail(), loadCategories()])
    await loadProducts()
  } catch (error) {
    applyPage(null)
    errorMessage.value = error.message || '店铺商品数据加载失败'
  } finally {
    loading.value = false
  }
}

function searchProducts() {
  query.pageNum = 1
  loadProducts()
}

function resetFilters() {
  query.pageNum = 1
  query.pageSize = 10
  query.productName = ''
  query.categoryId = ''
  query.status = ''
  loadProducts()
}

function handleSizeChange() {
  query.pageNum = 1
  loadProducts()
}

function backToShops() {
  router.push('/shops')
}

function openCreateDrawer() {
  drawerMode.value = 'create'
  resetForm()
  drawerVisible.value = true
}

async function openEditDrawer(row) {
  drawerMode.value = 'edit'
  resetForm()
  drawerVisible.value = true
  editingProductId.value = row.id

  try {
    const detail = await getShopProductDetail(shopId.value, row.id)
    form.productName = detail.productName || ''
    form.categoryId = detail.categoryId || ''
    form.image = detail.image || ''
    form.description = detail.description || ''
    form.price = Number(detail.price ?? 0)
    form.stock = Number(detail.stock ?? 0)
    form.status = detail.status || 'OFF_SALE'
  } catch (error) {
    drawerVisible.value = false
    errorMessage.value = error.message || '商品详情加载失败'
  }
}

async function submitForm() {
  if (!formRef.value) {
    return
  }

  await formRef.value.validate(async (valid) => {
    if (!valid) {
      return
    }

    saving.value = true
    try {
      if (drawerMode.value === 'create') {
        await createShopProduct(shopId.value, buildFormPayload())
        ElMessage.success('商品已新增')
      } else {
        await updateShopProduct(shopId.value, editingProductId.value, buildFormPayload())
        ElMessage.success('商品已更新')
      }
      drawerVisible.value = false
      await Promise.all([loadShopDetail(), loadProducts()])
    } catch (error) {
      errorMessage.value = error.message || '商品保存失败'
    } finally {
      saving.value = false
    }
  })
}

async function toggleStatus(row) {
  const nextStatus = row.status === 'ON_SALE' ? 'OFF_SALE' : 'ON_SALE'
  try {
    await updateShopProductStatus(shopId.value, row.id, nextStatus)
    ElMessage.success(nextStatus === 'ON_SALE' ? '商品已上架' : '商品已下架')
    await Promise.all([loadShopDetail(), loadProducts()])
  } catch (error) {
    errorMessage.value = error.message || '商品状态更新失败'
  }
}

async function confirmDelete(row) {
  try {
    await ElMessageBox.confirm(`确定删除「${row.productName}」吗？`, '删除商品', {
      confirmButtonText: '删除',
      cancelButtonText: '取消',
      type: 'warning',
    })
    await deleteShopProduct(shopId.value, row.id)
    ElMessage.success('商品已删除')
    await Promise.all([loadShopDetail(), loadProducts()])
  } catch (error) {
    if (error !== 'cancel') {
      errorMessage.value = error.message || '商品删除失败'
    }
  }
}

onMounted(loadPageData)
</script>
