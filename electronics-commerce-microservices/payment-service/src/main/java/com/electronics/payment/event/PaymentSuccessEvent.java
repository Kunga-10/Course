package com.electronics.payment.event;

public record PaymentSuccessEvent(Long orderId, String transactionId) {}
