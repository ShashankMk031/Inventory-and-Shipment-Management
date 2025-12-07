package com.example.inventory.repo;

import com.example.inventory.model.Product;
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
public class ProductRepository {
    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {
        return jdbcTemplate.query(
            "SELECT product_id AS productId, name, description, category, price, quantity, supplier_id AS supplierId FROM product ORDER BY product_id",
            new BeanPropertyRowMapper<>(Product.class)
        );
    }

    public Optional<Product> findById(int id) {
        List<Product> list = jdbcTemplate.query(
            "SELECT product_id AS productId, name, description, category, price, quantity, supplier_id AS supplierId FROM product WHERE product_id = ?",
            new BeanPropertyRowMapper<>(Product.class), id
        );
        return list.stream().findFirst();
    }

    public Product insert(Product p) {
        boolean hasId = p.getProductId() != null;
        String sql = hasId
            ? "INSERT INTO product (product_id, name, description, category, price, quantity, supplier_id) VALUES (?,?,?,?,?,?,?)"
            : "INSERT INTO product (name, description, category, price, quantity, supplier_id) VALUES (?,?,?,?,?,?)";
        KeyHolder kh = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            int idx = 1;
            if (hasId) {
                ps.setInt(idx++, p.getProductId());
            }
            ps.setString(idx++, p.getName());
            ps.setString(idx++, p.getDescription());
            ps.setString(idx++, p.getCategory());
            ps.setBigDecimal(idx++, p.getPrice());
            ps.setInt(idx++, p.getQuantity());
            ps.setInt(idx, p.getSupplierId());
            return ps;
        }, kh);
        if (!hasId && kh.getKey() != null) p.setProductId(kh.getKey().intValue());
        return p;
    }

    public int update(Product p) {
        return jdbcTemplate.update(
            "UPDATE product SET name=?, description=?, category=?, price=?, quantity=?, supplier_id=? WHERE product_id=?",
            p.getName(), p.getDescription(), p.getCategory(), p.getPrice(), p.getQuantity(), p.getSupplierId(), p.getProductId()
        );
    }

    public int deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM product WHERE product_id=?", id);
    }

    public int deleteBySupplierId(int supplierId) {
        return jdbcTemplate.update("DELETE FROM product WHERE supplier_id=?", supplierId);
    }

    // Filter products by category, price range, supplier, and stock status
    public List<Product> filter(String category, Double minPrice, Double maxPrice, Integer supplierId, String stockStatus) {
        StringBuilder sql = new StringBuilder(
            "SELECT product_id AS productId, name, description, category, price, quantity, supplier_id AS supplierId " +
            "FROM product WHERE 1=1"
        );
        
        List<Object> params = new java.util.ArrayList<>();
        
        if (category != null && !category.trim().isEmpty() && !category.equalsIgnoreCase("All")) {
            sql.append(" AND LOWER(category) = LOWER(?)");
            params.add(category.trim());
        }
        
        if (minPrice != null && minPrice >= 0) {
            sql.append(" AND price >= ?");
            params.add(minPrice);
        }
        
        if (maxPrice != null && maxPrice >= 0) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }
        
        if (supplierId != null && supplierId > 0) {
            sql.append(" AND supplier_id = ?");
            params.add(supplierId);
        }
        
        // Stock status filter
        if (stockStatus != null && !stockStatus.trim().isEmpty() && !stockStatus.equalsIgnoreCase("All")) {
            if (stockStatus.equalsIgnoreCase("InStock")) {
                sql.append(" AND quantity > 0");
            } else if (stockStatus.equalsIgnoreCase("LowStock")) {
                sql.append(" AND quantity > 0 AND quantity < 50");
            } else if (stockStatus.equalsIgnoreCase("OutOfStock")) {
                sql.append(" AND quantity = 0");
            }
        }
        
        sql.append(" ORDER BY product_id");
        
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Product.class), params.toArray());
    }
}


