package org.ashish.learning.Concurrency.DeadLock;

class Pen1{

    public synchronized void writeWithPenAndPaper(Paper1 paper){
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying to use paper");
        paper.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName() + "Finished using Pen " + this);
    }
}

class Paper1{

    public synchronized void writeWithPenAndPaper(Pen1 pen){
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen ");
        pen.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName() + "Finished using Paper " + this);
    }
}

class Task3 implements Runnable{

    private Pen1 pen;
    private Paper1 paper;

    public Task3(Pen1 pen, Paper1 paper){
        this.paper = paper;
        this.pen = pen;
    }

    public void run(){
        pen.writeWithPenAndPaper(paper);
    }
}

class Task4 implements Runnable{

    private Paper1 paper;
    private Pen1 pen;

    public Task4(Pen1 pen, Paper1 paper){
        this.paper = paper;
        this.pen = pen;
    }

    public void run(){
        synchronized (pen) {
            paper.writeWithPenAndPaper(pen);
        }
    }
}

public class DeadLockSolution {
    static void main() {
        Pen1 pen = new Pen1();
        Paper1 paper = new Paper1();

        Thread thread1 = new Thread(new Task3(pen,paper), "Thread-1");
        Thread thread2 = new Thread(new Task4(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}
