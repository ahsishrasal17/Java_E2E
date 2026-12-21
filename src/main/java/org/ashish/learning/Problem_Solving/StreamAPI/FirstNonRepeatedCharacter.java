package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {

    static void main() {
        String str = "Hello World";

        int first = str.indexOf("H");
        int last = str.lastIndexOf("H");

        System.out.println(first + " : " + last);

        String result = Arrays.stream(str.split(""))
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
                .findFirst()
                .get();

        System.out.println(result);



    }
}
