package com.example.inventory.repo;

import com.example.inventory.model.Supplier;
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
public class SupplierRepository {

    private final JdbcTemplate jdbcTemplate;

    public SupplierRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Supplier> findAll() {
        return jdbcTemplate.query(
            "SELECT supplier_id AS supplierId, s_name AS name, email, contact_person AS contactPerson FROM supplier ORDER BY supplier_id",
            new BeanPropertyRowMapper<>(Supplier.class)
        );
    }

    public Optional<Supplier> findById(int id) {
        List<Supplier> list = jdbcTemplate.query(
            "SELECT supplier_id AS supplierId, s_name AS name, email, contact_person AS contactPerson FROM supplier WHERE supplier_id = ?",
            new BeanPropertyRowMapper<>(Supplier.class), id
        );
        return list.stream().findFirst();
    }

    public int deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM supplier WHERE supplier_id = ?", id);
    }

    public Supplier insert(Supplier s) {
        boolean hasId = s.getSupplierId() != null;
        String sql = hasId
            ? "INSERT INTO supplier (supplier_id, s_name, email, contact_person) VALUES (?,?,?,?)"
            : "INSERT INTO supplier (s_name, email, contact_person) VALUES (?,?,?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            int idx = 1;
            if (hasId) {
                ps.setInt(idx++, s.getSupplierId());
            }
            ps.setString(idx++, s.getName());
            ps.setString(idx++, s.getEmail());
            ps.setString(idx, s.getContactPerson());
            return ps;
        }, kh);
        if (!hasId) {
            Number key = kh.getKey();
            if (key != null) s.setSupplierId(key.intValue());
        }
        return s;
    }

    public int update(Supplier s) {
        return jdbcTemplate.update(
            "UPDATE supplier SET s_name = ?, email = ?, contact_person = ? WHERE supplier_id = ?",
            s.getName(), s.getEmail(), s.getContactPerson(), s.getSupplierId()
        );
    }

    // Search suppliers by name, email, or contact person
    public List<Supplier> search(String name, String email, String contactPerson) {
        StringBuilder sql = new StringBuilder(
            "SELECT supplier_id AS supplierId, s_name AS name, email, contact_person AS contactPerson " +
            "FROM supplier WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND LOWER(s_name) LIKE LOWER(?)");
            params.add("%" + name.trim() + "%");
        }
        
        if (email != null && !email.trim().isEmpty()) {
            sql.append(" AND LOWER(email) LIKE LOWER(?)");
            params.add("%" + email.trim() + "%");
        }
        
        if (contactPerson != null && !contactPerson.trim().isEmpty()) {
            sql.append(" AND LOWER(contact_person) LIKE LOWER(?)");
            params.add("%" + contactPerson.trim() + "%");
        }
        
        sql.append(" ORDER BY supplier_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Supplier.class), params.toArray());
    }
}


