package org.ashish.learning.Concurrency.ThreadCommunication;

class SharedResource{
    private int data;
    private boolean hasdata;

    public synchronized void produce(int value){
            while(hasdata){
                try {
                    wait();
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
            data = value;
            hasdata = true;
            System.out.println("Produced " + value);
            notify();
    }

    public synchronized int consume(){
            while (!hasdata){
                try{
                    wait();
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
            hasdata = false;
            System.out.println("Consumed " + data);
            notify();
            return data;
    }
}

class Producer implements Runnable{

    private SharedResource resource;

    public Producer(SharedResource resource){
        this.resource = resource;
    }

    public void run(){
        for(int i=0; i<10; i++){
            resource.produce(i);
        }
    }
}

class Consumer implements Runnable{

    private SharedResource resource;

    public Consumer(SharedResource resource){
        this.resource = resource;
    }

    public void run(){
        for(int i=0; i<10; i++){
            int value = resource.consume();
        }
    }
}



public class ThreadCommunication {
    static void main() {
        SharedResource resource = new SharedResource();
        Thread t1 = new Thread(new Producer(resource));
        Thread t2 = new Thread(new Consumer(resource));

        t1.start();
        t2.start();
    }
}
