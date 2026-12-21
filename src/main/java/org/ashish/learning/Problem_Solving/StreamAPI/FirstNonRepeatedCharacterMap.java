package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacterMap {

    static void main() {
        String str = "Hello World";

        Map<Character, Long> map = str.chars()
                .mapToObj(x -> (char)x)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()));

        System.out.println(map);

        Character result = map.entrySet()
                .stream()
                .filter(x -> x.getValue().equals(1L))
                .map(x -> x.getKey())
                .findFirst().orElse(null);

        System.out.println(result);
    }
}
