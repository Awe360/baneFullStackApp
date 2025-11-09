<template>
  <v-btn
    color="primary"
    size="small"
    variant="elevated"
    @click="handleMigrate"
    :loading="loading"
    :disabled="loading"
    class="text-capitalize font-weight-bold"
  >
    <v-icon start>mdi-arrow-right-bold</v-icon>
    Migrate
  </v-btn>
</template>

<script setup>
const emit = defineEmits(['migrate'])
const props = defineProps({
  clientId: [Number, String],
  loading: Boolean
})

const handleMigrate = () => {
  emit('migrate', props.clientId)
}
</script>