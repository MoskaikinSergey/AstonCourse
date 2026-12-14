package org.example.decoratorPattern;

public class Espresso implements Coffee{

    @Override
    public String getDescriprion() {
        return "Кофе эспрессо.";
    }

    @Override
    public int getPrice() {
        return 220;
    }
}
