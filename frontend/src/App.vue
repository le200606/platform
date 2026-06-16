<template>
  <AppShell :online="backendOnline" @refresh="refreshPage">
    <RouterView :key="refreshKey" />
  </AppShell>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { RouterView } from 'vue-router'
import { getHealth } from './api/health'
import AppShell from './components/AppShell.vue'

const backendOnline = ref(false)
const refreshKey = ref(0)

async function checkHealth() {
  try {
    await getHealth()
    backendOnline.value = true
  } catch {
    backendOnline.value = false
  }
}

async function refreshPage() {
  await checkHealth()
  refreshKey.value += 1
}

onMounted(checkHealth)
</script>
