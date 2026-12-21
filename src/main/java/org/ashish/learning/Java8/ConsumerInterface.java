package org.ashish.learning.Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInterface {

    static void main() {

        Consumer<String> consumer = s -> System.out.println(s);
        consumer.accept("Ashish");

        Consumer<List<Integer>> listConsumer1 = li -> {
            for(Integer i : li) {
                System.out.println(i + 100);
            }
        };
        listConsumer1.accept(Arrays.asList(1,2,3,4));

        Consumer<List<Integer>> listConsumer2 = li -> {
            for(Integer i : li){
                System.out.println(i);
            }
        };

        listConsumer2.andThen(listConsumer1).accept(Arrays.asList(1,2,3,4));
    }
}
