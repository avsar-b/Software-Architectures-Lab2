package tr.edu.mu.se3006.catalog;

// PUBLIC Factory: Assembles the internal components and exposes ONLY the interface.
public class CatalogFactory {
    public static CatalogService create() {
        // 1. Instantiate ProductRepository (Internal)
        ProductRepository repository = new ProductRepository();

        // 2. Instantiate CatalogServiceImpl and inject the repository
        CatalogServiceImpl catalogService = new CatalogServiceImpl(repository);

        // 3. Return the interface instance
        return catalogService;
    }
}