package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatedCharacter {

    static void main() {

        String str = "abba";

                Character result = str.chars()
                .mapToObj(x -> (char)x)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                        .entrySet().stream()
                        .filter(x -> x.getValue() > 1L)
                        .map(x -> x.getKey())
                        .findFirst().get();

        System.out.println(result);

    }
}
