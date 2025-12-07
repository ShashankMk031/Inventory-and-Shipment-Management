Project Purpose
An offline-capable Inventory and Shipment Management System for academic presentation.
Tracks suppliers, products, customers (with multiple phones), warehouses, orders (with line items), and shipments (with status).
Minimal UI using static HTML/CSS/JS; backend with Spring Boot REST APIs; MySQL for persistence.
Technology Stack
Backend: Java 17+, Spring Boot 3 (web, security, JDBC)
Database: MySQL 8 (or MySQL from XAMPP)
Frontend: Static HTML/CSS/JavaScript (Fetch API)
Build: Maven
Auth: HTTP Basic, in-memory admin user
Authentication and Security
Protected endpoints: /api/** require Basic Auth.
In-memory admin credentials:
Username: admin
Password: admin123
Public pages: /static/welcome.html, /static/login.html, /static/** assets
Frontend stores Basic auth token in sessionStorage as auth, attached to fetch requests.
Database Schema (MySQL)
Database name: inventory_db
Tables and key fields:
1) supplier
supplier_id INT PK AUTO_INCREMENT
s_name VARCHAR(100) NOT NULL
email VARCHAR(100) NOT NULL UNIQUE
contact_person VARCHAR(100) NOT NULL
2) customer
customer_id INT PK AUTO_INCREMENT
name VARCHAR(100) NOT NULL
street VARCHAR(120), city VARCHAR(80), state VARCHAR(80), zip VARCHAR(20)
3) customer_phone
customer_id INT NOT NULL FK -> customer(customer_id) ON DELETE CASCADE
phone_num VARCHAR(15) NOT NULL
Composite PK: (customer_id, phone_num)
4) warehouse
warehouse_id INT PK AUTO_INCREMENT
street VARCHAR(120), city VARCHAR(80), state VARCHAR(80), zip VARCHAR(20)
capacity INT NOT NULL CHECK (capacity >= 0)
email VARCHAR(100) NOT NULL UNIQUE
5) product
product_id INT PK AUTO_INCREMENT
name VARCHAR(150) NOT NULL
description TEXT
category VARCHAR(50) NOT NULL
price DECIMAL(10,2) NOT NULL CHECK (price >= 0)
quantity INT NOT NULL DEFAULT 0
supplier_id INT NOT NULL FK -> supplier(supplier_id)
6) orders
order_id INT PK AUTO_INCREMENT
customer_id INT NOT NULL FK -> customer(customer_id)
order_date DATE NOT NULL DEFAULT CURRENT_DATE()
delivery_date DATE NULL
total_amount DECIMAL(12,2) NOT NULL DEFAULT 0
7) order_item
order_item_id INT PK AUTO_INCREMENT
order_id INT NOT NULL FK -> orders(order_id) ON DELETE CASCADE
product_id INT NOT NULL FK -> product(product_id)
quantity INT NOT NULL CHECK (quantity > 0)
unit_price DECIMAL(10,2) NOT NULL CHECK (unit_price >= 0)
line_total DECIMAL(12,2) NOT NULL
8) shipment
shipment_id INT PK AUTO_INCREMENT
order_id INT NOT NULL FK -> orders(order_id) ON DELETE CASCADE
warehouse_id INT NOT NULL FK -> warehouse(warehouse_id)
shipment_date DATE NOT NULL DEFAULT CURRENT_DATE()
status ENUM('Scheduled','Dispatched','Delivered') NOT NULL DEFAULT 'Scheduled'
Indexes:
idx_product_supplier on product(supplier_id)
idx_orders_customer on orders(customer_id)
idx_order_item_order on order_item(order_id)
idx_shipment_order on shipment(order_id)
Notes about constraints and deletes:
Deleting a customer cascades to customer_phone.
Deleting an order cascades to order_item and shipment rows for that order.
Deleting a supplier, product, or warehouse is subject to FK constraints; you must remove dependent rows (products for a supplier, order_items for a product, shipments for a warehouse) first.
Backend: REST API Endpoints
Base path: /api
Health:
GET /api/ping → { "status": "ok" }
Suppliers (/api/suppliers):
GET /api/suppliers → list all
GET /api/suppliers/{id} → get by id
POST /api/suppliers → create
PUT /api/suppliers/{id} → update
DELETE /api/suppliers/{id} → delete
Products (/api/products):
GET /api/products
GET /api/products/{id}
POST /api/products
PUT /api/products/{id}
DELETE /api/products/{id}
Customers (/api/customers):
GET /api/customers
GET /api/customers/{id}
POST /api/customers
PUT /api/customers/{id}
DELETE /api/customers/{id}
GET /api/customers/{id}/phones → list phones for customer
POST /api/customers/{id}/phones → add phone (body is raw string or JSON string)
DELETE /api/customers/{id}/phones/{phone} → remove phone
Warehouses (/api/warehouses):
GET /api/warehouses
GET /api/warehouses/{id}
POST /api/warehouses
PUT /api/warehouses/{id}
DELETE /api/warehouses/{id}
Orders (/api/orders):
GET /api/orders
GET /api/orders/{id}
POST /api/orders → creates with order_date=CurrentDate, delivery_date optional, total_amount=0
PUT /api/orders/{id} → update customer_id and delivery_date
DELETE /api/orders/{id}
GET /api/orders/{id}/items → list items
POST /api/orders/{id}/items → add item { productId, quantity, unitPrice }, auto line_total; triggers total_amount recalculation
DELETE /api/orders/{id}/items/{itemId} → delete item; triggers total_amount recalculation
Shipments (/api/shipments):
GET /api/shipments
GET /api/shipments/{id}
POST /api/shipments → creates with shipment_date=CurrentDate; body: { orderId, warehouseId, status }
PATCH /api/shipments/{id}/status → body { "status": "Scheduled"|"Dispatched"|"Delivered" }
DELETE /api/shipments/{id}
Implementation approach:
JDBC Template repositories mapping SQL rows to simple POJOs.
Controllers return ResponseEntity with appropriate status codes.
Order totals are automatically recalculated on add/delete item.
Frontend Pages (Static)
Location: src/main/resources/static/
welcome.html: Landing page; link to login
login.html: Minimal login; stores Base64 token in sessionStorage
dashboard.html: Links to all domain pages (Suppliers, Products, Customers, Warehouses, Orders, Shipments)
CRUD pages:
suppliers.html: List, create, update (ID in field), delete
products.html: List, create, update (ID in field), delete
customers.html: List with address and phones; create/update customer; delete customer; add phone prompt per customer
warehouses.html: List, create, update (ID in field), delete
orders.html: List/create orders; select order to manage items; add item (product, qty, unit price); delete item; order totals auto-refresh
shipments.html: List/create shipments; set status via buttons; delete shipment
Notes:
All pages verify sessionStorage.auth; if missing, redirect to login.
Fetch requests include Authorization: Basic <token>.
Simple CSS inline for a clean minimal look.
Configuration Files
src/main/resources/application.properties (key entries):
spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=inv_user
spring.datasource.password=InvPass123!
SQL init: spring.sql.init.mode=never (manual schema to avoid “table exists” failures)
Tomcat port: server.port=8080
src/main/resources/schema.sql:
Contains table DDL and example commented INSERTs for later use
We removed auto seed execution to keep DB clean for demos
Start Script
start_project.sh
Purpose: Create DB and user, then start the app in one command
Defaults:
Root user: root
Root password: 123456798 (as you provided; override via env)
DB name: inventory_db
App DB user: inv_user
App DB password: InvPass123! (strong enough for MySQL default policies)
Host/port: 127.0.0.1:3306
Behavior:
Drops existing inv_user and recreates with the strong password
Grants full privileges on inventory_db to inv_user
Starts Spring Boot with Maven
Usage:
Start MySQL service (XAMPP or brew)
Run:
cd "/Users/shashankmk/Documents/5th sem Notes/DBMS Mini Project"
./start_project.sh
Optional environment overrides before running:
export MYSQL_ROOT_USER=root
export MYSQL_ROOT_PWD=123456798
export MYSQL_HOST=127.0.0.1
export MYSQL_PORT=3306
export DB_NAME=inventory_db
export DB_USER=inv_user
export DB_PASS=InvPass123!
Insert Examples (Manual, when needed)
Supplier:
INSERT INTO supplier (s_name, email, contact_person) VALUES ('Supplier A','a@supplier.com','Person A');
Customer + phone:
INSERT INTO customer (name, street, city, state, zip) VALUES ('Customer A','1 A St','A City','A State','11111');
INSERT INTO customer_phone (customer_id, phone_num) VALUES (LAST_INSERT_ID(), '1111111111');
Warehouse:
INSERT INTO warehouse (street, city, state, zip, capacity, email) VALUES ('10 A Rd','A City','A State','11111',1000,'a@warehouse.com');
Product:
INSERT INTO product (name, description, category, price, quantity, supplier_id) VALUES ('Product A','Desc A','Cat A',10.00,100,1);
Order + item + recalc:
INSERT INTO orders (customer_id, order_date, delivery_date, total_amount) VALUES (1, CURRENT_DATE(), NULL, 0);
INSERT INTO order_item (order_id, product_id, quantity, unit_price, line_total) VALUES (LAST_INSERT_ID(), 1, 2, 10.00, 20.00);
UPDATE orders o SET total_amount = (SELECT COALESCE(SUM(oi.line_total),0) FROM order_item oi WHERE oi.order_id = o.order_id) WHERE o.order_id = o.order_id;
Shipment:
INSERT INTO shipment (order_id, warehouse_id, shipment_date, status) VALUES (1, 1, CURRENT_DATE(), 'Scheduled');
Offline Operation
After the first successful Maven build (which downloads deps), future runs can be done fully offline.
MySQL runs locally; no internet needed to operate.
Known Issues / Notes you raised
“Update button doesn’t work” in some pages: The update actions expect the ID field to be filled with an existing ID before clicking “Update.” If filled and still not working for a specific page, we can debug that page by checking:
Browser console for fetch errors (401 if not logged in, 400/404 if IDs invalid)
API logs in the Spring Boot console
“Default 5 tuples” and delete problems: We disabled automatic seeding; if you already inserted rows manually, deletes may be blocked by foreign keys. For example:
Deleting a product that has order_item rows will fail unless related items are deleted first.
Deleting a warehouse with shipments will fail unless shipments are deleted first.
Deleting an order will cascade delete its order_item and shipment rows (by design).
How to Demo
Start MySQL service, then: ./start_project.sh
Open Welcome → Login (admin/admin123) → Dashboard
Show each module:
Suppliers: add, update (enter ID), delete
Products: add, update, delete
Customers: add, update, add phone, delete
Warehouses: add, update, delete
Orders: create, select order, add items (auto total), delete items
Shipments: create, update status (Scheduled/Dispatched/Delivered), delete
Future Enhancements (optional)
Form validation and friendlier error feedback to users
Client-side search/filter and pagination
Derived inventory via a stock_transaction table (debits/credits)
Role-based access (Admin/Viewer)
Server-side unit tests for repositories/controllers
Packaging via Maven Wrapper for fully deterministic builds
If you want, I can now:
Inspect and fix the specific Update button you saw failing (tell me which page and what you typed).
Clean your existing DB rows or provide SQL to remove any demo data causing FK constraints.