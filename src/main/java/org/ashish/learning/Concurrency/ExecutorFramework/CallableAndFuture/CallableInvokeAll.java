package org.ashish.learning.Concurrency.ExecutorFramework.CallableAndFuture;

import java.util.List;
import java.util.concurrent.*;

public class CallableInvokeAll {

    static void main() throws InterruptedException {

        ExecutorService execute = Executors.newFixedThreadPool(2);

        List<Callable<Integer>> tasks = List.of(
                () -> 10,
                () -> 20,
                () -> 30
        );

        List<Future<Integer>> future = execute.invokeAll(tasks);
        for(Future<Integer> i : future){
            try {
                System.out.println(i.get());
            }catch (ExecutionException e){
                System.out.println(e.getCause());
            }finally {
                execute.shutdown();
            }
        }
    }
}
