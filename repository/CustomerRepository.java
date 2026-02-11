package repository;

import domain.Customer;
import java.util.List;

public interface CustomerRepository {
    void add(Customer customer);
    Customer findById(int id);
    List<Customer> findAll();
    void update(Customer customer);
    void delete(int id);
    Customer findByEmail(String email);
    boolean existsById(int id);
}