package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;

public class LongestWord {

    static void main() {
         String str = "I am learning Streams API in Java";
        String longest = Arrays.stream(str.split(" ")).max(Comparator.comparing(String::length)).get();
        System.out.println(longest);
    }
}
