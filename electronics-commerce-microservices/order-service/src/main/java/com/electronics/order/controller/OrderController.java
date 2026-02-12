package com.electronics.order.controller;

import com.electronics.order.dto.CreateOrderRequest;
import com.electronics.order.entity.Order;
import com.electronics.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestBody CreateOrderRequest request) { return service.create(request); }

    @GetMapping("/history/{userId}")
    public List<Order> history(@PathVariable Long userId) { return service.history(userId); }
}
