package repository;

import domain.ShoppingCart;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCartRepositoryImpl implements ShoppingCartRepository {
    private Map<Integer, ShoppingCart> carts;

    public ShoppingCartRepositoryImpl() {
        this.carts = new HashMap<>();
    }

    @Override
    public void add(ShoppingCart cart) {
        carts.put(cart.getId(), cart);
    }

    @Override
    public ShoppingCart findById(int id) {
        return carts.get(id);
    }

    @Override
    public List<ShoppingCart> findAll() {
        return new ArrayList<>(carts.values());
    }

    @Override
    public void update(ShoppingCart cart) {
        if (carts.containsKey(cart.getId())) {
            carts.put(cart.getId(), cart);
        }
    }

    @Override
    public void delete(int id) {
        carts.remove(id);
    }

    @Override
    public ShoppingCart findByCustomerId(int customerId) {
        for (ShoppingCart cart : carts.values()) {
            if (cart.getCustomer().getId() == customerId) {
                return cart;
            }
        }
        return null;
    }

    @Override
    public boolean existsById(int id) {
        return carts.containsKey(id);
    }
}