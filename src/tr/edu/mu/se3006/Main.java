package tr.edu.mu.se3006;

import tr.edu.mu.se3006.catalog.CatalogService;
import tr.edu.mu.se3006.catalog.CatalogFactory;
import tr.edu.mu.se3006.orders.OrderController;
import tr.edu.mu.se3006.orders.OrdersFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 System Starting in Modular Monolith Mode...");
        System.out.println("----------------------------------------------\n");

        // Step 1: Initialize the Catalog Module
        // We interact only with the Public Interface (API)
        CatalogService catalog = CatalogFactory.create();

        // Step 2: Initialize the Orders Module
        // We pass the Catalog dependency to the Orders module factory
        OrderController controller = OrdersFactory.create(catalog);

        System.out.println("--- Running Test Scenarios ---\n");

        // Scenario 1: Successful Order (MacBook Pro: 5 stock -> Buy 2)
        controller.handleUserRequest(1L, 2);

        // Scenario 2: Successful Order (MacBook Pro: 3 remaining -> Buy 2)
        controller.handleUserRequest(1L, 2);

        // Scenario 3: Insufficient Stock (MacBook Pro: 1 remaining -> Try to buy 5)
        controller.handleUserRequest(1L, 5);

        // Scenario 4: Non-existent Product (ID 99)
        controller.handleUserRequest(99L, 1);

        System.out.println("\n----------------------------------------------");
        System.out.println("✅ All tests completed.");
    }
}