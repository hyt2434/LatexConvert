import axiosClient from "./axiosClient";

export const billingApi = {
  plan: () => axiosClient.get("/billing/plan"),
  transactions: () => axiosClient.get("/billing/transactions"),
  createPayment: () => axiosClient.post("/billing/create-payment")
};
