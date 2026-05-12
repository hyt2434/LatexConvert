package com.latexconverter.saas.backend.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BillingService {

    public Map<String, Object> createPayment() {
        return Map.of("paymentId", "mock-payment-001", "status", "PENDING");
    }
}
