package org.ashish.learning.Concurrency.ThreadLocks.IntrinsicLock;


class Counter{
    private int count;

    public synchronized void increment(){
            count++;
    }

    public int getCount(){
        return count;
    }
}

public class Synchronization {
    static void main() {
        Counter counter = new Counter();
        MyThread1 t1 = new MyThread1(counter);
        MyThread1 t2 = new MyThread1(counter);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }catch (Exception e){
            System.out.println(e);
        }
        System.out.println(counter.getCount());
    }
}

class MyThread1 extends Thread {
    private Counter counter;

    public MyThread1(Counter counter) {
        this.counter = counter;
    }

    public void run(){
        for(int i=0; i<1000; i++){
            counter.increment();
        }
    }

}
