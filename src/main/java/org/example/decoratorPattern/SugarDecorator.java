package org.example.decoratorPattern;

public class SugarDecorator extends CoffeeDecorator{

    public SugarDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String getDescriprion() {
        return super.getDescriprion() + " С добавлением сахара.";
    }

    @Override
    public int getPrice() {
        return super.getPrice() + 10;
    }
}
