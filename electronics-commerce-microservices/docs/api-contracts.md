# API Contracts

## User Service
- `POST /api/auth/register` - register user
- `POST /api/auth/login` - issue JWT

## Product Service
- `GET /api/products?search=&page=&size=` - list/search products
- `GET /api/products/{id}` - product details
- `POST /api/products` - create product (ADMIN)
- `PUT /api/products/{id}` - update product (ADMIN)
- `DELETE /api/products/{id}` - delete product (ADMIN)

## Order Service
- `POST /api/orders` - create order
- `GET /api/orders/history/{userId}` - order history

## Payment Service
- `POST /api/payments/create?orderId=&amount=` - initiate payment
- `POST /api/payments/callback?transactionId=&orderId=&success=` - payment callback
