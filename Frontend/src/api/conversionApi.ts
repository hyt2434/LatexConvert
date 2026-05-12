import axiosClient from "./axiosClient";

export const conversionApi = {
  create: () => axiosClient.post("/conversions"),
  list: () => axiosClient.get("/conversions"),
  detail: (id: number) => axiosClient.get(`/conversions/${id}`),
  retry: (id: number) => axiosClient.post(`/conversions/${id}/retry`),
  cancel: (id: number) => axiosClient.post(`/conversions/${id}/cancel`),
  download: (id: number) => axiosClient.get(`/conversions/${id}/download`)
};
