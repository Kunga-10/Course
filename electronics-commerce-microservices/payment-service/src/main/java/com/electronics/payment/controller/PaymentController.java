package com.electronics.payment.controller;

import com.electronics.payment.entity.Payment;
import com.electronics.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;

    @PostMapping("/create")
    public Payment create(@RequestParam Long orderId, @RequestParam BigDecimal amount) {
        return service.create(orderId, amount);
    }

    @PostMapping("/callback")
    public Payment callback(@RequestParam String transactionId, @RequestParam Long orderId, @RequestParam boolean success) {
        return service.callback(transactionId, orderId, success);
    }
}
