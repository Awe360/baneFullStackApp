<template>
  <v-btn
    color="success"
    variant="elevated"
    prepend-icon="mdi-export"
    @click="exportCSV"
    :loading="exporting"
    class="text-capitalize"
  >
    Export to CSV
  </v-btn>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  data: Array,
  filename: { type: String, default: 'clients' }
})

const exporting = ref(false)

const exportCSV = () => {
  if (!props.data?.length) return

  exporting.value = true
  setTimeout(() => {
    const headers = Object.keys(props.data[0]).join(',')
    const rows = props.data.map(row => 
      Object.values(row).map(v => `"${v}"`).join(',')
    ).join('\n')
    
    const csv = `${headers}\n${rows}`
    const blob = new Blob([csv], { type: 'text/csv' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `${props.filename}-${new Date().toISOString().slice(0,10)}.csv`
    a.click()
    URL.revokeObjectURL(url)
    exporting.value = false
  }, 500)
}
</script>