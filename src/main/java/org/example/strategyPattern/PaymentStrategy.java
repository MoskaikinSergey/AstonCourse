package org.example.strategyPattern;

@FunctionalInterface
public interface PaymentStrategy {

    public void pay(int amount);

}
