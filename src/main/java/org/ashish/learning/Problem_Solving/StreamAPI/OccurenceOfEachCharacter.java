package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenceOfEachCharacter {

    static void main() {
        String str = "Mississippi";

        Map<String, Long> result = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(result);

    }
}
