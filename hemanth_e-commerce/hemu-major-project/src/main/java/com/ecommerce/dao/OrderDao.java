package com.ecommerce.dao;

import com.ecommerce.model.OrderRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.Map;
import java.util.Objects;

@Repository
public class OrderDao {

    private final JdbcTemplate jdbcTemplate;

    public OrderDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public long saveOrder(OrderRequest request) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO orders (customer_name, email, address, city, zip_code, total_amount) VALUES (?, ?, ?, ?, ?, ?)",
                    new String[]{"id"});
            ps.setString(1, request.getCustomerName());
            ps.setString(2, request.getEmail());
            ps.setString(3, request.getAddress());
            ps.setString(4, request.getCity());
            ps.setString(5, request.getZipCode());
            ps.setBigDecimal(6, request.getTotalAmount());
            return ps;
        }, keyHolder);

        Map<String, Object> keys = keyHolder.getKeyList().get(0);
        Object idValue = keys.get("ID");
        if (idValue == null) {
            idValue = keys.get("id");
        }
        long orderId = ((Number) Objects.requireNonNull(idValue)).longValue();

        for (OrderRequest.CartItemPayload item : request.getItems()) {
            jdbcTemplate.update(
                    "INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?)",
                    orderId,
                    item.getProductId(),
                    item.getQuantity(),
                    item.getUnitPrice());
        }
        return orderId;
    }
}
