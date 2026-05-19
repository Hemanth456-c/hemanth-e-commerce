package com.ecommerce.dao;

import com.ecommerce.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductDao {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Product> PRODUCT_MAPPER = (rs, rowNum) -> new Product(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getBigDecimal("price"),
            rs.getString("image_url"),
            rs.getString("category"),
            rs.getInt("stock")
    );

    public ProductDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {
        return jdbcTemplate.query(
                "SELECT id, name, description, price, image_url, category, stock FROM products ORDER BY id",
                PRODUCT_MAPPER);
    }

    public Optional<Product> findById(Long id) {
        List<Product> results = jdbcTemplate.query(
                "SELECT id, name, description, price, image_url, category, stock FROM products WHERE id = ?",
                PRODUCT_MAPPER,
                id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    public List<Product> search(String query, String category) {
        StringBuilder sql = new StringBuilder(
                "SELECT id, name, description, price, image_url, category, stock FROM products WHERE 1=1");
        java.util.List<Object> params = new java.util.ArrayList<>();

        if (query != null && !query.isBlank()) {
            sql.append(" AND (LOWER(name) LIKE ? OR LOWER(description) LIKE ?)");
            String pattern = "%" + query.toLowerCase().trim() + "%";
            params.add(pattern);
            params.add(pattern);
        }
        if (category != null && !category.isBlank() && !"all".equalsIgnoreCase(category)) {
            sql.append(" AND LOWER(category) = ?");
            params.add(category.toLowerCase().trim());
        }
        sql.append(" ORDER BY id");

        return jdbcTemplate.query(sql.toString(), PRODUCT_MAPPER, params.toArray());
    }

    public List<String> findAllCategories() {
        return jdbcTemplate.queryForList(
                "SELECT DISTINCT category FROM products ORDER BY category",
                String.class);
    }
}
