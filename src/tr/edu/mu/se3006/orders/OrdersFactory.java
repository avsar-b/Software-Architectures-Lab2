package tr.edu.mu.se3006.orders;

import tr.edu.mu.se3006.catalog.CatalogService;

// PUBLIC Factory: Wires the orders module. Needs Catalog API to function.
public class OrdersFactory {

    public static OrderController create(CatalogService catalogService) {
        // Step 1: Instantiate the internal repository
        OrderRepository repository = new OrderRepository();

        // Step 2: Instantiate the service by injecting both the catalog API and the
        // repository
        OrderService service = new OrderService(catalogService, repository);

        // Step 3: Instantiate the controller with the service dependency
        OrderController controller = new OrderController(service);

        // Final Step: Return the fully wired controller to the outside world
        return controller;
    }
}