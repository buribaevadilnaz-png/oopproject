package domain;

public class CashPayment implements Payment {
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Оплата наличными на сумму: " + amount + " тг");
        System.out.println("Платеж успешно обработан!");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Наличные";
    }

    @Override
    public boolean canPay(double amount) {
        return amount > 0;
    }
}