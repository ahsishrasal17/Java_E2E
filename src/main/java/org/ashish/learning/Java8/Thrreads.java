package org.ashish.learning.Java8;

public class Thrreads {

    static void main() {

        Runnable runnable = () -> {
            for(int i=0; i<10; i++){
                System.out.println("Hello" + i + " by " + Thread.currentThread().getName());
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();

        for(int i=0; i<10; i++){
            System.out.println("Bye" + i + " by " + Thread.currentThread().getName());
        }
    }
}
