package org.example;

import java.util.List;
import java.util.Map;

public final class ImmutableClass {

    private final String name;
    private final int age;
    private final List<String> phoneNumbers;
    private final Map<String, Integer> rating;

    public ImmutableClass(String name, int age, List<String> phoneNumbers, Map<String, Integer> rating) {
        this.name = name;
        this.age = age;
        this.phoneNumbers = List.copyOf(phoneNumbers);
        this.rating = Map.copyOf(rating);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getPhoneNumbers() {
        // Можно возвращить просто List т.к. он уже иммутабельный
        return phoneNumbers;
    }

    public Map<String, Integer> getRating() {
        // Можно возвращить просто Map т.к. он уже иммутабельный
        return rating;
    }
}