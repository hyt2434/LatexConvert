import axiosClient from "./axiosClient";

export const templateApi = {
  list: () => axiosClient.get("/templates"),
  create: (payload: unknown) => axiosClient.post("/templates", payload),
  update: (id: number, payload: unknown) => axiosClient.put(`/templates/${id}`, payload),
  remove: (id: number) => axiosClient.delete(`/templates/${id}`)
};
