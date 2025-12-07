#!/usr/bin/env bash
set -euo pipefail

# Configuration (override via env if needed)
DB_NAME="${DB_NAME:-inventory_db}"
MYSQL_HOST="${MYSQL_HOST:-127.0.0.1}"
MYSQL_PORT="${MYSQL_PORT:-3306}"
MYSQL_ROOT_USER="${MYSQL_ROOT_USER:-root}"
MYSQL_ROOT_PWD="${MYSQL_ROOT_PWD:-123456798}"

echo "=========================================="
echo "Loading Sample Data into Database"
echo "=========================================="
echo "Database: $DB_NAME"
echo "Host: $MYSQL_HOST:$MYSQL_PORT"
echo ""

# Clear existing data
echo "[1/2] Clearing existing data..."
MYSQL_PWD="$MYSQL_ROOT_PWD" mysql --protocol=TCP -h "$MYSQL_HOST" -P "$MYSQL_PORT" -u "$MYSQL_ROOT_USER" "$DB_NAME" <<EOF
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE shipment;
TRUNCATE TABLE order_item;
TRUNCATE TABLE orders;
TRUNCATE TABLE customer_phone;
TRUNCATE TABLE customer;
TRUNCATE TABLE product;
TRUNCATE TABLE warehouse;
TRUNCATE TABLE supplier;
SET FOREIGN_KEY_CHECKS = 1;
EOF

echo "✓ Existing data cleared"

# Load sample data
echo "[2/2] Loading sample data from data.sql..."
MYSQL_PWD="$MYSQL_ROOT_PWD" mysql --protocol=TCP -h "$MYSQL_HOST" -P "$MYSQL_PORT" -u "$MYSQL_ROOT_USER" < src/main/resources/data.sql

echo "✓ Sample data loaded successfully"
echo ""
echo "=========================================="
echo "Sample Data Summary:"
echo "=========================================="
MYSQL_PWD="$MYSQL_ROOT_PWD" mysql --protocol=TCP -h "$MYSQL_HOST" -P "$MYSQL_PORT" -u "$MYSQL_ROOT_USER" "$DB_NAME" <<EOF
SELECT 'Suppliers' as Entity, COUNT(*) as Count FROM supplier
UNION ALL
SELECT 'Customers', COUNT(*) FROM customer
UNION ALL
SELECT 'Warehouses', COUNT(*) FROM warehouse
UNION ALL
SELECT 'Products', COUNT(*) FROM product
UNION ALL
SELECT 'Orders', COUNT(*) FROM orders
UNION ALL
SELECT 'Order Items', COUNT(*) FROM order_item
UNION ALL
SELECT 'Shipments', COUNT(*) FROM shipment;
EOF

echo ""
echo "=========================================="
echo "Sample Locations:"
echo "=========================================="
MYSQL_PWD="$MYSQL_ROOT_PWD" mysql --protocol=TCP -h "$MYSQL_HOST" -P "$MYSQL_PORT" -u "$MYSQL_ROOT_USER" "$DB_NAME" <<EOF
SELECT DISTINCT city, state FROM customer ORDER BY city;
EOF

echo ""
echo "✓ Data loading complete!"
echo "You can now test the location filter with cities like:"
echo "  - Bengaluru, Karnataka"
echo "  - Hyderabad, Telangana"
echo "  - Mumbai, Maharashtra"
echo "  - Chennai, Tamil Nadu"
echo "  - Pune, Maharashtra"
