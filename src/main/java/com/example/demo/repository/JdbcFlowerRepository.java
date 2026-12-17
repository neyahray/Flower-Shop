package com.example.demo.repository;

import com.example.demo.model.Flower;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcFlowerRepository implements FlowerRepository {
    private static final String sql = "SELECT flower_id AS flowerId, flower_name AS name, flower_category AS category, flower_color AS color, flower_stem_size AS stemSize, flower_price AS price, stock_quantity AS stockQuantity, image_url AS imageUrl FROM flowers";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Flower> rowMapper = new BeanPropertyRowMapper<>(Flower.class);

    public JdbcFlowerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Flower> findAll() {
        return jdbcTemplate.query(sql + " ORDER BY flower_id", rowMapper);
    }

    @Override
    public Flower findById(Integer id) {
        List<Flower> flowers = jdbcTemplate.query(sql + " WHERE flower_id = ?", rowMapper, id);
        if (flowers.isEmpty()) {
            return null;
        }
        return flowers.get(0);
    }

    @Override
    public void save(Flower flower) {
        jdbcTemplate.update("INSERT INTO flowers (flower_name, flower_category, flower_color, flower_stem_size, flower_price, stock_quantity, image_url) VALUES (?, ?, ?, ?, ?, ?, ?)",
                flower.getName(), flower.getCategory(), flower.getColor(), flower.getStemSize(), flower.getPrice(), flower.getStockQuantity(), flower.getImageUrl());
    }

    @Override
    public int update(Integer id, Flower flower) {
        return jdbcTemplate.update("UPDATE flowers SET flower_name = ?, flower_category = ?, flower_color = ?, flower_stem_size = ?, flower_price = ?, stock_quantity = ?, image_url = ? WHERE flower_id = ?",
                flower.getName(), flower.getCategory(), flower.getColor(), flower.getStemSize(), flower.getPrice(), flower.getStockQuantity(), flower.getImageUrl(), id);
    }

    @Override
    public int deleteById(Integer id) {
        return jdbcTemplate.update("DELETE FROM flowers WHERE flower_id = ?", id);
    }

    @Override
    public List<Flower> search(String category, String color) {
        String sql2 = sql + " WHERE 1 = 1";
        List<String> params = new ArrayList<>();
        if (category != null && !category.isBlank()) {
            sql2 = sql2 + " AND flower_category = ?";
            params.add(category);
        }
        if (color != null && !color.isBlank()) {
            sql2 = sql2 + " AND flower_color = ?";
            params.add(color);
        }
        sql2 = sql2 + " ORDER BY flower_name";
        return jdbcTemplate.query(sql2, rowMapper, params.toArray());
    }

    @Override
    public List<String> findAllCategories() {
        return jdbcTemplate.queryForList("SELECT DISTINCT flower_category FROM flowers ORDER BY flower_category", String.class);
    }

    @Override
    public List<String> findAllColors() {
        return jdbcTemplate.queryForList("SELECT DISTINCT flower_color FROM flowers ORDER BY flower_color", String.class);
    }

    @Override
    public int decreaseStock(Integer flowerId, int quantity) {
        return jdbcTemplate.update("UPDATE flowers SET stock_quantity = stock_quantity - ? WHERE flower_id = ? AND stock_quantity >= ?", quantity, flowerId, quantity);
    }

    @Override
    public void increaseStock(Integer flowerId, int quantity) {
        jdbcTemplate.update("UPDATE flowers SET stock_quantity = stock_quantity + ? WHERE flower_id = ?", quantity, flowerId);
    }
}