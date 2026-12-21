package org.ashish.learning.Collection.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SynchronizedListDemo {

    static void main() {
        List<Integer> unsafelist = new ArrayList<>();
        List<Integer> safeList = Collections.synchronizedList(new ArrayList<>());

        Runnable addToUnsafe = () -> {
            for(int i=0; i<1000; i++){
                unsafelist.add(i);
            }
        };

        Runnable addToSafe = () -> {
            for(int i=0; i<1000; i++){
                safeList.add(i);
            }
        };

        Thread t1 = new Thread(addToUnsafe);
        Thread t2 = new Thread(addToUnsafe);
        Thread t3 = new Thread(addToSafe);
        Thread t4 = new Thread(addToSafe);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try
        {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        }catch (Exception e){
            System.out.println(e);
        }

        System.out.println("Unsafe List " + unsafelist.size());
        System.out.println("Safe List " + safeList.size());
    }
}
