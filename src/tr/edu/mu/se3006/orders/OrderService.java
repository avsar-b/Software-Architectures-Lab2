package tr.edu.mu.se3006.orders;

import tr.edu.mu.se3006.catalog.CatalogService;

// Package-private: Hidden from other modules.
class OrderService {

    private final CatalogService catalogService;
    private final OrderRepository orderRepository;

    // Constructor Injection for modular dependencies
    OrderService(CatalogService catalogService, OrderRepository orderRepository) {
        this.catalogService = catalogService;
        this.orderRepository = orderRepository;
    }

    void placeOrder(Long productId, int quantity) {
        // Step 1: Call the Catalog Module via its public interface to verify/reduce
        // stock
        // If this fails, an exception is thrown and the order is not saved.
        catalogService.checkAndReduceStock(productId, quantity);

        // Step 2: Since checkAndReduceStock succeeded, we create and persist the order
        Order newOrder = new Order(productId, quantity);
        orderRepository.save(newOrder);

        System.out.println("Order created internally for Product ID: " + productId);
    }
}