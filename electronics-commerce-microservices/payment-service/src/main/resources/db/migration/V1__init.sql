CREATE TABLE payment (id BIGINT AUTO_INCREMENT PRIMARY KEY, order_id BIGINT, razorpay_order_id VARCHAR(255), transaction_id VARCHAR(255), amount DECIMAL(10,2), status VARCHAR(20));
