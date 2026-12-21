package org.ashish.learning.Problem_Solving.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CreateListWithIntegersOnly {

    static void main() {

        String[] s = {"abc","123","456","xyz"};

        List<Integer> result = Arrays.stream(s)
                .filter(x -> x.matches("[0-9]+"))
                .map(x -> Integer.parseInt(x))
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
