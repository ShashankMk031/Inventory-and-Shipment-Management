package com.example.inventory.repo;

import com.example.inventory.model.Warehouse;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class WarehouseRepository {
    private final JdbcTemplate jdbcTemplate;

    public WarehouseRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Warehouse> findAll() {
        return jdbcTemplate.query(
            "SELECT warehouse_id AS warehouseId, street, city, state, zip, capacity, email FROM warehouse ORDER BY warehouse_id",
            new BeanPropertyRowMapper<>(Warehouse.class)
        );
    }

    public Optional<Warehouse> findById(int id) {
        List<Warehouse> list = jdbcTemplate.query(
            "SELECT warehouse_id AS warehouseId, street, city, state, zip, capacity, email FROM warehouse WHERE warehouse_id=?",
            new BeanPropertyRowMapper<>(Warehouse.class), id
        );
        return list.stream().findFirst();
    }

    public Warehouse insert(Warehouse w) {
        boolean hasId = w.getWarehouseId() != null;
        String sql = hasId
            ? "INSERT INTO warehouse (warehouse_id, street, city, state, zip, capacity, email) VALUES (?,?,?,?,?,?,?)"
            : "INSERT INTO warehouse (street, city, state, zip, capacity, email) VALUES (?,?,?,?,?,?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            int idx = 1;
            if (hasId) {
                ps.setInt(idx++, w.getWarehouseId());
            }
            ps.setString(idx++, w.getStreet());
            ps.setString(idx++, w.getCity());
            ps.setString(idx++, w.getState());
            ps.setString(idx++, w.getZip());
            ps.setInt(idx++, w.getCapacity());
            ps.setString(idx, w.getEmail());
            return ps;
        }, kh);
        if (!hasId && kh.getKey() != null) w.setWarehouseId(kh.getKey().intValue());
        return w;
    }

    public int update(Warehouse w) {
        return jdbcTemplate.update(
            "UPDATE warehouse SET street=?, city=?, state=?, zip=?, capacity=?, email=? WHERE warehouse_id=?",
            w.getStreet(), w.getCity(), w.getState(), w.getZip(), w.getCapacity(), w.getEmail(), w.getWarehouseId()
        );
    }

    public int deleteById(int id) { return jdbcTemplate.update("DELETE FROM warehouse WHERE warehouse_id=?", id); }

    // Filter warehouses by city, state, capacity range, and email
    public List<Warehouse> filter(String city, String state, Integer minCapacity, Integer maxCapacity, String email) {
        StringBuilder sql = new StringBuilder(
            "SELECT warehouse_id AS warehouseId, street, city, state, zip, capacity, email " +
            "FROM warehouse WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (city != null && !city.trim().isEmpty()) {
            sql.append(" AND LOWER(city) LIKE LOWER(?)");
            params.add("%" + city.trim() + "%");
        }
        
        if (state != null && !state.trim().isEmpty()) {
            sql.append(" AND LOWER(state) LIKE LOWER(?)");
            params.add("%" + state.trim() + "%");
        }
        
        if (minCapacity != null && minCapacity >= 0) {
            sql.append(" AND capacity >= ?");
            params.add(minCapacity);
        }
        
        if (maxCapacity != null && maxCapacity >= 0) {
            sql.append(" AND capacity <= ?");
            params.add(maxCapacity);
        }
        
        if (email != null && !email.trim().isEmpty()) {
            sql.append(" AND LOWER(email) LIKE LOWER(?)");
            params.add("%" + email.trim() + "%");
        }
        
        sql.append(" ORDER BY warehouse_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Warehouse.class), params.toArray());
    }
}



