package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;

public class WordsWithSpecifiedNumberOfVowels {

    static void main() {
        String str = "I am learning Streams API in Java";
        int n = 2;

        Arrays.stream(str.split(" "))
                .filter(x -> x.replaceAll("[^aeiouAEIOU]", "").length() == n)
                .forEach(System.out::println);

    }
}
