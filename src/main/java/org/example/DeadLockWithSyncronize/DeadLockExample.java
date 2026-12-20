package org.example.DeadLockWithSyncronize;

public class DeadLockExample {
    // DeadLock с помощью synchronize блоков
    public static void main(String[] args) {

        String lockA = "lockA";
        String lockB = "lockB";

        Thread thread1 = new Thread(new TaskRunnable(lockA, lockB));
        Thread thread2 = new Thread(new TaskRunnable(lockB, lockA));

        thread1.start();
        thread2.start();
    }
}
