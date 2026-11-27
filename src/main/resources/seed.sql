-- Products
INSERT IGNORE INTO product (sku, name, description, stock) VALUES
('SKU-1001', 'Wireless Mouse', 'Wireless USB mouse', 50),
('SKU-1002', 'Mechanical Keyboard', 'USB mechanical keyboard', 30),
('SKU-1003', 'USB-C Cable', '1 metre USB-C cable', 100),
('SKU-1004', 'Laptop Stand', 'Adjustable laptop stand', 20);

-- Opening stock (inbound movements)
INSERT INTO stock_ledger
    (sku, quantity, direction, delivery_id, created_at)
VALUES
('SKU-1001', 50, 'in', 'DEL-1001', CURRENT_TIMESTAMP),
('SKU-1002', 30, 'in', 'DEL-1002', CURRENT_TIMESTAMP),
('SKU-1003', 100, 'in', 'DEL-1003', CURRENT_TIMESTAMP),
('SKU-1004', 25, 'in', 'DEL-1004', CURRENT_TIMESTAMP);

-- Outbound movements
INSERT INTO stock_ledger
    (sku, quantity, direction, delivery_id, created_at)
VALUES
('SKU-1001', 5, 'out', 'ORDER-1001', CURRENT_TIMESTAMP),
('SKU-1002', 3, 'out', 'ORDER-1002', CURRENT_TIMESTAMP),
('SKU-1003', 20, 'out', 'ORDER-1003', CURRENT_TIMESTAMP);