# OpenFeign Examples

## Order -> Product
```java
@FeignClient(name = "product-service")
public interface ProductClient {
    @PostMapping("/api/products/stock/deduct")
    void deductStock(@RequestBody StockDeductRequest request);
}
```

## Order -> User
```java
@FeignClient(name = "user-service")
public interface UserClient {
    @GetMapping("/api/users/{userId}/exists")
    Boolean exists(@PathVariable Long userId);
}
```
