package org.example.strategyPattern;

public class CardPayment implements PaymentStrategy {

    private final String cardNumber;

    public CardPayment (String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        System.out.println("Была произведена оплата картой " + cardNumber + " на сумму " +
                amount + "!");
    }
}
