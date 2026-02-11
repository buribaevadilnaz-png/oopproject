package service;

import domain.Product;
import repository.ProductRepository;
import java.util.List;

public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (productRepository.existsById(product.getId())) {
            throw new IllegalArgumentException("Товар с ID " + product.getId() + " уже существует");
        }
        productRepository.add(product);
    }

    public Product getProductById(int id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new IllegalArgumentException("Товар с ID " + id + " не найден");
        }
        return product;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public void updateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (!productRepository.existsById(product.getId())) {
            throw new IllegalArgumentException("Товар с ID " + product.getId() + " не найден");
        }
        productRepository.update(product);
    }

    public void deleteProduct(int id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Товар с ID " + id + " не найден");
        }
        productRepository.delete(id);
    }

    public boolean isProductAvailable(int productId, int quantity) {
        Product product = productRepository.findById(productId);
        return product != null && product.getStockQuantity() >= quantity;
    }

    public void reduceStock(int productId, int quantity) {
        Product product = getProductById(productId);
        int newStock = product.getStockQuantity() - quantity;
        if (newStock < 0) {
            throw new IllegalArgumentException("Недостаточно товара на складе");
        }
        product.setStockQuantity(newStock);
        productRepository.update(product);
    }
}
