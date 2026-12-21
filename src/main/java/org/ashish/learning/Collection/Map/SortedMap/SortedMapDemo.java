package org.ashish.learning.Collection.Map.SortedMap;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {

    static void main() {

        SortedMap<String, Integer> sortedMap = new TreeMap<>();
        sortedMap.put("Ashish", 91);
        sortedMap.put("Pratik", 89);
        sortedMap.put("Akshay", 92);
        sortedMap.put("Akash", 85);
        System.out.println(sortedMap);
        System.out.println();

        System.out.println(sortedMap.firstKey());
        System.out.println(sortedMap.lastKey());
        System.out.println(sortedMap.headMap("Ashish"));
        System.out.println(sortedMap.tailMap("Akshay"));
        System.out.println(sortedMap.subMap("Akash", "Ashish"));
    }
}
