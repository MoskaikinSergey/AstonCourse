package org.example.chainPattern;

import java.util.Arrays;
import java.util.List;

public class EngineerHandler extends SupportHandler{

    private static final List<String> engineerMessages = Arrays.asList("ошибку", "баг", "глючит", "не работает");

    @Override
    public boolean canHandle(String message) {
        for (String word : engineerMessages) {
            if (message.contains(word)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void process(String message) {
        System.out.println("Решаю ваш запрос " + message + " в роли инженера");
    }
}
