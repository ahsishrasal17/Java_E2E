package org.ashish.learning.Collection.Set;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

    static void main() {
        Set<String> set = new HashSet<>();
        set.add("Ashish");
        set.add("Pratik");
        set.add("Darshan");
        set.add("Akshay");
        set.add("Ashish");
        set.add("Akash");
        set.add(null);
        System.out.println(set);
        System.out.println(set.size());

        System.out.println(set.contains("Ashish"));
        set.remove("Akash");
        System.out.println(set);

        for(String s : set){
            System.out.println(s);
        }

        set.clear();
        System.out.println(set.isEmpty());
    }
}
