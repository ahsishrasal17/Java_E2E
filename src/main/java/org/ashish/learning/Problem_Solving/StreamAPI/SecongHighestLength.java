package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;

public class SecongHighestLength {


    static void main() {
        String str = "I am learning Streams API in Java";

        int result = Arrays.stream(str.split(" "))
                .map(x -> x.length())
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println(result);

    }
}
