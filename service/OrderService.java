package service;

import domain.Order;
import domain.OrderStatus;
import domain.ShoppingCart;
import domain.Payment;
import domain.CartItem;
import repository.OrderRepository;
import java.util.List;

public class OrderService {
    private OrderRepository orderRepository;
    private ShoppingCartService cartService;
    private ProductService productService;

    public OrderService(OrderRepository orderRepository, ShoppingCartService cartService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.productService = productService;
    }

    public Order createOrder(int orderId, int cartId, String deliveryAddress) {
        ShoppingCart cart = cartService.getCartById(cartId);
        
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Корзина пуста");
        }

        for (CartItem item : cart.getItems()) {
            if (!productService.isProductAvailable(item.getProduct().getId(), item.getQuantity())) {
                throw new IllegalArgumentException("Товар " + item.getProduct().getName() + " недоступен в нужном количестве");
            }
        }

        Order order = new Order(orderId, cart.getCustomer(), cart.getItems(), deliveryAddress);
        orderRepository.add(order);
        
        for (CartItem item : cart.getItems()) {
            productService.reduceStock(item.getProduct().getId(), item.getQuantity());
        }
        
        cartService.clearCart(cartId);
        
        return order;
    }

    public Order getOrderById(int id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            throw new IllegalArgumentException("Заказ с ID " + id + " не найден");
        }
        return order;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomerId(int customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public void updateOrderStatus(int orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);
        order.setStatus(newStatus);
        orderRepository.update(order);
    }

    public boolean processPayment(int orderId, Payment paymentMethod) {
        Order order = getOrderById(orderId);
        
        if (!paymentMethod.canPay(order.getTotalAmount())) {
            throw new IllegalArgumentException("Невозможно произвести оплату");
        }
        
        boolean paymentSuccess = paymentMethod.processPayment(order.getTotalAmount());
        
        if (paymentSuccess) {
            order.setPaymentMethod(paymentMethod.getPaymentMethod());
            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.update(order);
        }
        
        return paymentSuccess;
    }

    public void cancelOrder(int orderId) {
        Order order = getOrderById(orderId);
        
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalArgumentException("Нельзя отменить доставленный заказ");
        }
        
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.update(order);
    }

    public void deleteOrder(int orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new IllegalArgumentException("Заказ с ID " + orderId + " не найден");
        }
        orderRepository.delete(orderId);
    }
}