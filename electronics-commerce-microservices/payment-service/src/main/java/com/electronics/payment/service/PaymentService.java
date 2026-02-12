package com.electronics.payment.service;

import com.electronics.payment.entity.Payment;
import com.electronics.payment.entity.PaymentStatus;
import com.electronics.payment.event.PaymentSuccessEvent;
import com.electronics.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public Payment create(Long orderId, BigDecimal amount) {
        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setRazorpayOrderId("rzp_order_" + UUID.randomUUID());
        payment.setStatus(PaymentStatus.PENDING);
        return repository.save(payment);
    }

    public Payment callback(String transactionId, Long orderId, boolean success) {
        Payment payment = repository.findByTransactionId(transactionId).orElseGet(Payment::new);
        payment.setOrderId(orderId);
        payment.setTransactionId(transactionId);
        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        Payment saved = repository.save(payment);
        if (success) {
            kafkaTemplate.send("payment-events", new PaymentSuccessEvent(orderId, transactionId));
        }
        return saved;
    }
}
