package org.ashish.learning.Concurrency.ThreadMethods;

public class ThreadDeamon extends Thread {

    public void run(){
        while (true) {
            System.out.println("Thread is Running");
        }
    }

    static void main() {
        ThreadDeamon t1 = new ThreadDeamon();
        t1.setDaemon(true);
        t1.start();
        System.out.println("Main Finished");
    }
}
