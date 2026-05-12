import axiosClient from "./axiosClient";

export const adminApi = {
  users: () => axiosClient.get("/admin/users"),
  jobs: () => axiosClient.get("/admin/jobs"),
  payments: () => axiosClient.get("/admin/payments"),
  dashboard: () => axiosClient.get("/admin/dashboard")
};
