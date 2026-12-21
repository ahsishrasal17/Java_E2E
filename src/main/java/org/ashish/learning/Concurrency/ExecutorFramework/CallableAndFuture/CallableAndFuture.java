package org.ashish.learning.Concurrency.ExecutorFramework.CallableAndFuture;

import java.util.concurrent.*;

public class CallableAndFuture {

    static void main() {

        ExecutorService executor = Executors.newFixedThreadPool(2);

       Future<Integer> f1 =  executor.submit( () -> {
            try{
                System.out.println(Thread.currentThread().getName() + ":" + Thread.currentThread().getState());
                Thread.sleep(3000);
            } catch (InterruptedException e) {
            }
            return 10;
        });
        System.out.println(Thread.currentThread().getName() + ":" + Thread.currentThread().getState());
       try {
           System.out.println(f1.get());
       }catch (InterruptedException e) {
           System.out.println(e.getCause());
           Thread.currentThread().interrupt();
       }catch (ExecutionException e){
           System.out.println(e.getCause());
       }
       executor.shutdown();
    }
}
