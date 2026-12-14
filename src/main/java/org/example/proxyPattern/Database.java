package org.example.proxyPattern;

@FunctionalInterface
public interface Database {

    public void connect(String url, String username, String password);
}
