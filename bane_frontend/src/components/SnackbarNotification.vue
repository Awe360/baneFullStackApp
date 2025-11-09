<template>
  <v-snackbar
    v-model="snackbar.show"
    :color="snackbar.color"
    timeout="5000"
    location="top"
    vertical
    class="font-weight-medium"
  >
    <v-icon start class="mr-3">
      {{ snackbar.color === 'error' ? 'mdi-alert-circle' : 'mdi-check-circle' }}
    </v-icon>
    {{ snackbar.message }}

    <template #actions>
      <v-btn variant="text" @click="snackbar.show = false">
        Close
      </v-btn>
    </template>
  </v-snackbar>
</template>

<script setup>
defineProps({
  snackbar: {
    type: Object,
    required: true
  }
})
</script>