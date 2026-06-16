<template>
  <section class="stat-card" :class="tone">
    <div class="stat-icon">
      <el-icon><component :is="icon" /></el-icon>
    </div>
    <div>
      <p>{{ label }}</p>
      <strong>{{ value }}</strong>
    </div>
  </section>
</template>

<script setup>
defineProps({
  label: {
    type: String,
    required: true,
  },
  value: {
    type: [String, Number],
    required: true,
  },
  icon: {
    type: Object,
    required: true,
  },
  tone: {
    type: String,
    default: 'blue',
  },
})
</script>
