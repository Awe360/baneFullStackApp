<template>
  <v-data-table
    :headers="headers"
    :items="items"
    :loading="loading"
    density="comfortable"
    class="elevation-2 flex-grow-1"
    mobile-breakpoint="600"
  >
    <template v-if="$slots.actions" #item.actions="{ item }">
      <slot name="actions" :item="item" />
    </template>

    <template #no-data>
      <div class="text-center py-12">
        <v-icon size="64" color="grey lighten-2" class="mb-4">
          {{ noDataIcon }}
        </v-icon>
        <div class="text-subtitle-1 text-grey-darken-1">{{ noDataText }}</div>
      </div>
    </template>
  </v-data-table>
</template>

<script setup>
defineProps({
  items: Array,
  loading: Boolean,
  headers: Array,
  noDataIcon: { type: String, default: 'mdi-emoticon-sad' },
  noDataText: { type: String, default: 'No data available' }
})
</script>