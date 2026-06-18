<template>
  <div class="app-shell">
    <aside class="sidebar" aria-label="主导航">
      <div class="brand">
        <span class="brand-mark">
          <el-icon><Shop /></el-icon>
        </span>
        <div>
          <strong>外卖订单平台</strong>
          <span>Operations</span>
        </div>
      </div>

      <nav class="nav-list">
        <RouterLink
          v-for="item in navItems"
          :key="item.path"
          class="nav-item"
          :class="{ active: isActive(item.path) }"
          :to="item.path"
        >
          <el-icon><component :is="item.icon" /></el-icon>
          <span>{{ item.label }}</span>
        </RouterLink>
      </nav>
    </aside>

    <div class="main-area">
      <header class="topbar">
        <div>
          <p class="eyebrow">{{ route.meta.eyebrow || 'Platform Console' }}</p>
          <h1>{{ route.meta.title || '运营工作台' }}</h1>
        </div>

        <div class="topbar-actions">
          <el-tag :type="online ? 'success' : 'danger'" effect="plain" round>
            {{ online ? '后端已连接' : '后端未连接' }}
          </el-tag>
          <el-button :icon="Refresh" type="primary" plain @click="$emit('refresh')">
            刷新
          </el-button>
        </div>
      </header>

      <main class="content">
        <slot />
      </main>
    </div>
  </div>
</template>

<script setup>
import { RouterLink, useRoute } from 'vue-router'
import { Box, DataBoard, Refresh, Shop, Tickets } from '@element-plus/icons-vue'

defineProps({
  online: {
    type: Boolean,
    default: false,
  },
})

defineEmits(['refresh'])

const route = useRoute()

const navItems = [
  { label: '工作台', path: '/', icon: DataBoard },
  { label: '订单管理', path: '/orders', icon: Tickets },
  { label: '店铺管理', path: '/shops', icon: Box },
]

function isActive(path) {
  if (path === '/') {
    return route.path === '/'
  }
  return route.path === path || route.path.startsWith(`${path}/`)
}
</script>
