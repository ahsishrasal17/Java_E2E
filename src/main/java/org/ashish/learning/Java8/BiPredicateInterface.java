package org.ashish.learning.Java8;

import java.util.function.*;

public class BiPredicateInterface {

    static void main() {

        BiPredicate<Integer, Integer> biPredicate = (x, y) -> x % 2 == 0 && y % 2 == 0;
        System.out.println(biPredicate.test(2,4));

        BiPredicate<String, Integer> biPredicate1 = (x, y) -> x.length() == y;
        System.out.println(biPredicate1.test("Ashish", 5));
    }
}
