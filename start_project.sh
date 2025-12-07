#!/usr/bin/env bash
set -euo pipefail

# Config (override via env if needed)
DB_NAME="${DB_NAME:-inventory_db}"
DB_USER="${DB_USER:-inv_user}"
DB_PASS="${DB_PASS:-InvPass123!}"
MYSQL_HOST="${MYSQL_HOST:-127.0.0.1}"
MYSQL_PORT="${MYSQL_PORT:-3306}"

# MySQL root auth (defaults provided; override if different)
MYSQL_ROOT_USER="${MYSQL_ROOT_USER:-root}"
MYSQL_ROOT_PWD="${MYSQL_ROOT_PWD:-123456798}"

echo "[1/3] Ensuring database and user exist (host=$MYSQL_HOST port=$MYSQL_PORT)..."
MYSQL_PWD="$MYSQL_ROOT_PWD" mysql --protocol=TCP -h "$MYSQL_HOST" -P "$MYSQL_PORT" -u "$MYSQL_ROOT_USER" -e "\
CREATE DATABASE IF NOT EXISTS \`$DB_NAME\`;\
DROP USER IF EXISTS '$DB_USER'@'localhost';\
CREATE USER '$DB_USER'@'localhost' IDENTIFIED BY '$DB_PASS';\
GRANT ALL PRIVILEGES ON \`$DB_NAME\`.* TO '$DB_USER'@'localhost';\
FLUSH PRIVILEGES;"

echo "[2/3] Starting Spring Boot app (first run will download deps)..."
mvn -DskipTests spring-boot:run

echo "[3/3] App running. Open: http://localhost:8080/static/welcome.html"


