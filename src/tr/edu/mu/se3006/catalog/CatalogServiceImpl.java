package tr.edu.mu.se3006.catalog;

// Package-private implementation. Hidden from the outside world.
class CatalogServiceImpl implements CatalogService {

    private final ProductRepository productRepository;

    // Task 1.2: Constructor Injection
    CatalogServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void checkAndReduceStock(Long productId, int quantity) {
        // Find product via repository
        Product product = productRepository.findById(productId);

        if (product == null) {
            throw new IllegalArgumentException("Product not found with ID: " + productId);
        }

        // Check stock levels
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product: " + product.getName());
        }

        // Reduce stock and save changes
        product.setStock(product.getStock() - quantity);
        productRepository.save(product);
    }
}