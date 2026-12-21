package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;

import java.util.Arrays;
import java.util.List;

public class ComparatorLambda {

    static void main() {

        List<String> words = Arrays.asList("banana", "date", "apple", "mango");
        words.sort((a,b) -> a.length() - b.length());
        System.out.println(words);
    }
}
