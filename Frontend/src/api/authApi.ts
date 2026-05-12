import axiosClient from "./axiosClient";

export const authApi = {
  register: (payload: unknown) => axiosClient.post("/auth/register", payload),
  login: (payload: unknown) => axiosClient.post("/auth/login", payload),
  logout: () => axiosClient.post("/auth/logout"),
  me: () => axiosClient.get("/auth/me")
};
