package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;

import java.util.Map;
import java.util.TreeMap;

public class ComparatorMap {

    static void main() {

        Map<Integer, Character> map = new TreeMap<>();
        map.put(2,'z');
        map.put(1,'f');
        map.put(3,'y');
        System.out.println("Before manual sorting " + map);

        Map<Integer, Character> desc = new TreeMap<>((a,b) -> b-a);
        desc.put(2,'z');
        desc.put(1,'f');
        desc.put(3,'y');
        System.out.println("After manual sorting " + desc);
    }
}
