package org.example;

import java.util.List;

public final class ImmutableClass {

    private final String name;
    private final int age;
    private final List<String> phoneNumbers;

    public ImmutableClass(String name, int age, List<String> phoneNumbers) {
        this.name = name;
        this.age = age;
        this.phoneNumbers = List.copyOf(phoneNumbers);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getPhoneNumbers() {
        return List.copyOf(phoneNumbers);
    }

    static void main(String[] args) {

    }

}
