package domain;

public class CardPayment implements Payment {
    private String cardNumber;
    private String cardHolder;

    public CardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = maskCardNumber(cardNumber);
        this.cardHolder = cardHolder;
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() >= 4) {
            return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
        }
        return cardNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Обработка платежа картой...");
        System.out.println("Держатель карты: " + cardHolder);
        System.out.println("Номер карты: " + cardNumber);
        System.out.println("Сумма: " + amount + " тг");
        
        try {
            Thread.sleep(1000);
            System.out.println("Платеж успешно обработан!");
            return true;
        } catch (InterruptedException e) {
            System.out.println("Ошибка обработки платежа!");
            return false;
        }
    }

    @Override
    public String getPaymentMethod() {
        return "Банковская карта";
    }

    @Override
    public boolean canPay(double amount) {
        return amount > 0 && cardNumber != null && cardHolder != null;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }
}