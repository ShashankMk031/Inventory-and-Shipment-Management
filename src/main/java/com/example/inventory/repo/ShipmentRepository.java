package com.example.inventory.repo;

import com.example.inventory.model.Shipment;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ShipmentRepository {
    private final JdbcTemplate jdbcTemplate;
    public ShipmentRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Shipment> findAll() {
        return jdbcTemplate.query(
            "SELECT shipment_id AS shipmentId, order_id AS orderId, warehouse_id AS warehouseId, shipment_date AS shipmentDate, status FROM shipment ORDER BY shipment_id",
            new BeanPropertyRowMapper<>(Shipment.class)
        );
    }

    public Optional<Shipment> findById(int id) {
        List<Shipment> list = jdbcTemplate.query(
            "SELECT shipment_id AS shipmentId, order_id AS orderId, warehouse_id AS warehouseId, shipment_date AS shipmentDate, status FROM shipment WHERE shipment_id=?",
            new BeanPropertyRowMapper<>(Shipment.class), id
        );
        return list.stream().findFirst();
    }

    public List<Shipment> findByDate(LocalDate date) {
        return jdbcTemplate.query(
            "SELECT shipment_id AS shipmentId, order_id AS orderId, warehouse_id AS warehouseId, shipment_date AS shipmentDate, status FROM shipment WHERE shipment_date = ?",
            new BeanPropertyRowMapper<>(Shipment.class),
            java.sql.Date.valueOf(date)
        );
    }

    public Shipment insert(Shipment s) {
        String sql = "INSERT INTO shipment (order_id, warehouse_id, shipment_date, status) VALUES (?,?,CURRENT_DATE(),?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, s.getOrderId());
            ps.setInt(2, s.getWarehouseId());
            ps.setString(3, s.getStatus());
            return ps;
        }, kh);
        if (kh.getKey() != null) s.setShipmentId(kh.getKey().intValue());
        return s;
    }

    public int updateStatus(int shipmentId, String status) {
        return jdbcTemplate.update("UPDATE shipment SET status=? WHERE shipment_id=?", status, shipmentId);
    }

    public int deleteById(int id) { return jdbcTemplate.update("DELETE FROM shipment WHERE shipment_id=?", id); }

    public int deleteByOrderId(int orderId) { return jdbcTemplate.update("DELETE FROM shipment WHERE order_id=?", orderId); }

    public int deleteByWarehouseId(int warehouseId) { return jdbcTemplate.update("DELETE FROM shipment WHERE warehouse_id=?", warehouseId); }

    // Find shipments by customer location (delivery destination)
    public List<Shipment> findByCustomerLocation(String city, String state, String status) {
        StringBuilder sql = new StringBuilder(
            "SELECT s.shipment_id AS shipmentId, s.order_id AS orderId, s.warehouse_id AS warehouseId, " +
            "s.shipment_date AS shipmentDate, s.status " +
            "FROM shipment s " +
            "JOIN orders o ON s.order_id = o.order_id " +
            "JOIN customer c ON o.customer_id = c.customer_id " +
            "WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (city != null && !city.trim().isEmpty()) {
            sql.append(" AND LOWER(c.city) LIKE LOWER(?)");
            params.add("%" + city.trim() + "%");
        }
        
        if (state != null && !state.trim().isEmpty()) {
            sql.append(" AND LOWER(c.state) LIKE LOWER(?)");
            params.add("%" + state.trim() + "%");
        }
        
        if (status != null && !status.trim().isEmpty() && !status.equalsIgnoreCase("All")) {
            sql.append(" AND s.status = ?");
            params.add(status);
        }
        
        sql.append(" ORDER BY s.shipment_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Shipment.class), params.toArray());
    }

    // Find shipments by warehouse location (shipment origin)
    public List<Shipment> findByWarehouseLocation(String city, String state, String status) {
        StringBuilder sql = new StringBuilder(
            "SELECT s.shipment_id AS shipmentId, s.order_id AS orderId, s.warehouse_id AS warehouseId, " +
            "s.shipment_date AS shipmentDate, s.status " +
            "FROM shipment s " +
            "JOIN warehouse w ON s.warehouse_id = w.warehouse_id " +
            "WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (city != null && !city.trim().isEmpty()) {
            sql.append(" AND LOWER(w.city) LIKE LOWER(?)");
            params.add("%" + city.trim() + "%");
        }
        
        if (state != null && !state.trim().isEmpty()) {
            sql.append(" AND LOWER(w.state) LIKE LOWER(?)");
            params.add("%" + state.trim() + "%");
        }
        
        if (status != null && !status.trim().isEmpty() && !status.equalsIgnoreCase("All")) {
            sql.append(" AND s.status = ?");
            params.add(status);
        }
        
        sql.append(" ORDER BY s.shipment_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Shipment.class), params.toArray());
    }
}



