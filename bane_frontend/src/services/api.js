import axios from "axios";

const api = axios.create({
  baseURL: "/api",
  timeout: 5000,
});

export default {
  getLegacyClients() {
    return api.get("/legacy/clients");
  },
  getNewClients() {
    return api.get("/new/clients");
  },
  migrateClient(id) {
    return api.post(`/migrate/${id}`);
  },
};
