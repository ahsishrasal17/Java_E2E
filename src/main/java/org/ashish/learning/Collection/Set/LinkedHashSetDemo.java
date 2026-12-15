package org.ashish.learning.Collection.Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo {

    static void main() {
        Set<String> hs = new HashSet<>();
        Set<String> lhs = new LinkedHashSet<>();

        for(String s : new String[]{"ashish","pratik","akshay","darshan"}){
            hs.add(s);
            lhs.add(s);
        }

        System.out.println(hs);
        System.out.println(lhs);
    }
}
