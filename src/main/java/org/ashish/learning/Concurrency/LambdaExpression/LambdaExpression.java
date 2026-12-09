package org.ashish.learning.Concurrency.LambdaExpression;

public class LambdaExpression {
    static void main() {
        Runnable runnable = () -> System.out.println("Hello");
        Thread t1 = new Thread(runnable);
        t1.start();
    }
}
