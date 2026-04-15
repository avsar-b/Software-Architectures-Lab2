package tr.edu.mu.se3006.orders;

// Package-private: Catalog module cannot see this!
class Order {
    private static long idCounter = 1L;
    private Long id;
    private Long productId;
    private int quantity;

    Order(Long productId, int quantity) {
        this.id = idCounter++;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters for potential use in OrderRepository or logging
    Long getId() {
        return id;
    }

    Long getProductId() {
        return productId;
    }

    int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Order [ID=" + id + ", ProductID=" + productId + ", Quantity=" + quantity + "]";
    }
}