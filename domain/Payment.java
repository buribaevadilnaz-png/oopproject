package domain;

public interface Payment {
    boolean processPayment(double amount);
    String getPaymentMethod();
    boolean canPay(double amount);
}