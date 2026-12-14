package org.example.proxyPattern;

public class TestProxyPattern {
    public static void main(String[] args) {
        ProxyDatabase proxyDatabase = new ProxyDatabase(new RealDatabase());

        proxyDatabase.connect("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234");

        proxyDatabase.connect("1234", "postgres", "1234");
        proxyDatabase.connect("jdbc:postgresql://localhost:5432/postgres", "postgres1234", "1234");
        proxyDatabase.connect("jdbc:postgresql://localhost:5432/postgres", "postgres", "4321");

    }
}
