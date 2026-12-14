package org.example.strategyPattern;

public class TestStrategyPattern {

    public static void main(String[] args) {
        try {
            PaymentStrategy ps1 = new CardPayment("4444 1222 3221 6521");
            PaymentStrategy ps2 = new CashPayment();

            OnlineStore onlineStore = new OnlineStore(ps1);

            onlineStore.makePayment(400);

            onlineStore.setPaymentStrategy(ps2);

            onlineStore.makePayment(900);

            // Негативные тесты

            onlineStore.makePayment(-2300);

            onlineStore.setPaymentStrategy(null);

            onlineStore.makePayment(9000);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
