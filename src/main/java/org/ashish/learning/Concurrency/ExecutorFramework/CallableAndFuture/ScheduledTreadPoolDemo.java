package org.ashish.learning.Concurrency.ExecutorFramework.CallableAndFuture;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledTreadPoolDemo {

    static void main() {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        scheduler.schedule( () -> {
            System.out.println("Hello");
                },2, TimeUnit.SECONDS);
    }
}
