package org.ashish.learning.Java8;

import java.util.function.Function;

public class FunctionInterface {

    static void main() {

        Function<String, Integer> f1 = x -> x.length();
        System.out.println(f1.apply("Ashish"));

        Function<String, String> f2 = x -> x.substring(0,3);
        System.out.println(f2.apply("Ashish"));

        Function<String, String> f3 = s -> s.toUpperCase();
        Function<String, String> f4 = s -> s.substring(0,3);
        Function<String, String> result = f3.andThen(f4);
        System.out.println(result.apply("Ashish"));

        Function<Integer, Integer> f5 = x -> 2 * x;
        Function<Integer, Integer> f6 = x -> x * x * x;
        System.out.println(f5.andThen(f6).apply(3));
        System.out.println(f6.andThen(f5).apply(3));

        System.out.println(f5.compose(f6).apply(3));

        Function<String, String> identityFunction = Function.identity();
        System.out.println(identityFunction.apply("Ashish"));

    }
}
