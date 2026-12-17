package com.example.demo.repository;

import com.example.demo.model.Customer;
import com.example.demo.model.Employee;
import com.example.demo.model.Flower;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.OrderStatus;
import com.example.demo.model.Priority;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class JdbcOrderRepository implements OrderRepository {
    private static final String sql = "SELECT o.order_id, o.status, o.priority, o.priority_fee, o.created_at, c.customer_id, c.customer_name, c.phone, e.employee_id, e.employee_name, e.employee_position FROM orders o JOIN customers c ON o.customer_id = c.customer_id LEFT JOIN employees e ON o.employee_id = e.employee_id";

    private static final String itemsSql = "SELECT i.order_item_id, i.quantity, i.unit_price, f.flower_id, f.flower_name, f.image_url FROM order_items i JOIN flowers f ON i.flower_id = f.flower_id WHERE i.order_id = ? ORDER BY i.order_item_id";

    private final JdbcTemplate jdbcTemplate;

    public JdbcOrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Integer save(Order order) {
        return jdbcTemplate.queryForObject("INSERT INTO orders (customer_id, status, priority, priority_fee) VALUES (?, ?, ?, ?) RETURNING order_id", Integer.class, order.getCustomer().getCustomerId(), order.getStatus().name(), order.getPriority().name(), order.getPriorityFee());
    }

    @Override
    public void saveItem(Integer orderId, OrderItem item) {
        jdbcTemplate.update("INSERT INTO order_items (order_id, flower_id, quantity, unit_price) VALUES (?, ?, ?, ?)", orderId, item.getFlower().getFlowerId(), item.getQuantity(), item.getUnitPrice());
    }

    @Override
    public Order findById(Integer id) {
        List<Order> orders = jdbcTemplate.query(sql + " WHERE o.order_id = ?", new OrderRowMapper(), id);
        if (orders.isEmpty()) {
            return null;
        }
        Order order = orders.get(0);
        order.setItems(jdbcTemplate.query(itemsSql, new ItemRowMapper(), id));
        return order;
    }

    @Override
    public int updateStatus(Integer orderId, OrderStatus status) {
        return jdbcTemplate.update("UPDATE orders SET status = ? WHERE order_id = ?", status.name(), orderId);
    }

    private static class OrderRowMapper implements RowMapper<Order> {
        @Override
        public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
            Order order = new Order();
            order.setOrderId(rs.getInt("order_id"));
            order.setStatus(OrderStatus.valueOf(rs.getString("status")));
            order.setPriority(Priority.valueOf(rs.getString("priority")));
            order.setPriorityFee(rs.getDouble("priority_fee"));
            order.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            order.setCustomer(new Customer(rs.getInt("customer_id"), rs.getString("customer_name"), rs.getString("phone")));
            int employeeId = rs.getInt("employee_id");
            if (!rs.wasNull()) {
                order.setEmployee(new Employee(employeeId, rs.getString("employee_name"), rs.getString("employee_position")));
            }
            return order;
        }
    }

    private static class ItemRowMapper implements RowMapper<OrderItem> {
        @Override
        public OrderItem mapRow(ResultSet rs, int rowNum) throws SQLException {
            Flower flower = new Flower();
            flower.setFlowerId(rs.getInt("flower_id"));
            flower.setName(rs.getString("flower_name"));
            flower.setImageUrl(rs.getString("image_url"));
            OrderItem item = new OrderItem();
            item.setOrderItemId(rs.getInt("order_item_id"));
            item.setFlower(flower);
            item.setQuantity(rs.getInt("quantity"));
            item.setUnitPrice(rs.getDouble("unit_price"));
            return item;
        }
    }

    @Override
    public List<Order> findAll() {
        List<Order> orders = jdbcTemplate.query(sql + " ORDER BY CASE WHEN o.priority = 'URGENT' THEN 0 ELSE 1 END, o.created_at", new OrderRowMapper());
        for (Order order : orders) {
            order.setItems(jdbcTemplate.query(itemsSql, new ItemRowMapper(), order.getOrderId()));
        }
        return orders;
    }

    @Override
    public int assignEmployee(Integer orderId, Integer employeeId) {
        return jdbcTemplate.update("UPDATE orders SET employee_id = ? WHERE order_id = ?", employeeId, orderId);
    }
}