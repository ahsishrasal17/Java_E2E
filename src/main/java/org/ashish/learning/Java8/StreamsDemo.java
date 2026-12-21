package org.ashish.learning.Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsDemo {

    static void main() {

        //Ways to create stream

        String[] array = {"Ashish", "Pratik", "Akshay", "Darshan"};
        Stream<String> stream1 = Arrays.stream(array);

        List<String> list = Arrays.asList("Ashish", "Pratik", "Darshan", "Akshay");
        Stream<String> stream2 = list.stream();

        Stream<Integer> stream3 = Stream.of(1,2,3,4,5);
        Stream<String> stream4 = Stream.of("Ashish", "Pratik", "Darshan", "Akshay");

        Stream<Integer> stream5 = Stream.iterate(0, n -> n+1).limit(100);

        Stream<String> stream6 = Stream.generate(() -> "hello").limit(5);

        Stream<Integer> stream7 = IntStream.range(0,5).boxed();

        //imperative approach
        int[] arr = {1,2,3,4,5};
        int sum = 0;
        for(int i=0; i<arr.length ;i++){
            if(i % 2 == 0){
                sum += arr[i];
            }
        }

        //declarative approach
        int[] arr1 = {1,2,3,4,5};
        int sum2 = Arrays.stream(arr1).filter(n -> n % 2 == 0).sum();
        System.out.println(sum2);


    }
}
