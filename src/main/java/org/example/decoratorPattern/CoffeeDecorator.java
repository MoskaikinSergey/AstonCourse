package org.example.decoratorPattern;

public abstract class CoffeeDecorator implements Coffee{

    private Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee decoratedCoffee) {
        this.decoratedCoffee = decoratedCoffee;
    }

    @Override
    public String getDescriprion() {
        return decoratedCoffee.getDescriprion();
    }

    @Override
    public int getPrice() {
        return decoratedCoffee.getPrice();
    }
}
