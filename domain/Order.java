package domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private Customer customer;
    private List<CartItem> items;
    private double totalAmount;
    private OrderStatus status;
    private LocalDateTime orderDate;
    private String deliveryAddress;
    private String paymentMethod;

    public Order(int id, Customer customer, List<CartItem> items, String deliveryAddress) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.deliveryAddress = deliveryAddress;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.NEW;
        calculateTotalAmount();
    }

    private void calculateTotalAmount() {
        totalAmount = 0;
        for (CartItem item : items) {
            totalAmount += item.getTotalPrice();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== Заказ #").append(id).append(" ===\n");
        sb.append("Покупатель: ").append(customer.getName()).append("\n");
        sb.append("Дата заказа: ").append(orderDate).append("\n");
        sb.append("Статус: ").append(status).append("\n");
        sb.append("Адрес доставки: ").append(deliveryAddress).append("\n");
        sb.append("\nТовары:\n");
        for (CartItem item : items) {
            sb.append("  ").append(item.toString()).append("\n");
        }
        sb.append("\nОбщая сумма: ").append(totalAmount).append(" тг\n");
        if (paymentMethod != null) {
            sb.append("Способ оплаты: ").append(paymentMethod).append("\n");
        }
        sb.append("==================\n");
        return sb.toString();
    }
}
