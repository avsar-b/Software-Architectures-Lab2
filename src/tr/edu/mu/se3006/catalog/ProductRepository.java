package tr.edu.mu.se3006.catalog;

import java.util.HashMap;
import java.util.Map;

// Package-private: Orders module cannot see this!
class ProductRepository {
    private final Map<Long, Product> database = new HashMap<>();

    ProductRepository() {
        database.put(1L, new Product(1L, "MacBook Pro", 5));
        database.put(2L, new Product(2L, "Logitech Mouse", 20));
    }

    // Task 1.1: Find a product by its ID
    Product findById(Long id) {
        return database.get(id);
    }

    // Task 1.1: Update or save the product in the internal database
    void save(Product product) {
        if (product != null && product.getId() != null) {
            database.put(product.getId(), product);
        }
    }
}