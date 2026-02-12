package com.electronics.order.service;

import com.electronics.order.client.ProductClient;
import com.electronics.order.dto.CreateOrderRequest;
import com.electronics.order.entity.Order;
import com.electronics.order.entity.OrderItem;
import com.electronics.order.entity.OrderStatus;
import com.electronics.order.event.OrderCreatedEvent;
import com.electronics.order.event.PaymentSuccessEvent;
import com.electronics.order.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final ProductClient productClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Order create(CreateOrderRequest request) {
        List<OrderItem> items = request.items().stream().map(i -> {
            productClient.deductStock(new ProductClient.StockDeductRequest(i.productId(), i.quantity()));
            OrderItem item = new OrderItem();
            item.setProductId(i.productId());
            item.setQuantity(i.quantity());
            item.setUnitPrice(BigDecimal.TEN);
            return item;
        }).toList();
        Order order = new Order();
        order.setUserId(request.userId());
        order.setCreatedAt(Instant.now());
        order.setStatus(OrderStatus.CREATED);
        order.setItems(items);
        order.setTotalAmount(items.stream().map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity()))).reduce(BigDecimal.ZERO, BigDecimal::add));
        Order saved = repository.save(order);
        kafkaTemplate.send("order-events", new OrderCreatedEvent(saved.getId(), saved.getUserId(), saved.getTotalAmount()));
        return saved;
    }

    public List<Order> history(Long userId) {
        return repository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @KafkaListener(topics = "payment-events", groupId = "order-service")
    public void onPaymentSuccess(PaymentSuccessEvent event) {
        repository.findById(event.orderId()).ifPresent(order -> {
            order.setStatus(OrderStatus.PAID);
            repository.save(order);
        });
    }
}
