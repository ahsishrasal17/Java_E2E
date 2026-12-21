package org.ashish.learning.Concurrency.ThreadMethods;

public class ThreadPriority extends Thread{

    public ThreadPriority(String name){
        super(name);
    }

    public void run(){
        for(int i=0; i<5; i++){
            String a = "";
            for(int j=0; j<10000; j++){
                a += "a";
            }
            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " -count: " + i);
        }
            try{
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
    }

    static void main() {
        ThreadPriority l = new ThreadPriority("Low priority Thread");
        ThreadPriority m = new ThreadPriority("Medium Priority Thread");
        ThreadPriority h = new ThreadPriority("High Priority Thread");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
