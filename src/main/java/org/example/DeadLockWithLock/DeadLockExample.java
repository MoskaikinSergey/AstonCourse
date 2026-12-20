package org.example.DeadLockWithLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockExample {
    // DeadLock с помощью ReentrantLock
    public static void main(String[] args) {

        Lock lockA = new ReentrantLock();
        Lock lockB = new ReentrantLock();

        Thread thread1 = new Thread(new TaskLockRunnable(lockA, lockB));
        Thread thread2 = new Thread(new TaskLockRunnable(lockB, lockA));

        thread1.start();
        thread2.start();
    }
}
