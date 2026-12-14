package org.example.chainPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OperatorHandler extends SupportHandler{

    private static final List<String> operatorMessages = Arrays.asList("пароль", "как войти", "логин", "регистрация");

    @Override
    public boolean canHandle(String message) {
        for (String word : operatorMessages) {
            if (message.contains(word)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void process(String message) {
        System.out.println("Решаю ваш запрос " + message + " в роли оператора");
    }
}
