package org.example.PrintChars;

import java.util.concurrent.atomic.AtomicBoolean;

public class PrintOneRunnable implements Runnable{

    private char printableChar;
    private Object lock;
    private AtomicBoolean turn;
    public PrintOneRunnable(char printableChar, Object lock, AtomicBoolean turn) {
        this.printableChar = printableChar;
        this.lock = lock;
        this.turn = turn;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            synchronized (lock) {
                while (!turn.get()) {
                    try {
                        Thread.sleep(10);
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.print(printableChar);
                turn.set(false);
                lock.notify();
            }
        }
    }
}
