
<template>
  <div class="text-center py-8">
    <v-progress-circular
      :model-value="progress"
      :size="120"
      :width="12"
      color="primary"
      class="mb-4"
    >
      <div class="text-h4 font-weight-bold">
        {{ migrated }}/{{ total }}
      </div>
    </v-progress-circular>
    <div class="text-h6 text-grey-darken-1">
      {{ Math.round(progress) }}% Migrated
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  migrated: {
    type: Number,
    default: 0
  },
  total: {
    type: Number,
    default: 0
  }
})

const progress = computed(() => {
  return props.total > 0 ? (props.migrated / props.total) * 100 : 0
})
</script>