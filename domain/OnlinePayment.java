package domain;

public class OnlinePayment implements Payment {
    private String accountId;
    private String service;

    public OnlinePayment(String accountId, String service) {
        this.accountId = accountId;
        this.service = service;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Обработка онлайн платежа через " + service + "...");
        System.out.println("ID аккаунта: " + accountId);
        System.out.println("Сумма: " + amount + " тг");
        
        try {
            Thread.sleep(1500);
            System.out.println("Платеж успешно обработан через " + service + "!");
            return true;
        } catch (InterruptedException e) {
            System.out.println("Ошибка обработки платежа!");
            return false;
        }
    }

    @Override
    public String getPaymentMethod() {
        return "Онлайн оплата (" + service + ")";
    }

    @Override
    public boolean canPay(double amount) {
        return amount > 0 && accountId != null && service != null;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getService() {
        return service;
    }
}