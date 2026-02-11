package service;

import domain.Product;
import domain.ShoppingCart;
import domain.Customer;
import repository.ShoppingCartRepository;

public class ShoppingCartService {
    private ShoppingCartRepository cartRepository;
    private ProductService productService;

    public ShoppingCartService(ShoppingCartRepository cartRepository, ProductService productService) {
        this.cartRepository = cartRepository;
        this.productService = productService;
    }

    public ShoppingCart createCart(int cartId, Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Покупатель не может быть null");
        }
        ShoppingCart cart = new ShoppingCart(cartId, customer);
        cartRepository.add(cart);
        return cart;
    }

    public ShoppingCart getCartById(int id) {
        ShoppingCart cart = cartRepository.findById(id);
        if (cart == null) {
            throw new IllegalArgumentException("Корзина с ID " + id + " не найдена");
        }
        return cart;
    }

    public ShoppingCart getCartByCustomerId(int customerId) {
        return cartRepository.findByCustomerId(customerId);
    }

    public void addProductToCart(int cartId, int productId, int quantity) {
        ShoppingCart cart = getCartById(cartId);
        Product product = productService.getProductById(productId);
        
        if (!productService.isProductAvailable(productId, quantity)) {
            throw new IllegalArgumentException("Товар недоступен в таком количестве");
        }
        
        cart.addItem(product, quantity);
        cartRepository.update(cart);
    }

    public void removeProductFromCart(int cartId, int productId) {
        ShoppingCart cart = getCartById(cartId);
        cart.removeItem(productId);
        cartRepository.update(cart);
    }

    public void updateProductQuantity(int cartId, int productId, int newQuantity) {
        ShoppingCart cart = getCartById(cartId);
        
        if (newQuantity > 0 && !productService.isProductAvailable(productId, newQuantity)) {
            throw new IllegalArgumentException("Товар недоступен в таком количестве");
        }
        
        cart.updateQuantity(productId, newQuantity);
        cartRepository.update(cart);
    }

    public void clearCart(int cartId) {
        ShoppingCart cart = getCartById(cartId);
        cart.clear();
        cartRepository.update(cart);
    }

    public double getCartTotal(int cartId) {
        ShoppingCart cart = getCartById(cartId);
        return cart.getTotalAmount();
    }

    public void deleteCart(int cartId) {
        if (!cartRepository.existsById(cartId)) {
            throw new IllegalArgumentException("Корзина с ID " + cartId + " не найдена");
        }
        cartRepository.delete(cartId);
    }
}