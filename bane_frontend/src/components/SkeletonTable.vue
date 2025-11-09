<template>
  <div class="pa-4">
    <v-skeleton-loader
      v-for="i in 6"
      :key="i"
      type="table-row"
      class="mb-2"
    />
  </div>
</template>