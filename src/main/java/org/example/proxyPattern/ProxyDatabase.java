package org.example.proxyPattern;

import java.util.HashMap;
import java.util.Map;

public class ProxyDatabase implements Database{

    private RealDatabase realDatabase;

    private final Map<String, String> correctDataMap = Map.of("url", "jdbc:postgresql://localhost:5432/" +
            "postgres", "username", "postgres", "password", "1234");

    public ProxyDatabase(RealDatabase realDatabase) {
        this.realDatabase = realDatabase;
    }

    public RealDatabase getRealDatabase() {
        return realDatabase;
    }

    public void setRealDatabase(RealDatabase realDatabase) {
        this.realDatabase = realDatabase;
    }

    @Override
    public void connect(String url, String username, String password) {
        if (!correctDataMap.get("url").equals(url)) {
            System.out.println("[ProxyDatabase] Неверный url!!");
            return;
        }
        if (!correctDataMap.get("username").equals(username)) {
            System.out.println("[ProxyDatabase] Неверный пользователь!!");
            return;
        }
        if (!correctDataMap.get("password").equals(password)) {
            System.out.println("[ProxyDatabase] Неверный пароль пользователя!!");
            return;
        }
        System.out.println("[ProxyDatabase] Все проверки прошли успешно, подключаюсь к БД!!");
        realDatabase.connect(url, username, password);
    }
}
