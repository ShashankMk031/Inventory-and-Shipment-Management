# Sample Data Reference

This document describes the realistic sample data loaded into the Inventory Management System.

## 📊 Data Summary

- **15 Suppliers** - Indian companies with realistic names and contacts
- **25 Customers** - Indian names with addresses in major cities across India
- **8 Warehouses** - Located in major Indian cities (Bengaluru, Hyderabad, Mumbai, Delhi, Chennai, Ahmedabad, Pune)
- **20 Products** - Electronics, Furniture, and Office Supplies with realistic prices
- **35 Orders** - From various customers with multiple items per order
- **45+ Shipments** - With different statuses (Scheduled, Dispatched, Delivered) across all locations

## 🏙️ Cities Covered

### Customer Locations (Delivery Destinations)
- **Bengaluru, Karnataka** - 4 customers
- **Hyderabad, Telangana** - 3 customers
- **Mumbai, Maharashtra** - 1 customer
- **Pune, Maharashtra** - 2 customers
- **New Delhi, Delhi** - 1 customer
- **Chennai, Tamil Nadu** - 1 customer
- **Ahmedabad, Gujarat** - 1 customer
- **Chandigarh, Punjab** - 1 customer
- **Kolkata, West Bengal** - 1 customer

### Warehouse Locations (Shipment Origins)
- **Bengaluru, Karnataka** - 2 warehouses
- **Hyderabad, Telangana** - 1 warehouse
- **Mumbai, Maharashtra** - 1 warehouse
- **New Delhi, Delhi** - 1 warehouse
- **Chennai, Tamil Nadu** - 1 warehouse
- **Ahmedabad, Gujarat** - 1 warehouse
- **Pune, Maharashtra** - 1 warehouse

## 👥 Sample Customers

1. **Rahul Verma** - Bengaluru, Karnataka
2. **Priya Krishnan** - Hyderabad, Telangana
3. **Amit Shah** - Mumbai, Maharashtra
4. **Sneha Reddy** - Hyderabad, Telangana
5. **Vikram Malhotra** - New Delhi, Delhi
6. **Ananya Menon** - Bengaluru, Karnataka
7. **Karthik Iyer** - Chennai, Tamil Nadu
8. **Deepa Patel** - Ahmedabad, Gujarat
9. **Arjun Nair** - Pune, Maharashtra
10. **Neha Desai** - Bengaluru, Karnataka
11. **Rohan Kapoor** - Chandigarh, Punjab
12. **Meera Joshi** - Pune, Maharashtra
13. **Sanjay Kumar** - Kolkata, West Bengal
14. **Kavya Reddy** - Hyderabad, Telangana
15. **Aditya Singh** - Bengaluru, Karnataka

## 🏢 Sample Suppliers

1. **TechMart Electronics Pvt Ltd** - Contact: Rajesh Kumar
2. **Global Furniture Solutions** - Contact: Priya Sharma
3. **Apex Manufacturing Co** - Contact: Amit Patel
4. **Metro Wholesale Distributors** - Contact: Sneha Reddy
5. **Prime Electronics Hub** - Contact: Vikram Singh
6. **Urban Home Decor** - Contact: Ananya Iyer
7. **Swift Logistics Supplies** - Contact: Karthik Menon
8. **Elite Office Solutions** - Contact: Deepa Nair
9. **Mega Retail Partners** - Contact: Arjun Desai
10. **Smart Tech Distributors** - Contact: Neha Gupta

## 📦 Sample Products

### Electronics
- Dell Latitude Laptop - ₹45,000
- HP LaserJet Printer - ₹12,500
- Samsung 43" Smart TV - ₹32,000
- Wireless Mouse & Keyboard Combo - ₹1,500
- LED Desk Lamp - ₹1,200
- Portable Projector - ₹18,500

### Furniture
- Executive Office Chair - ₹8,500
- Conference Table 8-Seater - ₹35,000
- Modular Sofa Set - ₹42,000
- Bookshelf 5-Tier - ₹5,500

### Office Supplies
- Steel Filing Cabinet - ₹6,500
- Whiteboard 6x4 feet - ₹3,500

## 🚚 Shipment Status Distribution

- **Scheduled**: 7 shipments (awaiting dispatch)
- **Dispatched**: 10 shipments (in transit)
- **Delivered**: 8 shipments (completed)

## 🧪 Testing the Location Filter

### Test Case 1: Filter by Customer City
**Input**: City = "Bengaluru", Filter Type = "Customer Location"
**Expected**: 5 shipments going to Bengaluru customers

### Test Case 2: Filter by Customer State
**Input**: State = "Telangana", Filter Type = "Customer Location"
**Expected**: 3 shipments going to Telangana (Hyderabad)

### Test Case 3: Filter by Warehouse City
**Input**: City = "Bengaluru", Filter Type = "Warehouse Location"
**Expected**: 5 shipments from Bengaluru warehouses

### Test Case 4: Filter by Status
**Input**: City = "Hyderabad", Status = "Delivered", Filter Type = "Customer Location"
**Expected**: 1 delivered shipment to Hyderabad

### Test Case 5: Partial City Match
**Input**: City = "Beng", Filter Type = "Customer Location"
**Expected**: All Bengaluru shipments (partial match works)

## 📝 Loading the Sample Data

### Option 1: Using the Helper Script
```bash
./load_sample_data.sh
```

### Option 2: Manual Load
```bash
# Make sure MySQL is running
# Then run:
mysql -u root -p inventory_db < src/main/resources/data.sql
```

### Option 3: From Application Startup
Update `application.properties`:
```properties
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql
```

## 🔍 Useful SQL Queries

### View all shipments with customer locations
```sql
SELECT s.shipment_id, s.status, c.name, c.city, c.state
FROM shipment s
JOIN orders o ON s.order_id = o.order_id
JOIN customer c ON o.customer_id = c.customer_id
ORDER BY s.shipment_id;
```

### View all shipments with warehouse locations
```sql
SELECT s.shipment_id, s.status, w.city, w.state
FROM shipment s
JOIN warehouse w ON s.warehouse_id = w.warehouse_id
ORDER BY s.shipment_id;
```

### Count shipments by customer city
```sql
SELECT c.city, c.state, COUNT(*) as shipment_count
FROM shipment s
JOIN orders o ON s.order_id = o.order_id
JOIN customer c ON o.customer_id = c.customer_id
GROUP BY c.city, c.state
ORDER BY shipment_count DESC;
```

## 💡 Tips

1. **Case-insensitive search**: The filter supports case-insensitive matching
2. **Partial matching**: You can search for "Beng" to find "Bengaluru"
3. **Combine filters**: Use city + state + status for precise filtering
4. **Empty fields**: Leave city or state empty to search by the other field only
