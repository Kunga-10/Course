# Electronics E-Commerce Microservices (Spring Cloud)

Production-grade reference implementation for an electronics marketplace.

## Services
- **eureka-server**: service discovery
- **api-gateway**: JWT validation, centralized routing, rate limiting, CORS
- **user-service**: registration/login, BCrypt password hashing, JWT issuing, role model
- **product-service**: product catalog, search/pagination, Redis caching
- **order-service**: order placement/history/status, Feign orchestration, Kafka order events
- **payment-service**: payment lifecycle + callback + payment success events

## Architecture Highlights
- Database-per-service (MySQL isolated schemas/containers)
- Synchronous orchestration via OpenFeign (Order -> User/Product)
- Event-driven async integration via Kafka (`order-events`, `payment-events`)
- Caching via Redis (`product::all`, `product::{id}`)
- Resilience4j circuit breaker hooks for product dependency
- Flyway migrations in each service
- OpenAPI support via springdoc
- Actuator endpoints enabled for health/metrics

## Local Setup
1. Build all modules:
   ```bash
   cd electronics-commerce-microservices
   mvn clean package -DskipTests
   ```
2. Start platform:
   ```bash
   docker compose up --build -d
   ```
3. Validate core endpoints:
   - Eureka: `http://localhost:8761`
   - Gateway health: `http://localhost:8080/actuator/health`
4. Import Postman collection from `postman/electronics-ecommerce.postman_collection.json`.

Detailed artifacts are in `docs/`.
