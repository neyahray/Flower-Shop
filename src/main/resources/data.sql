INSERT INTO flowers (flower_name, flower_category, flower_color, flower_stem_size, flower_price, stock_quantity, image_url)
VALUES ('Red Rose', 'Rose', 'Red', 60.00, 2.00, 50, '/css/images/red-rose.jpg'),
('Pink Peony', 'Peony', 'Pink', 40.00, 5.00, 20, '/css/images/pink-peony.jpg'),
('Pink Tulip', 'Tulip', 'Pink', 35.00, 1.80, 60, '/css/images/pink-tulip.jpg'),
('Sunflower', 'Sunflower', 'Yellow', 80.00, 3.50, 25, '/css/images/yellow-sunflower.jpg'),
('Lotus', 'Lotus', 'Pink', 45.00, 6.00, 12, '/css/images/pink-lotus.jpg'),
('Blue Rose', 'Rose', 'Blue', 50.00, 4.00, 18, '/css/images/blue-rose.jpg'),
('Pink Rose', 'Rose', 'Pink', 50.00, 4.00, 18, '/css/images/pink-rose.jpg'),
('White Rose', 'Rose', 'White', 50.00, 4.00, 18, '/css/images/white-rose.jpg');

INSERT INTO customers (customer_name, phone)
VALUES ('Ayana', '0221013030'),
('Dariia', '0998213333');

INSERT INTO employees (employee_name, employee_position)
VALUES ('Sabina', 'Florist'),
('Aibek', 'Courier');

INSERT INTO suppliers (company_name)
VALUES ('Flora Company'),
('Green Field');

INSERT INTO supplier_flowers (supplier_id, flower_id)
VALUES (1, 1), (1, 2), (1, 3), (1, 5),
(2, 1), (2, 4), (2, 6);