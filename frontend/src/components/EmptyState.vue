<template>
  <div class="empty-state">
    <span class="empty-icon">
      <el-icon><DocumentRemove /></el-icon>
    </span>
    <strong>{{ title }}</strong>
    <p>{{ description }}</p>
  </div>
</template>

<script setup>
import { DocumentRemove } from '@element-plus/icons-vue'

defineProps({
  title: {
    type: String,
    default: '暂无数据',
  },
  description: {
    type: String,
    default: '当前数据库没有可展示的记录',
  },
})
</script>
