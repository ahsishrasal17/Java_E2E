package org.ashish.learning.Concurrency.ThreadMethods;

public class MyThread extends Thread{

    public void run(){
        System.out.println("Running");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println(t1.getState());
        System.out.println(Thread.currentThread().getName());
        t1.start();
        System.out.println(t1.getState());
        Thread.sleep(100);
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());
    }
}
