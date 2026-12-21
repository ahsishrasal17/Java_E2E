package org.ashish.learning.Concurrency.ThreadMethods;

public class ThreadInterrupt extends Thread {

    @Override
    public void run(){
        try{
            Thread.sleep(1000);
            System.out.println("Thread is running");
        }catch (InterruptedException e){
            System.out.println("Thread Interrupted: " + e);
        }
    }

    static void main() {
        ThreadInterrupt t1 = new ThreadInterrupt();
        t1.start();
        t1.interrupt();
    }
}
