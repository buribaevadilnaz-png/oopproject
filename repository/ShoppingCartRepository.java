package repository;

import domain.ShoppingCart;
import java.util.List;

public interface ShoppingCartRepository {
    void add(ShoppingCart cart);
    ShoppingCart findById(int id);
    List<ShoppingCart> findAll();
    void update(ShoppingCart cart);
    void delete(int id);
    ShoppingCart findByCustomerId(int customerId);
    boolean existsById(int id);
}