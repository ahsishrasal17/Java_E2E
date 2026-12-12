package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;

public class RemoveDuplicates {

    static void main() {
        String str = "dabcadefg";
        //str.chars().distinct().mapToObj(x -> (char)x).forEach(System.out::println);
        Arrays.stream(str.split("")).distinct().forEach(System.out::print);
    }
}
