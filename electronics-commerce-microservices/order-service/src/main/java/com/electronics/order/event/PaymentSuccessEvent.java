package com.electronics.order.event;

public record PaymentSuccessEvent(Long orderId, String transactionId) {}
