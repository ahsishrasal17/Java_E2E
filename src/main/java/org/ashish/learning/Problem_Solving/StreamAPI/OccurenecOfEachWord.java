package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenecOfEachWord {

    static void main() {
        String str = "I am learning Streams API in Java java";

        Map<String, Long> result = Arrays.stream(str.split(" "))
                .map(x -> x.toLowerCase())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(result);
    }
}
