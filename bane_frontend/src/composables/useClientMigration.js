import { ref, computed } from "vue";
import api from "@/services/api";

export function useClientMigration() {
  const legacyClients = ref([]);
  const newClients = ref([]);
  const search = ref("");
  const loading = ref(false);
  const snackbar = ref({ show: false, message: "", color: "success" });

  const filteredLegacy = computed(() =>
    legacyClients.value.filter(
      (c) =>
        c.name?.toLowerCase().includes(search.value.toLowerCase()) ||
        c.email?.toLowerCase().includes(search.value.toLowerCase())
    )
  );

  const filteredNew = computed(() =>
    newClients.value.filter(
      (c) =>
        c.name?.toLowerCase().includes(search.value.toLowerCase()) ||
        c.email?.toLowerCase().includes(search.value.toLowerCase())
    )
  );

  const totalClients = computed(
    () => legacyClients.value.length + newClients.value.length
  );
  const migratedCount = computed(() => newClients.value.length);
  const progress = computed(() =>
    totalClients.value > 0
      ? (migratedCount.value / totalClients.value) * 100
      : 0
  );

  const showSnackbar = (message, color = "success") => {
    snackbar.value = { show: true, message, color };
  };

  const loadData = async () => {
    loading.value = true;
    try {
      const [legacy, migrated] = await Promise.all([
        api.getLegacyClients(),
        api.getNewClients(),
      ]);
      legacyClients.value = legacy.data || [];
      newClients.value = migrated.data || [];
    } catch (err) {
      showSnackbar("Failed to load data", "error");
    } finally {
      setTimeout(() => (loading.value = false), 800); // show skeleton
    }
  };

  const migrateClient = async (id) => {
    try {
      await api.migrateClient(id);
      showSnackbar(`Client ${id} migrated successfully!`, "success");
      await loadData();
    } catch (err) {
      const msg = err.response?.data?.error || "Migration failed";
      showSnackbar(msg, "error");
    }
  };

  return {
    legacyClients: filteredLegacy,
    newClients: filteredNew,
    allLegacy: legacyClients,
    allNew: newClients,
    search,
    loading,
    snackbar,
    totalClients,
    migratedCount,
    progress,
    loadData,
    migrateClient,
    showSnackbar,
  };
}
