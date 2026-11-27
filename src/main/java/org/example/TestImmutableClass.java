package org.example;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestImmutableClass {

    public static void main() {

        String name = "Vladimir";
        int age = 22;
        List<String> phoneNumbers = List.of("89777771111", "89999111111");
        Map<String, Integer> rating = new HashMap<>();
        rating.put("Math", 5);
        rating.put("Java", 5);

        ImmutableClass immutableClass = new ImmutableClass(name, age, phoneNumbers, rating);

        String nameInClass = immutableClass.getName();
        int ageInClass = immutableClass.getAge();
        List<String> phonesInClass = immutableClass.getPhoneNumbers();
        Map<String, Integer> ratingInClass = immutableClass.getRating();

        System.out.print("Имя: " + nameInClass + "\nВозраст: " + ageInClass + "\nНомера телефонов: ");
        for (String phone : phonesInClass) {
            System.out.print(phone + " ");
        }
        System.out.println("Оценки: ");
        for (Map.Entry<String, Integer> entry : ratingInClass.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

        nameInClass = "Владимир";
        ageInClass = 23;
        try {
            phonesInClass.add("89277771132");
            ratingInClass.put("OOP", 4);
        } catch (UnsupportedOperationException e) {
            System.out.println("Нельзя изменить!");
        }

//        Class<? extends ImmutableClass> aClass = immutableClass.getClass();
//
//        try {
//            Field nameField = aClass.getDeclaredField("name");
//            Field ageField = aClass.getDeclaredField("age");
//            Field phoneField = aClass.getDeclaredField("phoneNumbers");
//            Field ratingField = aClass.getDeclaredField("rating");
//
//            nameField.setAccessible(true);
//            ageField.setAccessible(true);
//            phoneField.setAccessible(true);
//            ratingField.setAccessible(true);
//
//            Field modifiersField = Field.class.getDeclaredField("modifiers");
//            modifiersField.setAccessible(true);
//            modifiersField.setInt(nameField, nameField.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
//            modifiersField.setInt(ageField, ageField.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
//            modifiersField.setInt(phoneField, phoneField.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
//            modifiersField.setInt(ratingField, ratingField.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
//
//            String nameInField = (String) nameField.get(immutableClass);
//
//
//            System.out.println(nameInField);
//
//        } catch (NoSuchFieldException e) {
//            throw new RuntimeException(e);
//        } catch (IllegalAccessException e) {
//            throw new RuntimeException(e);
//        }
    }
}
