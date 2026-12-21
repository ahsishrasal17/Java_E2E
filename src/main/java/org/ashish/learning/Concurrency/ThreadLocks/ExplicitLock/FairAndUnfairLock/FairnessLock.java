package org.ashish.learning.Concurrency.ThreadLocks.ExplicitLock.FairAndUnfairLock;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Resource1{
    Lock fairLock = new ReentrantLock(true);

    public void accessResource(){
        fairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " acquired the lock ");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }finally {
            System.out.println(Thread.currentThread().getName() + " released the lock ");
            fairLock.unlock();
        }
    }
}

public class FairnessLock {
    static void main() {
        Resource1 resource = new Resource1();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                resource.accessResource();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        t1.start();
        t2.start();
        t3.start();
    }

}
