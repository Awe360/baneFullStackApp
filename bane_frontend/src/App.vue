<script setup>
import { onMounted } from 'vue'
import { useClientMigration } from '@/composables/useClientMigration'
import ClientCard from '@/components/ClientCard.vue'
import ClientTable from '@/components/ClientTable.vue'
import MigrateButton from '@/components/MigrateButton.vue'
import SnackbarNotification from '@/components/SnackbarNotification.vue'
import DarkModeToggle from '@/components/DarkModeToggle.vue'
import SearchFilter from '@/components/SearchFilter.vue'
import ExportCsvButton from '@/components/ExportCsvButton.vue'
import ProgressCircle from '@/components/ProgressCircle.vue'
import SkeletonTable from '@/components/SkeletonTable.vue'

const {
  legacyClients,
  newClients,
  allLegacy,
  allNew,
  search,
  loading,
  snackbar,
  totalClients,
  migratedCount,
  progress,
  loadData,
  migrateClient
} = useClientMigration()

onMounted(loadData)

const headers = [
  { title: 'ID', key: 'id', width: '80px' },
  { title: 'Name', key: 'name' },
  { title: 'Email', key: 'email' },
  { title: 'Actions', key: 'actions', sortable: false, align: 'center' }
]
</script>

<template>
  <v-app>
    <v-app-bar app color="primary" dark elevation="8">
      <v-toolbar-title class="text-h6 font-weight-bold">
       Welcome To Bane – Client Migration Tool
      </v-toolbar-title>
      <v-spacer />
      <ExportCsvButton :data="allNew" filename="migrated-clients" />
      <DarkModeToggle class="ml-4" />
    </v-app-bar>

    <v-main class="bg-grey-lighten-4">
      <v-container fluid class="pa-4 pa-md-8">
        <!-- Progress + Search -->
        <v-row class="mb-6">
          <v-col cols="12" md="4">
            <ProgressCircle :migrated="migratedCount" :total="totalClients" />
          </v-col>
          <v-col cols="12" md="8">
            <SearchFilter v-model="search" />
          </v-col>
        </v-row>

        <v-row>
          <!-- Legacy Clients -->
          <v-col cols="12" lg="6">
            <ClientCard
              title="Legacy Clients"
              :count="legacyClients.length"
              icon="mdi-account-multiple-outline"
              title-class="bg-orange-lighten-4"
              chip-color="orange-darken-4"
            >
              <template v-if="loading">
                <SkeletonTable />
              </template>
              <ClientTable
                v-else
                :items="legacyClients"
                :loading="loading"
                :headers="headers"
                no-data-icon="mdi-account-off-outline"
                no-data-text="No legacy clients found"
              >
                <template #actions="{ item }">
                  <MigrateButton
                    :client-id="item.id"
                    :loading="loading"
                    @migrate="migrateClient"
                  />
                </template>
              </ClientTable>
            </ClientCard>
          </v-col>

          <!-- Migrated Clients -->
          <v-col cols="12" lg="6">
            <ClientCard
              title="Migrated Clients"
              :count="newClients.length"
              icon="mdi-check-circle-outline"
              title-class="bg-green-lighten-4"
              chip-color="green-darken-4"
            >
              <template v-if="loading">
                <SkeletonTable />
              </template>
              <ClientTable
                v-else
                :items="newClients"
                :loading="loading"
                :headers="headers.filter(h => h.key !== 'actions')"
                no-data-icon="mdi-emoticon-happy-outline"
                no-data-text="All caught up!"
              />
            </ClientCard>
          </v-col>
        </v-row>
      </v-container>
    </v-main>

    <SnackbarNotification :snackbar="snackbar" />
  </v-app>
</template>

<style scoped>
:deep(.v-data-table .v-table__wrapper > table > tbody > tr:hover) {
  background: rgba(var(--v-theme-primary), 0.08) !important;
}
</style>