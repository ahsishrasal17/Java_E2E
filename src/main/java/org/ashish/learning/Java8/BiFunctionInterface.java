package org.ashish.learning.Java8;

import java.util.function.BiFunction;

public class BiFunctionInterface {

    static void main() {

        BiFunction<String, String, Integer> biFunction = (x, y) -> x.length() + y.length();
        System.out.println(biFunction.apply("Ashish","Pratik"));
    }
}
