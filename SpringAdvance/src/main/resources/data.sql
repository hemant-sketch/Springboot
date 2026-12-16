-- sql
-- =========================================
-- INSERT 4 USERS
-- =========================================

INSERT INTO users (name, email, password, role)
SELECT 'Rahul Sharma', 'rahul@example.com', '$2a$10$/fin2Lkh.FQ/hnn.KVozPOCz/a4Cq2EdzSSvN2GxrK.F7UuH1lE/G', 'USER'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'rahul@example.com'
);

INSERT INTO users (name, email, password, role)
SELECT 'Priya Verma', 'priya@example.com', '$2a$10$/fin2Lkh.FQ/hnn.KVozPOCz/a4Cq2EdzSSvN2GxrK.F7UuH1lE/G', 'USER'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'priya@example.com'
);

INSERT INTO users (name, email, password, role)
SELECT 'Amit Kumar', 'amit@example.com', '$2a$10$/fin2Lkh.FQ/hnn.KVozPOCz/a4Cq2EdzSSvN2GxrK.F7UuH1lE/G', 'USER'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'amit@example.com'
);

INSERT INTO users (name, email, password, role)
SELECT 'Sneha Patel', 'sneha@example.com', '$2a$10$/fin2Lkh.FQ/hnn.KVozPOCz/a4Cq2EdzSSvN2GxrK.F7UuH1lE/G', 'USER'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'sneha@example.com'
);

-- Insert 1 ADMIN

INSERT INTO users (name, email, password, role)
SELECT
    'Admin User',
    'admin@example.com',
    '$2a$10$/fin2Lkh.FQ/hnn.KVozPOCz/a4Cq2EdzSSvN2GxrK.F7UuH1lE/G',
    'ADMIN'
    WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'admin@example.com'
);


-- =========================================
-- INSERT 10 PRODUCTS
-- =========================================

INSERT INTO products (name, price, active)
SELECT 'Laptop', 65000.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Laptop'
);

INSERT INTO products (name, price, active)
SELECT 'Wireless Mouse', 1200.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Wireless Mouse'
);

INSERT INTO products (name, price, active)
SELECT 'Mechanical Keyboard', 3500.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Mechanical Keyboard'
);

INSERT INTO products (name, price, active)
SELECT 'Monitor', 15000.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Monitor'
);

INSERT INTO products (name, price, active)
SELECT 'Headphones', 2500.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Headphones'
);

INSERT INTO products (name, price, active)
SELECT 'Smartphone', 45000.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Smartphone'
);

INSERT INTO products (name, price, active)
SELECT 'USB-C Hub', 1800.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'USB-C Hub'
);

INSERT INTO products (name, price, active)
SELECT 'Webcam', 3200.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Webcam'
);

INSERT INTO products (name, price, active)
SELECT 'Old Keyboard', 999.00, FALSE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Old Keyboard'
);

INSERT INTO products (name, price, active)
SELECT 'Gaming Chair', 12000.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Gaming Chair'
);


-- =========================================
-- INSERT 8 ORDERS
-- =========================================

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'rahul@example.com'
WHERE p.name = 'Laptop'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'rahul@example.com'
WHERE p.name = 'Wireless Mouse'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'priya@example.com'
WHERE p.name = 'Mechanical Keyboard'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'priya@example.com'
WHERE p.name = 'Monitor'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'amit@example.com'
WHERE p.name = 'Headphones'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'amit@example.com'
WHERE p.name = 'Smartphone'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'sneha@example.com'
WHERE p.name = 'USB-C Hub'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);

INSERT INTO orders (product_id, user_id, price_at_purchase)
SELECT p.id, u.id, p.price
FROM products p
JOIN users u ON u.email = 'sneha@example.com'
WHERE p.name = 'Webcam'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_id = p.id AND o.user_id = u.id
);
