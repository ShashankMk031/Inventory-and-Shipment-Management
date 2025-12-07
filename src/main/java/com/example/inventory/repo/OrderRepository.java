package com.example.inventory.repo;

import com.example.inventory.model.Order;
import com.example.inventory.model.OrderItem;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Order> findAll() {
        return jdbcTemplate.query(
            "SELECT order_id AS orderId, customer_id AS customerId, order_date AS orderDate, delivery_date AS deliveryDate, total_amount AS totalAmount FROM orders ORDER BY order_id",
            new BeanPropertyRowMapper<>(Order.class)
        );
    }

    public Optional<Order> findById(int id) {
        List<Order> list = jdbcTemplate.query(
            "SELECT order_id AS orderId, customer_id AS customerId, order_date AS orderDate, delivery_date AS deliveryDate, total_amount AS totalAmount FROM orders WHERE order_id=?",
            new BeanPropertyRowMapper<>(Order.class), id
        );
        return list.stream().findFirst();
    }

    public Order insert(Order o) {
        String sql = "INSERT INTO orders (customer_id, order_date, delivery_date, total_amount) VALUES (?, CURRENT_DATE(), ?, 0)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, o.getCustomerId());
            if (o.getDeliveryDate() != null) ps.setDate(2, java.sql.Date.valueOf(o.getDeliveryDate())); else ps.setDate(2, null);
            return ps;
        }, kh);
        if (kh.getKey() != null) o.setOrderId(kh.getKey().intValue());
        o.setTotalAmount(BigDecimal.ZERO);
        return o;
    }

    public int update(Order o) {
        return jdbcTemplate.update(
            "UPDATE orders SET customer_id=?, delivery_date=? WHERE order_id=?",
            o.getCustomerId(), o.getDeliveryDate(), o.getOrderId()
        );
    }

    public int deleteById(int id) { return jdbcTemplate.update("DELETE FROM orders WHERE order_id=?", id); }

    // Items
    public List<OrderItem> findItems(int orderId) {
        return jdbcTemplate.query(
            "SELECT order_item_id AS orderItemId, order_id AS orderId, product_id AS productId, quantity, unit_price AS unitPrice, line_total AS lineTotal FROM order_item WHERE order_id=? ORDER BY order_item_id",
            new BeanPropertyRowMapper<>(OrderItem.class), orderId
        );
    }

    public OrderItem addItem(OrderItem item) {
        String sql = "INSERT INTO order_item (order_id, product_id, quantity, unit_price, line_total) VALUES (?,?,?,?,?)";
        if (item.getLineTotal() == null && item.getUnitPrice() != null && item.getQuantity() != null) {
            item.setLineTotal(item.getUnitPrice().multiply(new BigDecimal(item.getQuantity())));
        }
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setBigDecimal(4, item.getUnitPrice());
            ps.setBigDecimal(5, item.getLineTotal());
            return ps;
        }, kh);
        if (kh.getKey() != null) item.setOrderItemId(kh.getKey().intValue());
        // recalc total
        recalcTotal(item.getOrderId());
        return item;
    }

    public int deleteItem(int orderItemId, int orderId) {
        int rows = jdbcTemplate.update("DELETE FROM order_item WHERE order_item_id=?", orderItemId);
        recalcTotal(orderId);
        return rows;
    }

    public void recalcTotal(int orderId) {
        jdbcTemplate.update("UPDATE orders o SET total_amount = (SELECT COALESCE(SUM(oi.line_total),0) FROM order_item oi WHERE oi.order_id = o.order_id) WHERE o.order_id = ?", orderId);
    }

    public int deleteByCustomerId(int customerId) {
        return jdbcTemplate.update("DELETE FROM orders WHERE customer_id=?", customerId);
    }

    public int deleteItemsByProductId(int productId) {
        return jdbcTemplate.update("DELETE FROM order_item WHERE product_id=?", productId);
    }

    // Filter orders by customer, date range, and amount range
    public List<Order> filter(Integer customerId, java.time.LocalDate orderDateFrom, java.time.LocalDate orderDateTo,
                              java.time.LocalDate deliveryDateFrom, java.time.LocalDate deliveryDateTo,
                              java.math.BigDecimal minAmount, java.math.BigDecimal maxAmount) {
        StringBuilder sql = new StringBuilder(
            "SELECT order_id AS orderId, customer_id AS customerId, order_date AS orderDate, " +
            "delivery_date AS deliveryDate, total_amount AS totalAmount " +
            "FROM orders WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (customerId != null && customerId > 0) {
            sql.append(" AND customer_id = ?");
            params.add(customerId);
        }
        
        if (orderDateFrom != null) {
            sql.append(" AND order_date >= ?");
            params.add(java.sql.Date.valueOf(orderDateFrom));
        }
        
        if (orderDateTo != null) {
            sql.append(" AND order_date <= ?");
            params.add(java.sql.Date.valueOf(orderDateTo));
        }
        
        if (deliveryDateFrom != null) {
            sql.append(" AND delivery_date >= ?");
            params.add(java.sql.Date.valueOf(deliveryDateFrom));
        }
        
        if (deliveryDateTo != null) {
            sql.append(" AND delivery_date <= ?");
            params.add(java.sql.Date.valueOf(deliveryDateTo));
        }
        
        if (minAmount != null && minAmount.compareTo(java.math.BigDecimal.ZERO) >= 0) {
            sql.append(" AND total_amount >= ?");
            params.add(minAmount);
        }
        
        if (maxAmount != null && maxAmount.compareTo(java.math.BigDecimal.ZERO) >= 0) {
            sql.append(" AND total_amount <= ?");
            params.add(maxAmount);
        }
        
        sql.append(" ORDER BY order_id DESC");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Order.class), params.toArray());
    }
}



