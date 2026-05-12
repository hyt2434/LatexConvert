package com.latexconverter.saas.backend.controller;

import com.latexconverter.saas.backend.dto.ApiResponse;
import com.latexconverter.saas.backend.service.BillingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping("/plan")
    public ApiResponse<Map<String, Object>> plan() {
        return ApiResponse.success("Current plan (mock)", Map.of("name", "Free", "credits", 10));
    }

    @GetMapping("/transactions")
    public ApiResponse<List<Map<String, Object>>> transactions() {
        return ApiResponse.success("Billing transactions (mock)", List.of());
    }

    @PostMapping("/create-payment")
    public ApiResponse<Map<String, Object>> createPayment() {
        return ApiResponse.success("Payment created", billingService.createPayment());
    }

    @PostMapping("/webhook")
    public ApiResponse<Void> webhook() {
        return ApiResponse.success("Webhook accepted (skeleton)");
    }
}
