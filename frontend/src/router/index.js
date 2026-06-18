import { createRouter, createWebHistory } from 'vue-router'
import DashboardView from '../views/DashboardView.vue'
import OrderManageView from '../views/OrderManageView.vue'
import ShopManageView from '../views/ShopManageView.vue'
import ShopProductManageView from '../views/ShopProductManageView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'dashboard',
      component: DashboardView,
      meta: {
        title: '运营工作台',
        eyebrow: 'Platform Console',
      },
    },
    {
      path: '/orders',
      name: 'orders',
      component: OrderManageView,
      meta: {
        title: '订单管理',
        eyebrow: 'Order Operations',
      },
    },
    {
      path: '/shops',
      name: 'shops',
      component: ShopManageView,
      meta: {
        title: '店铺管理',
        eyebrow: 'Shop Operations',
      },
    },
    {
      path: '/shops/:shopId/products',
      name: 'shop-products',
      component: ShopProductManageView,
      meta: {
        title: '店铺商品',
        eyebrow: 'Product Catalog',
      },
    },
  ],
})

export default router
