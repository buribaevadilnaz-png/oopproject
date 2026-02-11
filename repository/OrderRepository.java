package repository;

import domain.Order;
import java.util.List;

public interface OrderRepository {
    void add(Order order);
    Order findById(int id);
    List<Order> findAll();
    void update(Order order);
    void delete(int id);
    List<Order> findByCustomerId(int customerId);
    boolean existsById(int id);
}