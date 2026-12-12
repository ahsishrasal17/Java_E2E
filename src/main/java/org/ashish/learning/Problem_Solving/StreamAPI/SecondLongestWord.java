package org.ashish.learning.Problem_Solving.StreamAPI;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class SecondLongestWord {

    static void main() {

        String str = "I am learning Streams API in Java";

        String result = Arrays.stream(str.split(" "))
                .sorted((a,b) -> b.length() - a.length())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(result);
    }
}
