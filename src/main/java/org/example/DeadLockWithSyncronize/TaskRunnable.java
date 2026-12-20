package org.example.DeadLockWithSyncronize;

public class TaskRunnable implements Runnable{

    private String lockA;
    private String lockB;

    public TaskRunnable(String lockA, String lockB) {
        this.lockA = lockA;
        this.lockB = lockB;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        System.out.println("Поток " + threadName + " пытается захватить монитора объекта " + lockA);
        synchronized (lockA) {
            System.out.println("Поток " + threadName + " захватил монитор объекта " + lockA);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Поток " + threadName + " пытается захватить монитора объекта " + lockB);
            synchronized (lockB) {
                System.out.println("Поток " + threadName + " захватил монитор объекта " + lockB);
            }
        }
    }
}
