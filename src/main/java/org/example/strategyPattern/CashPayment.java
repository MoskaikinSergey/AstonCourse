package org.example.strategyPattern;

public class CashPayment implements PaymentStrategy{

    @Override
    public void pay(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        System.out.println("Была произведена оплата наличными на сумму " + amount + "!");
    }
}
