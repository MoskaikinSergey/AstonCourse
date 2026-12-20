package org.example.PrintChars;

import java.util.concurrent.atomic.AtomicBoolean;

public class PrintCharsTest {
    public static void main(String[] args) {

        AtomicBoolean turn = new AtomicBoolean(true);
        Object lock = new Object();

        Thread thread1 = new Thread(new PrintOneRunnable('1', lock, turn));
        Thread thread2 = new Thread(new PrintTwoRunnable('2', lock, turn));

        thread1.start();
        thread2.start();

    }
}
