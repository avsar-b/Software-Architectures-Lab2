package tr.edu.mu.se3006.orders;

import java.util.*;

class OrderRepository {
    private Map<Long, Order> database = new HashMap<>();

    void save(Order order) {
        // Task: Simple save logic
        if (order != null && order.getId() != null) {
            database.put(order.getId(), order);
        }
    }

    // Optional: Useful for verification later
    Collection<Order> findAll() {
        return database.values();
    }
}