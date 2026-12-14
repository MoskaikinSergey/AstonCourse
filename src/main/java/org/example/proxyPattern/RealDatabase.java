package org.example.proxyPattern;

public class RealDatabase implements Database{

    @Override
    public void connect(String url, String username, String password) {
        System.out.println("[RealDatabase] Было выполнено подключение к " + url);
    }
}
