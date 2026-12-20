package org.example.DeadLockWithLock;

import java.util.concurrent.locks.Lock;

public class TaskLockRunnable implements Runnable{

    private Lock lockA;
    private Lock lockB;

    public TaskLockRunnable(Lock lockA, Lock lockB) {
        this.lockA = lockA;
        this.lockB = lockB;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        try {
            System.out.println("Поток " + threadName + " пытается захватить первый lock");
            lockA.lock();
            System.out.println("Поток " + threadName + " захватил первый lock");
            Thread.sleep(100);
            try {
                System.out.println("Поток " + threadName + " пытается захватить второй lock");
                lockB.lock();
                System.out.println("Поток " + threadName + " захватил второй lock");
            } finally {
                lockB.unlock();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lockA.unlock();
        }
    }
}
