package org.ashish.learning.Java8;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryOperatorInterface {

    static void main() {

        UnaryOperator<Integer> unaryOperator = x -> x * x;
        System.out.println(unaryOperator.apply(5));

        UnaryOperator<String> unaryOperator1 = s -> s.toUpperCase();
        System.out.println(unaryOperator1.apply("ashish"));
    }
}
