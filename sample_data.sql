-- ============================================
-- Inventory Management System - Sample Data
-- ============================================

USE inventory_db;

-- ============================================
-- Insert Users
-- Default credentials: admin / admin123
-- ============================================
INSERT INTO users (username, password, full_name, role) VALUES
('admin', 'admin123', 'Administrator', 'ADMIN'),
('user1', 'user123', 'John Doe', 'USER'),
('user2', 'user123', 'Jane Smith', 'USER');

-- ============================================
-- Insert Sample Items
-- ============================================
-- ============================================
-- Insert Categories
-- ============================================
INSERT INTO categories (id, name, description) VALUES
(1, 'Electronics', 'Electronic devices and accessories'),
(2, 'Office Supplies', 'Stationery and office consumables'),
(3, 'Furniture', 'Office furniture and equipment');

-- ============================================
-- Insert Sample Items
-- ============================================
INSERT INTO items (item_code, item_name, category_id, quantity, unit_price, description) VALUES
-- Electronics (Category ID: 1)
('ELEC-001', 'Laptop Dell Inspiron 15', 1, 25, 8500000.00, 'Intel Core i5, 8GB RAM, 512GB SSD'),
('ELEC-002', 'Mouse Logitech M185', 1, 150, 125000.00, 'Wireless mouse with USB receiver'),
('ELEC-003', 'Keyboard Mechanical RGB', 1, 45, 750000.00, 'Gaming keyboard with RGB backlight'),
('ELEC-004', 'Monitor LG 24 inch', 1, 30, 2500000.00, 'Full HD IPS panel, 75Hz'),
('ELEC-005', 'Webcam Logitech C920', 1, 20, 1200000.00, 'Full HD 1080p webcam'),

-- Office Supplies (Category ID: 2)
('OFF-001', 'Printer HP LaserJet', 2, 15, 3500000.00, 'Monochrome laser printer'),
('OFF-002', 'Paper A4 80gsm (Ream)', 2, 200, 45000.00, '500 sheets per ream'),
('OFF-003', 'Stapler Heavy Duty', 2, 50, 85000.00, 'Can staple up to 100 sheets'),
('OFF-004', 'Whiteboard Marker Set', 2, 100, 35000.00, 'Set of 4 colors'),
('OFF-005', 'File Folder Plastic', 2, 300, 15000.00, 'A4 size, various colors'),

-- Furniture (Category ID: 3)
('FURN-001', 'Office Chair Ergonomic', 3, 40, 1500000.00, 'Adjustable height, lumbar support'),
('FURN-002', 'Desk Standing Adjustable', 3, 12, 4500000.00, 'Electric height adjustment'),
('FURN-003', 'Filing Cabinet 4 Drawer', 3, 8, 2200000.00, 'Steel construction, lockable'),
('FURN-004', 'Meeting Table 6 Person', 3, 5, 3800000.00, 'Wooden table, 180x90cm'),
('FURN-005', 'Bookshelf 5 Tier', 3, 18, 950000.00, 'Wooden bookshelf, 180cm height');

-- ============================================
-- End of Sample Data
-- ============================================
