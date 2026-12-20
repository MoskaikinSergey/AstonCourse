package org.example.LiveLock;

import java.util.concurrent.atomic.AtomicBoolean;

public class TestLiveLock {

    public static void main(String[] args) {
        AtomicBoolean flag = new AtomicBoolean(false);

        Thread thread1 = new Thread(new WorkerRunnable(flag));
        Thread thread2 = new Thread(new WorkerRunnable(flag));

        thread1.start();
        thread2.start();
    }
}
