package org.example.builderPattern;

public class TestBuilderPattern {
    public static void main(String[] args) {
        Pizza.Builder builder = new Pizza.Builder();

        Pizza pizza = builder.addSize(25).addMushrooms().addPeperoni().addMushrooms().addCheeze().build();
        System.out.println("Полученная пицца: " + pizza);
    }
}
