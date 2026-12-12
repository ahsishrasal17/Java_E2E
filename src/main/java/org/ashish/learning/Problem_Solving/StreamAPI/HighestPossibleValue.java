package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;

public class HighestPossibleValue {

    static void main() {
        int[] arr = {1,2,3,4,5};
        Arrays.stream(arr)
                .boxed()
                .sorted((a,b) -> b - a)
                .forEach(System.out::print);
    }
}
