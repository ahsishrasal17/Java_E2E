package org.ashish.learning.Collection.Map.HashTable;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {

    static void main() {

        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Ashish");
        hashtable.put(2,"Pratik");
        hashtable.put(3,"Akshay");
        hashtable.put(4, "Darshan");
        System.out.println(hashtable);
        System.out.println("Value for key2: " + hashtable.get(2));
        System.out.println("Does key 3 Exist: " + hashtable.containsKey(3));
        hashtable.remove(1);
        System.out.println("Afetr removing jey 1: " + hashtable);
        //hashtable.put(null, "ABC");
        //hashtable.put(4, null);
        System.out.println();

        Hashtable<Integer, String> map = new Hashtable<>();
        Thread t1 = new Thread( () -> {
            for(int i=0; i<1000; i++){
                map.put(i, "Thread1");
            }
        });
        Thread t2 = new Thread( () -> {
            for(int i=1000; i<2000; i++){
                map.put(i, "Thread2");
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        System.out.println(map.size());
    }

}
