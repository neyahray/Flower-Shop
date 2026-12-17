DROP TABLE IF EXISTS supplier_flowers CASCADE;
DROP TABLE IF EXISTS order_items CASCADE;
DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS suppliers CASCADE;
DROP TABLE IF EXISTS employees CASCADE;
DROP TABLE IF EXISTS customers CASCADE;
DROP TABLE IF EXISTS flowers CASCADE;

CREATE TABLE flowers (
    flower_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    flower_name VARCHAR(50) NOT NULL UNIQUE,
    flower_category VARCHAR(30) NOT NULL,
    flower_color VARCHAR(30) NOT NULL,
    flower_stem_size NUMERIC(10, 2) NOT NULL,
    flower_price NUMERIC(10, 2) NOT NULL CHECK (flower_price >= 0),
    stock_quantity INT NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
    image_url VARCHAR(255)
);

CREATE TABLE customers (
    customer_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE employees (
    employee_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    employee_name VARCHAR(50) NOT NULL,
    employee_position VARCHAR(50) NOT NULL
);

CREATE TABLE suppliers (
    supplier_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_name VARCHAR(80) NOT NULL UNIQUE
);

-- Customer 1:N Order, Employee 1:N Order
CREATE TABLE orders (
    order_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_id INT NOT NULL REFERENCES customers (customer_id),
    employee_id INT REFERENCES employees (employee_id) ON DELETE SET NULL,
    status VARCHAR(10) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'CONFIRMED', 'COMPLETED', 'CANCELLED')),
    priority VARCHAR(10) NOT NULL DEFAULT 'REGULAR' CHECK (priority IN ('REGULAR', 'URGENT')),
    priority_fee NUMERIC(10, 2) NOT NULL DEFAULT 0 CHECK (priority_fee >= 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Order N:M Flower. unit_price is the price at the time of the order.
CREATE TABLE order_items (
    order_item_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id INT NOT NULL REFERENCES orders (order_id) ON DELETE CASCADE,
    flower_id INT NOT NULL REFERENCES flowers (flower_id),
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(10, 2) NOT NULL CHECK (unit_price >= 0),
    UNIQUE (order_id, flower_id)
);

-- Supplier N:M Flower
CREATE TABLE supplier_flowers (
    supplier_id INT NOT NULL REFERENCES suppliers (supplier_id) ON DELETE CASCADE,
    flower_id INT NOT NULL REFERENCES flowers (flower_id) ON DELETE CASCADE,
    PRIMARY KEY (supplier_id, flower_id)
);
