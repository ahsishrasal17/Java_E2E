package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingCharacterSet {

    static void main() {
        String str = "abba";

        Set<Character> seen = new HashSet<>();

        Character result = str.chars()
                .mapToObj(x -> (char)x)
                .filter(x -> !seen.add(x))
                .findFirst()
                .get();

        System.out.println(result);
    }
}
