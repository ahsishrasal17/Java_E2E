package org.ashish.learning.Concurrency.ThreadCreation;

public class MultiThreading2 implements Runnable {
    int threadNumber;

    public MultiThreading2(int threadNumber){
        this.threadNumber = threadNumber;
    }

    public void run(){
        for(int i=1; i<=5;i++){
            System.out.println(i + " from thread " + threadNumber);
            try { 
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}


class ThreadDemo{
    static void main() {
        for(int i=0; i<=3;i++) {
            MultiThreading2 multi = new MultiThreading2(i);
            Thread myThread = new Thread(multi);
            myThread.start();
        }
    }
}
