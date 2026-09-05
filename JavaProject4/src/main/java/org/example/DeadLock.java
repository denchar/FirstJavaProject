package org.example;

public class DeadLock {
    public static void deadLockOne(Object lock1, Object lock2) {
        synchronized (lock1) {
            System.out.println("Поток 1: захватил lock1");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Поток 1: хочет захватить lock2...");
            synchronized (lock2) {
                System.out.println("Поток 1: захватил lock2");
            }
        }
    }

    public static void deadlockTwo(Object lock1, Object lock2) {

        synchronized (lock2) {
            System.out.println("Поток 2: захватил lock2");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Поток 2: хочет захватить lock1...");
            synchronized (lock1) {
                System.out.println("Поток 2: захватил lock1");
            }
        }

    }
}
