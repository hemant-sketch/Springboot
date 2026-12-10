-- Insert 4 users
INSERT INTO users (name, email)
SELECT 'Rahul Sharma', 'rahul@example.com'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'rahul@example.com'
);

INSERT INTO users (name, email)
SELECT 'Priya Verma', 'priya@example.com'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'priya@example.com'
);

INSERT INTO users (name, email)
SELECT 'Amit Kumar', 'amit@example.com'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'amit@example.com'
);

INSERT INTO users (name, email)
SELECT 'Sneha Patel', 'sneha@example.com'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'sneha@example.com'
);


-- Insert 8 orders
INSERT INTO orders (product_name, user_id)
SELECT 'Laptop', u.id
FROM users u
WHERE u.email = 'rahul@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Laptop'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Wireless Mouse', u.id
FROM users u
WHERE u.email = 'rahul@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Wireless Mouse'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Mechanical Keyboard', u.id
FROM users u
WHERE u.email = 'priya@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Mechanical Keyboard'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Monitor', u.id
FROM users u
WHERE u.email = 'priya@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Monitor'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Headphones', u.id
FROM users u
WHERE u.email = 'amit@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Headphones'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Smartphone', u.id
FROM users u
WHERE u.email = 'amit@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Smartphone'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'USB-C Hub', u.id
FROM users u
WHERE u.email = 'sneha@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'USB-C Hub'
    AND o.user_id = u.id
);

INSERT INTO orders (product_name, user_id)
SELECT 'Webcam', u.id
FROM users u
WHERE u.email = 'sneha@example.com'
AND NOT EXISTS (
    SELECT 1 FROM orders o
    WHERE o.product_name = 'Webcam'
    AND o.user_id = u.id
);
