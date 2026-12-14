package org.example.strategyPattern;

public class OnlineStore {

    private PaymentStrategy paymentStrategy;

    public OnlineStore(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        System.out.println("Был изменен метод оплаты");
        this.paymentStrategy = paymentStrategy;
    }

    private PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void makePayment(int amount) {
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("Не выбран способ оплаты");
        }
        System.out.println("Оформляем заказ на " + amount + "у.е.!");
        paymentStrategy.pay(amount);
    }
}
