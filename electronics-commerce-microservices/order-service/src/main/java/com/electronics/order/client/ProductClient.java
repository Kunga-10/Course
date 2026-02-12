package com.electronics.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "product-service")
public interface ProductClient {
    @PostMapping("/api/products/stock/deduct")
    void deductStock(@RequestBody StockDeductRequest request);

    record StockDeductRequest(Long productId, Integer quantity) {}
}
