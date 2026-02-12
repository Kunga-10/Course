# Kafka Event Payloads

## `order-events` : `OrderCreatedEvent`
```json
{
  "orderId": 101,
  "userId": 7,
  "totalAmount": 15999.99
}
```

## `payment-events` : `PaymentSuccessEvent`
```json
{
  "orderId": 101,
  "transactionId": "pay_rzp_2399af"
}
```
