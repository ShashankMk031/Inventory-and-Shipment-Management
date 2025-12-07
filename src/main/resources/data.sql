USE inventory_db;

-- Suppliers (15 realistic Indian suppliers)
INSERT INTO supplier (s_name, email, contact_person) VALUES
('TechMart Electronics Pvt Ltd','contact@techmart.in','Rajesh Kumar'),
('Global Furniture Solutions','info@globalfurniture.in','Priya Sharma'),
('Apex Manufacturing Co','sales@apexmfg.in','Amit Patel'),
('Metro Wholesale Distributors','orders@metrowholesale.in','Sneha Reddy'),
('Prime Electronics Hub','support@primeelectronics.in','Vikram Singh'),
('Urban Home Decor','contact@urbanhome.in','Ananya Iyer'),
('Swift Logistics Supplies','info@swiftlogistics.in','Karthik Menon'),
('Elite Office Solutions','sales@eliteoffice.in','Deepa Nair'),
('Mega Retail Partners','orders@megaretail.in','Arjun Desai'),
('Smart Tech Distributors','contact@smarttech.in','Neha Gupta'),
('Innovative Systems India','sales@innovativesys.in','Suresh Reddy'),
('Quality Home Furnishings','info@qualityhome.in','Lakshmi Nair'),
('Digital World Electronics','contact@digitalworld.in','Manoj Kumar'),
('Supreme Office Mart','orders@supremeoffice.in','Pooja Sharma'),
('NextGen Tech Solutions','support@nextgentech.in','Ravi Krishnan');

-- Customers (25 realistic Indian customers with major cities)
INSERT INTO customer (name, street, city, state, zip) VALUES
('Rahul Verma','12/A MG Road','Bengaluru','Karnataka','560001'),
('Priya Krishnan','45 Jubilee Hills','Hyderabad','Telangana','500033'),
('Amit Shah','78 Linking Road','Mumbai','Maharashtra','400050'),
('Sneha Reddy','23 Banjara Hills','Hyderabad','Telangana','500034'),
('Vikram Malhotra','156 Connaught Place','New Delhi','Delhi','110001'),
('Ananya Menon','89 Indiranagar','Bengaluru','Karnataka','560038'),
('Karthik Iyer','34 Anna Salai','Chennai','Tamil Nadu','600002'),
('Deepa Patel','67 Satellite Road','Ahmedabad','Gujarat','380015'),
('Arjun Nair','91 MG Road','Pune','Maharashtra','411001'),
('Neha Desai','45 Koramangala','Bengaluru','Karnataka','560095'),
('Rohan Kapoor','123 Sector 17','Chandigarh','Punjab','160017'),
('Meera Joshi','78 Viman Nagar','Pune','Maharashtra','411014'),
('Sanjay Kumar','56 Salt Lake','Kolkata','West Bengal','700064'),
('Kavya Reddy','89 Gachibowli','Hyderabad','Telangana','500032'),
('Aditya Singh','34 Whitefield','Bengaluru','Karnataka','560066'),
('Divya Sharma','67 Jayanagar','Bengaluru','Karnataka','560041'),
('Suresh Menon','123 Bandra West','Mumbai','Maharashtra','400050'),
('Lakshmi Iyer','45 T Nagar','Chennai','Tamil Nadu','600017'),
('Manoj Gupta','89 Vasant Vihar','New Delhi','Delhi','110057'),
('Pooja Reddy','34 Madhapur','Hyderabad','Telangana','500081'),
('Ravi Kumar','78 Koregaon Park','Pune','Maharashtra','411001'),
('Anjali Nair','56 HSR Layout','Bengaluru','Karnataka','560102'),
('Siddharth Patel','123 Navrangpura','Ahmedabad','Gujarat','380009'),
('Nisha Kapoor','45 Park Street','Kolkata','West Bengal','700016'),
('Varun Singh','89 Adyar','Chennai','Tamil Nadu','600020');

-- Customer phones (realistic Indian mobile numbers)
INSERT INTO customer_phone (customer_id, phone_num) VALUES
(1,'9876543210'),(1,'9876543211'),
(2,'9123456789'),(2,'9123456790'),
(3,'9988776655'),
(4,'9876512345'),
(5,'9811223344'),(5,'9811223345'),
(6,'9845678901'),
(7,'9444556677'),
(8,'9898989898'),
(9,'9765432109'),
(10,'9876501234'),
(11,'9876123456'),
(12,'9823456789'),
(13,'9830123456'),
(14,'9912345678'),
(15,'9845012345'),
(16,'9845123456'),(16,'9845123457'),
(17,'9988123456'),
(18,'9444123456'),
(19,'9811987654'),
(20,'9912876543'),
(21,'9765876543'),
(22,'9876234567'),
(23,'9898234567'),
(24,'9830234567'),
(25,'9444234567');

-- Warehouses 
INSERT INTO warehouse (street, city, state, zip, capacity, email) VALUES
('Plot 45 Electronic City Phase 1','Bengaluru','Karnataka','560100',5000,'warehouse.blr@logistics.in'),
('Survey No 123 Gachibowli','Hyderabad','Telangana','500032',4500,'warehouse.hyd@logistics.in'),
('Godown 78 Andheri MIDC','Mumbai','Maharashtra','400093',6000,'warehouse.mum@logistics.in'),
('Warehouse Complex Okhla Phase 2','New Delhi','Delhi','110020',3500,'warehouse.del@logistics.in'),
('Plot 56 Ambattur Industrial Estate','Chennai','Tamil Nadu','600058',4000,'warehouse.che@logistics.in'),
('Godown 34 Naroda GIDC','Ahmedabad','Gujarat','382330',3000,'warehouse.ahm@logistics.in'),
('Plot 89 Chakan Industrial Area','Pune','Maharashtra','410501',3800,'warehouse.pun@logistics.in'),
('Warehouse 12 Whitefield Industrial Area','Bengaluru','Karnataka','560066',4200,'warehouse.blr2@logistics.in');

-- Products 
INSERT INTO product (name, description, category, price, quantity, supplier_id) VALUES
('Dell Latitude Laptop','14-inch Business Laptop, 8GB RAM, 256GB SSD','Electronics',45000.00,150,1),
('HP LaserJet Printer','Monochrome Laser Printer with WiFi','Electronics',12500.00,80,1),
('Executive Office Chair','Ergonomic mesh back chair with lumbar support','Furniture',8500.00,200,2),
('Conference Table 8-Seater','Wooden conference table with cable management','Furniture',35000.00,45,2),
('Samsung 43" Smart TV','Full HD LED Smart TV with streaming apps','Electronics',32000.00,120,5),
('Modular Sofa Set','3-seater L-shaped sofa with cushions','Furniture',42000.00,60,6),
('Wireless Mouse & Keyboard Combo','Logitech wireless combo with USB receiver','Electronics',1500.00,500,1),
('Steel Filing Cabinet','4-drawer lockable filing cabinet','Office Supplies',6500.00,180,8),
('Whiteboard 6x4 feet','Magnetic whiteboard with marker tray','Office Supplies',3500.00,95,8),
('LED Desk Lamp','Adjustable LED lamp with USB charging port','Electronics',1200.00,300,5),
('Bookshelf 5-Tier','Wooden bookshelf with adjustable shelves','Furniture',5500.00,110,2),
('Portable Projector','HD portable projector with HDMI connectivity','Electronics',18500.00,75,10),
('MacBook Pro 13"','Apple M2 chip, 8GB RAM, 256GB SSD','Electronics',95000.00,80,11),
('Gaming Chair RGB','Racing style gaming chair with RGB lighting','Furniture',15000.00,120,12),
('Wireless Headphones','Noise cancelling Bluetooth headphones','Electronics',3500.00,250,13),
('Standing Desk Adjustable','Electric height adjustable standing desk','Furniture',28000.00,55,2),
('4K Webcam','Ultra HD webcam with auto-focus','Electronics',8500.00,150,1),
('Ergonomic Keyboard','Split ergonomic mechanical keyboard','Electronics',6500.00,180,13),
('Office Desk Organizer','Wooden desk organizer with multiple compartments','Office Supplies',1200.00,300,14),
('Laser Pointer Presenter','Wireless presenter with laser pointer','Office Supplies',2500.00,200,14);

-- Orders 
INSERT INTO orders (customer_id, order_date, delivery_date, total_amount) VALUES
(1, DATE_SUB(CURRENT_DATE(), INTERVAL 5 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 2 DAY), 0),
(2, DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 3 DAY), 0),
(3, DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 4 DAY), 0),
(4, DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 0),
(5, DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 6 DAY), 0),
(6, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 7 DAY), 0),
(7, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 0),
(8, DATE_SUB(CURRENT_DATE(), INTERVAL 6 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(9, DATE_SUB(CURRENT_DATE(), INTERVAL 7 DAY), CURRENT_DATE(), 0),
(10, DATE_SUB(CURRENT_DATE(), INTERVAL 8 DAY), DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(11, DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 4 DAY), 0),
(12, DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 0),
(13, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 6 DAY), 0),
(14, DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 2 DAY), 0),
(15, DATE_SUB(CURRENT_DATE(), INTERVAL 5 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(1, DATE_SUB(CURRENT_DATE(), INTERVAL 10 DAY), DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY), 0),
(3, DATE_SUB(CURRENT_DATE(), INTERVAL 9 DAY), DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), 0),
(6, DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 8 DAY), 0),
(9, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 7 DAY), 0),
(12, DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 6 DAY), 0),
(16, DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 3 DAY), 0),
(17, DATE_SUB(CURRENT_DATE(), INTERVAL 6 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(18, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 0),
(19, DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 4 DAY), 0),
(20, DATE_SUB(CURRENT_DATE(), INTERVAL 7 DAY), CURRENT_DATE(), 0),
(21, DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 6 DAY), 0),
(22, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 7 DAY), 0),
(23, DATE_SUB(CURRENT_DATE(), INTERVAL 5 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 2 DAY), 0),
(24, DATE_SUB(CURRENT_DATE(), INTERVAL 8 DAY), DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(25, DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 8 DAY), 0),
(2, DATE_SUB(CURRENT_DATE(), INTERVAL 9 DAY), DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY), 0),
(5, DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 3 DAY), 0),
(8, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 6 DAY), 0),
(11, DATE_SUB(CURRENT_DATE(), INTERVAL 6 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), 0),
(14, DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY), DATE_ADD(CURRENT_DATE(), INTERVAL 5 DAY), 0);

-- Order Items (multiple items per order for realism)
INSERT INTO order_item (order_id, product_id, quantity, unit_price, line_total) VALUES
-- Order 1: Rahul Verma (Bengaluru)
(1,1,2,45000.00,90000.00),
(1,7,5,1500.00,7500.00),
-- Order 2: Priya Krishnan (Hyderabad)
(2,3,10,8500.00,85000.00),
(2,4,2,35000.00,70000.00),
-- Order 3: Amit Shah (Mumbai)
(3,5,3,32000.00,96000.00),
(3,10,4,1200.00,4800.00),
-- Order 4: Sneha Reddy (Hyderabad)
(4,2,2,12500.00,25000.00),
(4,8,3,6500.00,19500.00),
-- Order 5: Vikram Malhotra (Delhi)
(5,6,1,42000.00,42000.00),
(5,11,2,5500.00,11000.00),
-- Order 6: Ananya Menon (Bengaluru)
(6,1,1,45000.00,45000.00),
(6,7,3,1500.00,4500.00),
-- Order 7: Karthik Iyer (Chennai)
(7,12,2,18500.00,37000.00),
(7,9,1,3500.00,3500.00),
-- Order 8: Deepa Patel (Ahmedabad)
(8,3,5,8500.00,42500.00),
-- Order 9: Arjun Nair (Pune)
(9,5,2,32000.00,64000.00),
(9,10,6,1200.00,7200.00),
-- Order 10: Neha Desai (Bengaluru)
(10,4,1,35000.00,35000.00),
(10,8,2,6500.00,13000.00),
-- Order 11: Rohan Kapoor (Chandigarh)
(11,1,3,45000.00,135000.00),
-- Order 12: Meera Joshi (Pune)
(12,6,2,42000.00,84000.00),
-- Order 13: Sanjay Kumar (Kolkata)
(13,2,1,12500.00,12500.00),
(13,7,10,1500.00,15000.00),
-- Order 14: Kavya Reddy (Hyderabad)
(14,11,3,5500.00,16500.00),
(14,9,2,3500.00,7000.00),
-- Order 15: Aditya Singh (Bengaluru)
(15,12,1,18500.00,18500.00),
(15,10,5,1200.00,6000.00),
-- Order 16: Rahul Verma (repeat customer)
(16,5,1,32000.00,32000.00),
-- Order 17: Amit Shah (repeat customer)
(17,3,8,8500.00,68000.00),
-- Order 18: Ananya Menon (repeat customer)
(18,2,2,12500.00,25000.00),
-- Order 19: Arjun Nair (repeat customer)
(19,4,1,35000.00,35000.00),
-- Order 20: Meera Joshi (repeat customer)
(20,1,1,45000.00,45000.00),
-- Order 21: Divya Sharma (Bengaluru)
(21,13,1,95000.00,95000.00),
(21,15,2,3500.00,7000.00),
-- Order 22: Suresh Menon (Mumbai)
(22,14,3,15000.00,45000.00),
(22,16,1,28000.00,28000.00),
-- Order 23: Lakshmi Iyer (Chennai)
(23,5,2,32000.00,64000.00),
(23,17,1,8500.00,8500.00),
-- Order 24: Manoj Gupta (Delhi)
(24,3,15,8500.00,127500.00),
-- Order 25: Pooja Reddy (Hyderabad)
(25,6,1,42000.00,42000.00),
(25,11,3,5500.00,16500.00),
-- Order 26: Ravi Kumar (Pune)
(26,18,2,6500.00,13000.00),
(26,19,5,1200.00,6000.00),
-- Order 27: Anjali Nair (Bengaluru)
(27,1,2,45000.00,90000.00),
(27,7,10,1500.00,15000.00),
-- Order 28: Siddharth Patel (Ahmedabad)
(28,12,1,18500.00,18500.00),
(28,20,3,2500.00,7500.00),
-- Order 29: Nisha Kapoor (Kolkata)
(29,2,3,12500.00,37500.00),
(29,8,2,6500.00,13000.00),
-- Order 30: Varun Singh (Chennai)
(30,4,2,35000.00,70000.00),
(30,9,1,3500.00,3500.00),
-- Order 31: Priya Krishnan (repeat - Hyderabad)
(31,13,1,95000.00,95000.00),
-- Order 32: Vikram Malhotra (repeat - Delhi)
(32,16,2,28000.00,56000.00),
(32,18,1,6500.00,6500.00),
-- Order 33: Deepa Patel (repeat - Ahmedabad)
(33,5,1,32000.00,32000.00),
(33,10,4,1200.00,4800.00),
-- Order 34: Rohan Kapoor (repeat - Chandigarh)
(34,14,2,15000.00,30000.00),
(34,15,3,3500.00,10500.00),
-- Order 35: Kavya Reddy (repeat - Hyderabad)
(35,17,1,8500.00,8500.00),
(35,20,5,2500.00,12500.00);

-- Update order totals
UPDATE orders o SET total_amount = (
  SELECT COALESCE(SUM(oi.line_total),0) FROM order_item oi WHERE oi.order_id = o.order_id
);

-- Shipments (25 shipments with various statuses and locations)
INSERT INTO shipment (order_id, warehouse_id, shipment_date, status) VALUES
-- Bengaluru shipments
(1,1,DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY),'Dispatched'),
(6,1,CURRENT_DATE(),'Scheduled'),
(10,8,DATE_SUB(CURRENT_DATE(), INTERVAL 5 DAY),'Delivered'),
(15,1,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Dispatched'),
-- Hyderabad shipments
(2,2,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
(4,2,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Scheduled'),
(14,2,DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY),'Delivered'),
-- Mumbai shipments
(3,3,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
(17,3,DATE_SUB(CURRENT_DATE(), INTERVAL 7 DAY),'Delivered'),
-- Delhi shipments
(5,4,CURRENT_DATE(),'Scheduled'),
-- Chennai shipments
(7,5,CURRENT_DATE(),'Scheduled'),
-- Ahmedabad shipments
(8,6,DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY),'Delivered'),
-- Pune shipments
(9,7,DATE_SUB(CURRENT_DATE(), INTERVAL 6 DAY),'Delivered'),
(12,7,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Dispatched'),
(19,7,CURRENT_DATE(),'Scheduled'),
-- Chandigarh shipments
(11,4,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
-- Kolkata shipments (from Delhi warehouse)
(13,4,CURRENT_DATE(),'Scheduled'),
-- Additional shipments
(16,1,DATE_SUB(CURRENT_DATE(), INTERVAL 8 DAY),'Delivered'),
(18,8,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Dispatched'),
(20,7,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
-- More Bengaluru shipments
(21,1,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
(22,8,CURRENT_DATE(),'Scheduled'),
(27,1,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Dispatched'),
-- More Mumbai shipments
(22,3,DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY),'Delivered'),
-- More Chennai shipments
(23,5,CURRENT_DATE(),'Scheduled'),
(30,5,DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY),'Dispatched'),
-- More Delhi shipments
(24,4,DATE_SUB(CURRENT_DATE(), INTERVAL 6 DAY),'Delivered'),
(32,4,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
-- More Hyderabad shipments
(25,2,DATE_SUB(CURRENT_DATE(), INTERVAL 1 DAY),'Scheduled'),
(31,2,DATE_SUB(CURRENT_DATE(), INTERVAL 7 DAY),'Delivered'),
(35,2,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
-- More Pune shipments
(26,7,DATE_SUB(CURRENT_DATE(), INTERVAL 2 DAY),'Dispatched'),
-- More Ahmedabad shipments
(28,6,DATE_SUB(CURRENT_DATE(), INTERVAL 3 DAY),'Delivered'),
(33,6,CURRENT_DATE(),'Scheduled'),
-- More Kolkata shipments (from Delhi warehouse)
(29,4,CURRENT_DATE(),'Scheduled'),
-- More Chandigarh shipments
(34,4,DATE_SUB(CURRENT_DATE(), INTERVAL 4 DAY),'Delivered');


