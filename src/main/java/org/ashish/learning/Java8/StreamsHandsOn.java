package org.ashish.learning.Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsHandsOn {

    static void main() {

        List<Integer> list = Arrays.asList(1,35,65,68,34,23,76,890,23,45,763,57,9,4);
        List<Integer> filteredList = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(filteredList);

        List<Integer> mappedList = filteredList.stream()
                .map(x -> x/2)
                .collect(Collectors.toList());
        System.out.println(mappedList);


        List<Integer> list1 = Arrays.asList(0,1,4,3,6,7,9,1234,4567,4534,34, 657, 634,342,34,1,4,6);
        List<Integer> distinctList = list1.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x/2)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(distinctList);

        List<Integer> list2 = Arrays.asList(1,3,34,56,34,4,6,8,123,345,6,8,4,12,345,65,377);
        List<Integer> sortedList = list2.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x/2)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedList);

        List<Integer> list3 = Arrays.asList(2,4,6,34,123,7,8,6,134,78,90,4,0);
        List<Integer> descSortedList = list3.stream()
                .filter(x -> x % 2== 0)
                .map(x -> x/2).distinct()
                .sorted((a,b) -> b-a)
                .collect(Collectors.toList());
        System.out.println(descSortedList);

        List<Integer> list4 = Arrays.asList(1,4,6,23,1,6,67,4345,4,1234,5,576,1,45,31,64);
        List<Integer> limitList = list4.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x/2)
                .distinct()
                .sorted((a,b) -> b-a)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(limitList);

        List<Integer> listt = Stream.iterate(0, n -> n + 1)
                .limit(101)
                .skip(1)
                .filter(x -> x % 2 == 0)
                .map(x -> x/10)
                .distinct()
                .sorted()
                .peek(x -> System.out.println(x))
                .collect(Collectors.toList());
        System.out.println(listt);

        Integer min = Stream.iterate(0, n -> n + 1)
                .limit(101)
                .map(x -> x/20)
                .distinct()
                .peek(x -> System.out.println(x))
                .max((a,b) -> b-a)
                .get();
        System.out.println(min);

        Long count = Stream.iterate(0, n -> n + 1)
                .limit(101)
                .map(x -> x/20).
                distinct()
                .count();
        System.out.println(count);
    }
}
