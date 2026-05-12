import axiosClient from "./axiosClient";

export const fileApi = {
  upload: (formData: FormData) => axiosClient.post("/files/upload", formData),
  list: () => axiosClient.get("/files"),
  detail: (id: number) => axiosClient.get(`/files/${id}`),
  remove: (id: number) => axiosClient.delete(`/files/${id}`)
};
