-- Ensure database exists (create and use once manually):
-- CREATE DATABASE inventory_db;
-- USE inventory_db;

-- Users for basic auth (optional DB table; we will use in-memory for simplicity)

-- Supplier
CREATE TABLE supplier (
  supplier_id INT AUTO_INCREMENT PRIMARY KEY,
  s_name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  contact_person VARCHAR(100) NOT NULL
);

-- Customer
CREATE TABLE customer (
  customer_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  street VARCHAR(120),
  city VARCHAR(80),
  state VARCHAR(80),
  zip VARCHAR(20)
);

CREATE TABLE customer_phone (
  customer_id INT NOT NULL,
  phone_num VARCHAR(15) NOT NULL,
  PRIMARY KEY (customer_id, phone_num),
  CONSTRAINT fk_customer_phone_customer FOREIGN KEY (customer_id) REFERENCES customer(customer_id) ON DELETE CASCADE
);

-- Warehouse
CREATE TABLE warehouse (
  warehouse_id INT AUTO_INCREMENT PRIMARY KEY,
  street VARCHAR(120),
  city VARCHAR(80),
  state VARCHAR(80),
  zip VARCHAR(20),
  capacity INT NOT NULL CHECK (capacity >= 0),
  email VARCHAR(100) NOT NULL UNIQUE
);

-- Product
CREATE TABLE product (
  product_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  description TEXT,
  category VARCHAR(50) NOT NULL,
  price DECIMAL(10,2) NOT NULL CHECK (price >= 0),
  quantity INT NOT NULL DEFAULT 0,
  supplier_id INT NOT NULL,
  CONSTRAINT fk_product_supplier FOREIGN KEY (supplier_id) REFERENCES supplier(supplier_id)
);

-- Order
CREATE TABLE orders (
  order_id INT AUTO_INCREMENT PRIMARY KEY,
  customer_id INT NOT NULL,
  order_date DATE NOT NULL DEFAULT (CURRENT_DATE()),
  delivery_date DATE,
  total_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
  CONSTRAINT fk_orders_customer FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
);

-- Order Items (associative entity)
CREATE TABLE order_item (
  order_item_id INT AUTO_INCREMENT PRIMARY KEY,
  order_id INT NOT NULL,
  product_id INT NOT NULL,
  quantity INT NOT NULL CHECK (quantity > 0),
  unit_price DECIMAL(10,2) NOT NULL CHECK (unit_price >= 0),
  line_total DECIMAL(12,2) NOT NULL,
  CONSTRAINT fk_item_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
  CONSTRAINT fk_item_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

-- Shipment (weak entity to order)
CREATE TABLE shipment (
  shipment_id INT AUTO_INCREMENT PRIMARY KEY,
  order_id INT NOT NULL,
  warehouse_id INT NOT NULL,
  shipment_date DATE NOT NULL DEFAULT (CURRENT_DATE()),
  status ENUM('Scheduled','Dispatched','Delivered') NOT NULL DEFAULT 'Scheduled',
  CONSTRAINT fk_shipment_order FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
  CONSTRAINT fk_shipment_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse(warehouse_id)
);

-- Simple indexes
CREATE INDEX idx_product_supplier ON product(supplier_id);
CREATE INDEX idx_orders_customer ON orders(customer_id);
CREATE INDEX idx_order_item_order ON order_item(order_id);
CREATE INDEX idx_shipment_order ON shipment(order_id);


-- Example inserts you can run later (copy as needed):
-- INSERT INTO supplier (s_name, email, contact_person) VALUES ('Supplier A','a@supplier.com','Person A');
-- INSERT INTO customer (name, street, city, state, zip) VALUES ('Customer A','1 A St','A City','A State','11111');
-- INSERT INTO customer_phone (customer_id, phone_num) VALUES (1,'1111111111');
-- INSERT INTO warehouse (street, city, state, zip, capacity, email) VALUES ('10 A Rd','A City','A State','11111',1000,'a@warehouse.com');
-- INSERT INTO product (name, description, category, price, quantity, supplier_id) VALUES ('Product A','Desc A','Cat A',10.00,100,1);
-- INSERT INTO orders (customer_id, order_date, delivery_date, total_amount) VALUES (1, CURRENT_DATE(), NULL, 0);
-- INSERT INTO order_item (order_id, product_id, quantity, unit_price, line_total) VALUES (1,1,2,10.00,20.00);
-- UPDATE orders o SET total_amount = (SELECT COALESCE(SUM(oi.line_total),0) FROM order_item oi WHERE oi.order_id = o.order_id);
-- INSERT INTO shipment (order_id, warehouse_id, shipment_date, status) VALUES (1,1,CURRENT_DATE(),'Scheduled');

