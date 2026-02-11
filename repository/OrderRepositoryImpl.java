package repository;

import domain.Order;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderRepositoryImpl implements OrderRepository {
    private Map<Integer, Order> orders;

    public OrderRepositoryImpl() {
        this.orders = new HashMap<>();
    }

    @Override
    public void add(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Order findById(int id) {
        return orders.get(id);
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public void update(Order order) {
        if (orders.containsKey(order.getId())) {
            orders.put(order.getId(), order);
        }
    }

    @Override
    public void delete(int id) {
        orders.remove(id);
    }

    @Override
    public List<Order> findByCustomerId(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getCustomer().getId() == customerId) {
                result.add(order);
            }
        }
        return result;
    }

    @Override
    public boolean existsById(int id) {
        return orders.containsKey(id);
    }
}