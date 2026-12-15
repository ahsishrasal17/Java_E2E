package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Comparator {

    static void main() {

        List<Integer> list =new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(3);
        list.sort(null);
        System.out.println(list);

        List<String> words = Arrays.asList("banana", "orange", "apple", "mango");
        words.sort(null);
        System.out.println(words);

    }

}
