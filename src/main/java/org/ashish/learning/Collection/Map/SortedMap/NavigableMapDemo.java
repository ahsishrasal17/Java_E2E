package org.ashish.learning.Collection.Map.SortedMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {

    static void main() {

        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(1,"Ashish");
        navigableMap.put(4,"Pratik");
        navigableMap.put(2,"Akshay");
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerKey(6));
        System.out.println(navigableMap.ceilingKey(2));
        System.out.println(navigableMap.descendingMap());

    }
}
