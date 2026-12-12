package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;

public class SumOfUniqueElements {

    static void main() {
        int[] arr = {1,6,7,8,1,1,8,8,7};

        int result = Arrays.stream(arr)
                .distinct()
                .sum();

        System.out.println(result);
    }
}
