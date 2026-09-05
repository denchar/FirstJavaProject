package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Object lock1 = new Object();
        Object lock2 = new Object();


        Thread threadOneDeadLock = new Thread(() -> DeadLock.deadLockOne(lock1, lock2), "threadOne");
        Thread threadTwoDeadLock = new Thread(() -> DeadLock.deadlockTwo(lock1, lock2), "threadTwo");

        //   threadOneDeadLock.start();
        //   threadTwoDeadLock.start();

        Thread threadOneLiveLock = new Thread(() -> LiveLock.liveLockOne(lock1, lock2));
        Thread threadTwoLiveLock = new Thread(() -> LiveLock.liveLockTwo(lock1, lock2));

        //  threadOneLiveLock.start();
        //  threadTwoLiveLock.start();

        myRun();

    }

    private static final Object lock = new Object();
    private static boolean turnForOne = true;

    public static void myRun() {

            Thread t1 = new Thread(() -> {
                while (true) {
                    synchronized (lock) {

                        while (!turnForOne) {
                            try {
                                lock.wait();
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }

                        System.out.print("1");


                        turnForOne = false;
                        lock.notifyAll();
                    }
                }
            }, "Thread-1");

            Thread t2 = new Thread(() -> {
                while (true) {
                    synchronized (lock) {

                        while (turnForOne) {
                            try {
                                lock.wait();
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }

                        System.out.print("2");


                        turnForOne = true;
                        lock.notifyAll();
                    }
                }
            }, "Thread-2");

            t1.start();
            t2.start();
        }

}