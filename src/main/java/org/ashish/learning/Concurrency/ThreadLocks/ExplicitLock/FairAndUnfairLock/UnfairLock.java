package org.ashish.learning.Concurrency.ThreadLocks.ExplicitLock.FairAndUnfairLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Resource {

        Lock unfairLock = new ReentrantLock();

        public void accessResource(){
            unfairLock.lock();
            try{
                System.out.println(Thread.currentThread().getName() + " acquired the lock");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }finally {
                System.out.println(Thread.currentThread().getName() + " releasing the lock");
                unfairLock.unlock();
            }
        }


}

public class UnfairLock{
    static void main() {

        Resource resource = new Resource();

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
