package org.ashish.learning.Java8;

import java.util.function.BinaryOperator;

public class BinaryOperatorInterface {

    static void main() {

        BinaryOperator<String> binaryOperator = (s,y) -> s + y;
        System.out.println(binaryOperator.apply("Ashish","Pratik"));
    }
}
