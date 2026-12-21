package org.ashish.learning.Java8;

import java.util.function.BiConsumer;

public class BiConsumerInterface {

    static void main() {

        BiConsumer<Integer, Integer> biConsumer = (x, y) -> System.out.println(x + y);
        biConsumer.accept(2,3);
    }
}
