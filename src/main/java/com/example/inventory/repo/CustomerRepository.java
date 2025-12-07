package com.example.inventory.repo;

import com.example.inventory.model.Customer;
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
public class CustomerRepository {
    private final JdbcTemplate jdbcTemplate;

    public CustomerRepository(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Customer> findAll() {
        return jdbcTemplate.query(
            "SELECT customer_id AS customerId, name, street, city, state, zip FROM customer ORDER BY customer_id",
            new BeanPropertyRowMapper<>(Customer.class)
        );
    }

    public Optional<Customer> findById(int id) {
        List<Customer> list = jdbcTemplate.query(
            "SELECT customer_id AS customerId, name, street, city, state, zip FROM customer WHERE customer_id = ?",
            new BeanPropertyRowMapper<>(Customer.class), id
        );
        return list.stream().findFirst();
    }

    public Customer insert(Customer c) {
        boolean hasId = c.getCustomerId() != null;
        String sql = hasId
            ? "INSERT INTO customer (customer_id, name, street, city, state, zip) VALUES (?,?,?,?,?,?)"
            : "INSERT INTO customer (name, street, city, state, zip) VALUES (?,?,?,?,?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            int idx = 1;
            if (hasId) {
                ps.setInt(idx++, c.getCustomerId());
            }
            ps.setString(idx++, c.getName());
            ps.setString(idx++, c.getStreet());
            ps.setString(idx++, c.getCity());
            ps.setString(idx++, c.getState());
            ps.setString(idx, c.getZip());
            return ps;
        }, kh);
        if (!hasId && kh.getKey() != null) c.setCustomerId(kh.getKey().intValue());
        return c;
    }

    public int update(Customer c) {
        return jdbcTemplate.update(
            "UPDATE customer SET name=?, street=?, city=?, state=?, zip=? WHERE customer_id=?",
            c.getName(), c.getStreet(), c.getCity(), c.getState(), c.getZip(), c.getCustomerId()
        );
    }

    public int deleteById(int id) { return jdbcTemplate.update("DELETE FROM customer WHERE customer_id=?", id); }

    // Phones
    public List<String> findPhones(int customerId) {
        return jdbcTemplate.query("SELECT phone_num FROM customer_phone WHERE customer_id=?",
            (rs, i) -> rs.getString(1), customerId);
    }

    public int addPhone(int customerId, String phone) {
        return jdbcTemplate.update("INSERT INTO customer_phone (customer_id, phone_num) VALUES (?,?)", customerId, phone);
    }

    public int deletePhone(int customerId, String phone) {
        return jdbcTemplate.update("DELETE FROM customer_phone WHERE customer_id=? AND phone_num=?", customerId, phone);
    }

    // Search customers by name, city, state, or phone
    public List<Customer> search(String name, String city, String state, String phone) {
        StringBuilder sql = new StringBuilder(
            "SELECT DISTINCT c.customer_id AS customerId, c.name, c.street, c.city, c.state, c.zip " +
            "FROM customer c " +
            "LEFT JOIN customer_phone cp ON c.customer_id = cp.customer_id " +
            "WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND LOWER(c.name) LIKE LOWER(?)");
            params.add("%" + name.trim() + "%");
        }
        
        if (city != null && !city.trim().isEmpty()) {
            sql.append(" AND LOWER(c.city) LIKE LOWER(?)");
            params.add("%" + city.trim() + "%");
        }
        
        if (state != null && !state.trim().isEmpty()) {
            sql.append(" AND LOWER(c.state) LIKE LOWER(?)");
            params.add("%" + state.trim() + "%");
        }
        
        if (phone != null && !phone.trim().isEmpty()) {
            sql.append(" AND cp.phone_num LIKE ?");
            params.add("%" + phone.trim() + "%");
        }
        
        sql.append(" ORDER BY c.customer_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Customer.class), params.toArray());
    }
}


