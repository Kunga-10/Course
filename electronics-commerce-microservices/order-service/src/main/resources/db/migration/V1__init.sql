CREATE TABLE orders (id BIGINT AUTO_INCREMENT PRIMARY KEY, user_id BIGINT, status VARCHAR(20), total_amount DECIMAL(10,2), created_at TIMESTAMP);
CREATE TABLE order_item (id BIGINT AUTO_INCREMENT PRIMARY KEY, product_id BIGINT, quantity INT, unit_price DECIMAL(10,2));
