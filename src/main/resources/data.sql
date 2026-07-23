-- ============== CUSTOMERS ==============

INSERT INTO customers (name, mobile_number) VALUES
('customer1', '9876543210');
INSERT INTO customers (name, mobile_number) VALUES
('customer2', '9765432109');
INSERT INTO customers (name, mobile_number) VALUES
('customer3', '9654321098');
INSERT INTO customers (name, mobile_number) VALUES
('customer4', '9543210987');
INSERT INTO customers (name, mobile_number) VALUES
('customer5', '9432109876');
INSERT INTO customers (name, mobile_number) VALUES
('customer6', '9321098765');
INSERT INTO customers (name, mobile_number) VALUES
('customer7', '9210987654');
INSERT INTO customers (name, mobile_number) VALUES
('customer8', '8909876543');
INSERT INTO customers (name, mobile_number) VALUES
('customer9', '8898765432');
INSERT INTO customers (name, mobile_number) VALUES
('customer10', '8787654321');

-- ============== TRANSACTIONS ==============

-- CUSTOMER 1 (10 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 1500.50, '2026-01-05');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 2300.75, '2026-01-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 890.25, '2026-02-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 3200.00, '2026-02-28');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 1050.99, '2026-03-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 2750.50, '2026-04-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 1650.25, '2026-05-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 3100.00, '2026-06-05');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 2200.75, '2026-06-22');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (1, 1450.50, '2026-07-15');

-- CUSTOMER 2 (7 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 950.00, '2026-01-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 1800.50, '2026-02-05');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 750.25, '2026-03-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 2100.75, '2026-04-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 1350.00, '2026-05-25');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 2500.50, '2026-06-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (2, 1620.99, '2026-07-12');

-- CUSTOMER 3 (8 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 1200.00, '2026-01-08');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 850.75, '2026-01-25');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 2050.25, '2026-02-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 1400.50, '2026-03-30');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 2250.00, '2026-04-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 950.99, '2026-05-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 1850.50, '2026-06-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (3, 2300.75, '2026-07-10');

-- CUSTOMER 4 (5 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (4, 700.00, '2026-01-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (4, 1100.50, '2026-02-22');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (4, 950.25, '2026-04-08');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (4, 1600.00, '2026-05-30');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (4, 1250.75, '2026-07-08');

-- CUSTOMER 5 (6 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 850.00, '2026-01-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 1350.50, '2026-02-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 1900.25, '2026-03-25');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 800.00, '2026-04-30');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 2100.75, '2026-06-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (5, 1550.50, '2026-07-18');

-- CUSTOMER 6 (7 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 600.00, '2026-01-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 1700.50, '2026-02-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 950.99, '2026-03-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 1450.25, '2026-04-25');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 2200.00, '2026-05-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 850.50, '2026-06-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (6, 1650.75, '2026-07-14');

-- CUSTOMER 7 (8 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 1100.00, '2026-01-22');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 1600.50, '2026-02-08');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 2200.25, '2026-03-05');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 950.00, '2026-04-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 1750.75, '2026-05-12');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 2050.50, '2026-06-08');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 1300.99, '2026-06-28');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (7, 1900.25, '2026-07-20');

-- CUSTOMER 8 (6 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 800.00, '2026-01-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 1450.50, '2026-02-20');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 1050.25, '2026-04-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 1800.75, '2026-05-15');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 950.00, '2026-06-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (8, 2100.50, '2026-07-19');

-- CUSTOMER 9 (9 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 1300.00, '2026-01-06');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 950.50, '2026-02-02');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 2000.25, '2026-02-28');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 1500.75, '2026-03-18');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 1100.00, '2026-04-22');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 2250.50, '2026-05-08');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 800.99, '2026-06-02');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 1750.25, '2026-06-25');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (9, 2100.75, '2026-07-22');

-- CUSTOMER 10 (5 TRANSACTIONS)
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (10, 650.00, '2026-01-28');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (10, 1200.50, '2026-03-10');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (10, 1600.25, '2026-04-05');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (10, 950.75, '2026-05-28');
INSERT INTO transactions (customer_id, amount, transaction_date) VALUES (10, 1850.00, '2026-07-16');