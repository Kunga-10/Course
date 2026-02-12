package com.electronics.order.dto;

import java.util.List;

public record CreateOrderRequest(Long userId, List<Item> items) {
    public record Item(Long productId, Integer quantity) {}
}
