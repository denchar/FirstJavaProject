package org.example;

public class LiveLock {
     public static void liveLockOne(Object lock1, Object lock2){
         String name = Thread.currentThread().getName();
         boolean working = true;
         int attempts = 0;

         while (working && attempts < 20) {
             synchronized (lock1) {
                 System.out.println(name + " захватил lock1");

                 try {
                     Thread.sleep(50);
                 } catch (InterruptedException e) {
                     Thread.currentThread().interrupt();
                 }

                 synchronized (lock2) {
                     // Если мы здесь — значит, resourceB тоже свободен, можно работать
                     System.out.println(name + " захватил lock2. Работа выполнена!");
                     working = false;
                 }
                 // Если ресурс B занят, мы просто отпускаем A и пробуем снова (это и создаёт livelock)
                 System.out.println(name + " lock2 занят, отпускаем lock1 и пробуем снова...");
             }
             attempts++;
         }
         if (working) {
             System.out.println(name + " ушёл в livelock: слишком много попыток без успеха.");
         }
     }

     public static void liveLockTwo(Object lock1, Object lock2){
         String name = Thread.currentThread().getName();
         boolean working = true;
         int attempts = 0;

         while (working && attempts < 20) {
             synchronized (lock2) {
                 System.out.println(name + " захватил lock2");

                 try {
                     Thread.sleep(50);
                 } catch (InterruptedException e) {
                     Thread.currentThread().interrupt();
                 }

                 synchronized (lock1) {
                     System.out.println(name + " захватил lock1. Работа выполнена!");
                     working = false;
                 }
                 System.out.println(name + " lock1 занят, отпускаем lock2 и пробуем снова...");
             }
             attempts++;
         }
         if (working) {
             System.out.println(name + " ушёл в livelock: слишком много попыток без успеха.");
         }
     }
}
