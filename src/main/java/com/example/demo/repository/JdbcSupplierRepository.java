package com.example.demo.repository;

import com.example.demo.model.Flower;
import com.example.demo.model.Supplier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class JdbcSupplierRepository implements SupplierRepository {
    private static final String sql = "SELECT supplier_id AS supplierId, company_name AS companyName FROM suppliers";

    private static final String flowersSql = "SELECT f.flower_id AS flowerId, f.flower_name AS name, f.flower_category AS category, f.flower_color AS color, f.flower_stem_size AS stemSize, f.flower_price AS price, f.stock_quantity AS stockQuantity, f.image_url AS imageUrl FROM flowers f JOIN supplier_flowers sf ON f.flower_id = sf.flower_id WHERE sf.supplier_id = ? ORDER BY f.flower_name";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Supplier> rowMapper = new BeanPropertyRowMapper<>(Supplier.class);
    private final RowMapper<Flower> flowerRowMapper = new BeanPropertyRowMapper<>(Flower.class);

    public JdbcSupplierRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Supplier> findAll() {
        List<Supplier> suppliers = jdbcTemplate.query(sql + " ORDER BY supplier_id", rowMapper);
        for (Supplier supplier : suppliers) {
            supplier.setFlowers(findFlowersBySupplierId(supplier.getSupplierId()));
        }
        return suppliers;
    }

    @Override
    public Supplier findById(Integer id) {
        List<Supplier> suppliers = jdbcTemplate.query(sql + " WHERE supplier_id = ?", rowMapper, id);
        if (suppliers.isEmpty()) {
            return null;
        }
        Supplier supplier = suppliers.get(0);
        supplier.setFlowers(findFlowersBySupplierId(id));
        return supplier;
    }

    @Override
    public void save(Supplier s) {
        jdbcTemplate.update("INSERT INTO suppliers (company_name) VALUES (?)", s.getCompanyName());
    }

    @Override
    public int update(Integer id, Supplier s) {
        return jdbcTemplate.update("UPDATE suppliers SET company_name = ? WHERE supplier_id = ?", s.getCompanyName(), id);
    }

    @Override
    public int deleteById(Integer id) {
        return jdbcTemplate.update("DELETE FROM suppliers WHERE supplier_id = ?", id);
    }

    @Override
    public List<Flower> findFlowersBySupplierId(Integer supplierId) {
        return jdbcTemplate.query(flowersSql, flowerRowMapper, supplierId);
    }

    @Override
    public void addFlower(Integer supplierId, Integer flowerId) {
        jdbcTemplate.update("INSERT INTO supplier_flowers (supplier_id, flower_id) VALUES (?, ?)", supplierId, flowerId);
    }

    @Override
    public int removeFlower(Integer supplierId, Integer flowerId) {
        return jdbcTemplate.update("DELETE FROM supplier_flowers WHERE supplier_id = ? AND flower_id = ?", supplierId, flowerId);
    }
}