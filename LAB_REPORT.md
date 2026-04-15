# SE 3006: Software Architecture - Lab 02 Report

**Name:** BURAK AVŞAR
**Student ID:** 220717054
**Topic:** Modular Monolith Architecture with Pure Java

## 1. Objective

The goal of this lab was to refactor a tightly coupled layered architecture into a **Modular Monolith**. We aimed to achieve high cohesion within modules and low coupling between them by using Java's access modifiers and interface-based communication.

## 2. Architectural Design

### 2.1. Module Boundaries

The system is divided into two distinct vertical slices:

- **Catalog Module:** Responsible for product data and stock management.
- **Orders Module:** Responsible for processing user orders.

### 2.2. Information Hiding (Encapsulation)

To ensure modularity, I applied the following rules:

- Internal implementation classes like `CatalogServiceImpl`, `ProductRepository`, and the `Product` entity are **package-private**. They cannot be accessed or seen by the `orders` module.
- Only the `CatalogService` interface and `CatalogFactory` are **public**.

### 2.3. Communication Pattern

The `Orders` module does not have a direct dependency on the `Catalog` database. It communicates only through the `CatalogService` API.
Example: `catalogService.checkAndReduceStock(productId, quantity);`

## 3. Implementation Details

### Task 1 & 2: Catalog Module

- Created a `ProductRepository` using a `HashMap` to simulate a database.
- Implemented `CatalogServiceImpl` to handle stock logic. It throws `IllegalArgumentException` if stock is insufficient or the product is missing.
- Used `CatalogFactory` to wire the repository into the service and expose it as a `CatalogService`.

### Task 3 & 4: Orders Module

- Developed `OrderService` which depends on the `CatalogService` interface (Constructor Injection).
- The `OrderController` acts as the entry point, handling user requests and managing exceptions via a `try-catch` block to ensure system stability.

### Task 5: Bootstrapping

- In `Main.java`, the system is initialized using factories. The `Orders` module is injected with the `Catalog` instance at runtime.

## 4. Test Results

The system was tested with four scenarios in `Main.java`:

1. **Success Case:** Ordering a MacBook Pro (Stock reduced from 5 to 3).
2. **Success Case:** Second order (Stock reduced from 3 to 1).
3. **Failure Case:** Ordering more than available stock (Throws "Insufficient stock" error).
4. **Failure Case:** Ordering a non-existent product (Throws "Product not found" error).

## 5. Conclusion

By using a Modular Monolith approach, we successfully isolated business logic. If we decide to move to **Microservices** in the future, these modules can be easily separated into independent services because they only communicate through well-defined interfaces.
