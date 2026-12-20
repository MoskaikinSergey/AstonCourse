package org.example.LiveLock;

import java.util.concurrent.atomic.AtomicBoolean;

public class WorkerRunnable implements Runnable{
    private AtomicBoolean flag;

    public WorkerRunnable(AtomicBoolean flag) {
        this.flag = flag;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        while (true) {
            if (flag.get()) {
                System.out.println("Поток " + threadName + " увидел, что ресурс занят, уступает");
                flag.set(false);
                Thread.yield();
            } else {
                System.out.println("Поток " + threadName + " увидел, что ресурс свободен, занимает");
                flag.set(true);
                Thread.yield();
            }
        }
    }
}
