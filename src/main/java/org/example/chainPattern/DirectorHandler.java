package org.example.chainPattern;

import java.util.Arrays;
import java.util.List;

public class DirectorHandler extends SupportHandler{

    private static final List<String> directorMessages = Arrays.asList("жалоба", "возврат");

    @Override
    public boolean canHandle(String message) {
        for (String word : directorMessages) {
            if (message.contains(word)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void process(String message) {
        System.out.println("Решаю ваш запрос " + message + " в роли директора");
    }
}
