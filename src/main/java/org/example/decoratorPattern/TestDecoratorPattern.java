package org.example.decoratorPattern;

public class TestDecoratorPattern {

    public static void main(String[] args) {
        Coffee coffee = new Espresso();
        System.out.println(coffee.getDescriprion() + " Цена: " + coffee.getPrice());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescriprion() + " Цена: " + coffee.getPrice());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescriprion() + " Цена: " + coffee.getPrice());

        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescriprion() + " Цена: " + coffee.getPrice());
    }
}
