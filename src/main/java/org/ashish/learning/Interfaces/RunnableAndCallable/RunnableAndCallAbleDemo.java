package org.ashish.learning.Interfaces.RunnableAndCallable;

import java.util.concurrent.*;


public class RunnableAndCallAbleDemo {

    static void main() throws ExecutionException, InterruptedException {

        Runnable runnable = () -> System.out.println("Task is executing " + Thread.currentThread().getName());
        Callable callable = () -> {
            System.out.println("Fetching Value " + Thread.currentThread().getName());
            return 100;
        };


        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(runnable);
        Future<Integer> future = executorService.submit(callable);
        System.out.println(future.get());

    }
}

