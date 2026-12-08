package org.ashish.learning.Concurrency.DeadLock;

class Pen{

    public synchronized void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying to use paper");
        paper.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName() + "Finished using Pen " + this);
    }
}

class Paper{

    public synchronized void writeWithPenAndPaper(Pen pen){
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen ");
        pen.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName() + "Finished using Paper " + this);
    }
}

class Task1 implements Runnable{

    private Pen pen;
    private Paper paper;

    public Task1(Pen pen, Paper paper){
        this.paper = paper;
        this.pen = pen;
    }

    public void run(){
        pen.writeWithPenAndPaper(paper);
    }
}

class Task2 implements Runnable{

    private Paper paper;
    private Pen pen;

    public Task2(Pen pen, Paper paper){
        this.paper = paper;
        this.pen = pen;
    }

    public void run(){
        paper.writeWithPenAndPaper(pen);
    }
}

public class DeadLockExample {
    static void main() {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen,paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}
