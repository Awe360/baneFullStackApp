
<template>
  <v-text-field
    :model-value="search"
    @update:model-value="$emit('update:search', $event)"
    density="comfortable"
    variant="solo"
    label="Search clients..."
    prepend-inner-icon="mdi-magnify"
    single-line
    hide-details
    clearable
    class="mb-4"
  />
</template>

<script setup>
defineProps({
  search: String
})

defineEmits(['update:search'])
</script>