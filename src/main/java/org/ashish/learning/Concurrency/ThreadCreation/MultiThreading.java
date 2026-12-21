package org.ashish.learning.Concurrency.ThreadCreation;

public class MultiThreading extends Thread{

    private int threadNumber;

    public MultiThreading (int threadNumber){
        this.threadNumber = threadNumber;
    }

    @Override
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println(i + " from thread " + threadNumber);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class Demo{
    static void main() {

        for(int i=0; i<=3;i++) {
            MultiThreading multi = new MultiThreading(i);
            multi.start();
        }
        throw new RuntimeException();
    }
}
