package repository;

import domain.Product;
import java.util.List;

public interface ProductRepository {
    void add(Product product);
    Product findById(int id);
    List<Product> findAll();
    void update(Product product);
    void delete(int id);
    List<Product> findByCategory(String category);
    boolean existsById(int id);
}