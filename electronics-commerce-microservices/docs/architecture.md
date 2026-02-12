# Architecture Decisions

## Why this decomposition
Each bounded context has independent ownership and scale profile:
- User/Auth isolated for security lifecycle.
- Product optimized for read-heavy traffic with Redis caching.
- Order handles inventory reservation and status progression.
- Payment is idempotent and event-emitting.

## Distributed transactions
Use Saga/choreography:
1. Order created + stock deduction (local tx).
2. OrderCreatedEvent emitted.
3. Payment success event advances order status to PAID.
4. Compensation path (future): stock restore + order cancel event.

## Idempotency
Payment callback resolves by `transactionId`; existing record is updated instead of duplicated.

## Retry and DLQ
Recommended Kafka enhancement:
- Add retry topic (`payment-events-retry`) and DLQ (`payment-events-dlq`).
- Configure `DefaultErrorHandler` with backoff in consumer config.

## Scalability
- Stateless services allow horizontal scaling.
- Redis reduces DB load for product reads.
- Kafka decouples order/payment write paths.
- Gateway rate limiting protects downstream services.
