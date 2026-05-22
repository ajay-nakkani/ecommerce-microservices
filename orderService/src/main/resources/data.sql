-- Insert Orders
INSERT INTO orders (id, order_status, total_price) VALUES
(1, 'CONFIRMED', 1200.00),
(2, 'PENDING', 450.00),
(3, 'DELIVERED', 980.00),
(4, 'CANCELLED', 300.00),
(5, 'CONFIRMED', 1500.00),
(6, 'DELIVERED', 2200.00),
(7, 'PENDING', 750.00),
(8, 'CONFIRMED', 640.00),
(9, 'DELIVERED', 1800.00),
(10, 'CANCELLED', 500.00);


-- Insert Order Items
INSERT INTO order_item (id, product_id, quantity, order_id) VALUES

-- Order 1
(1, 101, 2, 1),
(2, 102, 1, 1),

-- Order 2
(3, 103, 3, 2),

-- Order 3
(4, 104, 1, 3),
(5, 105, 2, 3),

-- Order 4
(6, 106, 1, 4),

-- Order 5
(7, 107, 4, 5),
(8, 108, 1, 5),

-- Order 6
(9, 109, 5, 6),

-- Order 7
(10, 110, 2, 7),

-- Order 8
(11, 111, 1, 8),
(12, 112, 2, 8),

-- Order 9
(13, 113, 3, 9),

-- Order 10
(14, 114, 2, 10);


