<template>
  <v-switch
    v-model="isDark"
    color="primary"
    inset
    hide-details
    :label="isDark ? 'Dark Mode' : 'Light Mode'"
    @update:model-value="toggleDark"
  >
    <template #prepend>
      <v-icon>{{ isDark ? 'mdi-weather-night' : 'mdi-weather-sunny' }}</v-icon>
    </template>
  </v-switch>
</template>

<script setup>
import { useTheme } from 'vuetify'
import { ref, watch } from 'vue'

const theme = useTheme()
const isDark = ref(theme.global.current.value.dark)

const toggleDark = () => {
  theme.global.name.value = isDark.value ? 'dark' : 'light'
  localStorage.setItem('theme', isDark.value ? 'dark' : 'light')
}

watch(() => theme.global.current.value.dark, (val) => {
  isDark.value = val
})

// Load saved theme
if (localStorage.getItem('theme') === 'dark' || 
    (!localStorage.getItem('theme') && window.matchMedia('(prefers-color-scheme: dark)').matches)) {
  theme.global.name.value = 'dark'
  isDark.value = true
}
</script>