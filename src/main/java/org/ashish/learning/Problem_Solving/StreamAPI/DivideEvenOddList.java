package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DivideEvenOddList {

    static void main() {


        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};

        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());

        Map<Boolean, List<Integer>> checkedList = list.stream()
                .collect(Collectors.groupingBy(x -> x%2 == 0, Collectors.toList()));

        System.out.println(checkedList.get(true));
        System.out.println(checkedList.get(false));
    }
}