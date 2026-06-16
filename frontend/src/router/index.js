import { createRouter, createWebHistory } from 'vue-router'
import DashboardView from '../views/DashboardView.vue'
import OrderManageView from '../views/OrderManageView.vue'

const ComingSoonView = {
  template: `
    <section class="dashboard-panel">
      <div class="panel-heading">
        <div>
          <p class="eyebrow">Coming Soon</p>
          <h2>模块待开发</h2>
        </div>
      </div>
      <div class="empty-state">
        <strong>请先完成当前订单管理模块</strong>
        <p>商品管理和店铺管理会按模块顺序继续开发。</p>
      </div>
    </section>
  `,
}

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
      path: '/products',
      name: 'products',
      component: ComingSoonView,
      meta: {
        title: '商品管理',
        eyebrow: 'Product Operations',
      },
    },
    {
      path: '/shops',
      name: 'shops',
      component: ComingSoonView,
      meta: {
        title: '店铺管理',
        eyebrow: 'Shop Operations',
      },
    },
  ],
})

export default router
