package org.ashish.learning.Concurrency.ThreadMethods;

public class ThreadYield extends Thread{

    public ThreadYield(String message){
        super(message);
    }

    public void run(){
        for(int i=0; i<5; i++){
            System.out.println(Thread.currentThread().getName() + " is Running");
            Thread.yield();
        }
    }

    static void main() {
        ThreadYield t1 = new ThreadYield("t1");
        ThreadYield t2 = new ThreadYield("t2");
        t1.start();
        t2.start();
    }

}
