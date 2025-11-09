<template>
  <v-card rounded="xl" elevation="10" class="h-100 d-flex flex-column">
    <v-card-title :class="titleClass" class="text-h6 text-white pa-4">
      <v-icon start size="28">{{ icon }}</v-icon>
      {{ title }}
      <v-chip size="small" class="ml-3" color="white" :text-color="chipColor">
        {{ count }}
      </v-chip>
    </v-card-title>
    <slot />
  </v-card>
</template>

<script setup>
defineProps({
  title: String,
  count: Number,
  icon: String,
  titleClass: String,
  chipColor: String
})
</script>