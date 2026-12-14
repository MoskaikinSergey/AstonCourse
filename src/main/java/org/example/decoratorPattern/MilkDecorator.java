package org.example.decoratorPattern;

public class MilkDecorator extends CoffeeDecorator{

    public MilkDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String getDescriprion() {
        return super.getDescriprion() + " C добавлением молока.";
    }

    @Override
    public int getPrice() {
        return super.getPrice() + 40;
    }
}
