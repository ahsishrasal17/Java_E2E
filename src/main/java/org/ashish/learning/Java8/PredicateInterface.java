package org.ashish.learning.Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

public class PredicateInterface {

    static void main() {

        Predicate<Integer> salary = x -> x > 1000;
        System.out.println(salary.test(200));

        Predicate<Integer> isEven = x -> x%2 == 0;
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        for(int i : numbers){
            if(isEven.test(i)){
                System.out.println(i);
            }
        }

        Predicate<String> firstLetter = x -> x.toLowerCase().charAt(0) == 'a';
        System.out.println(firstLetter.test("Ashish"));

        Predicate<String> lastletter = x -> x.toLowerCase().charAt(x.length() - 1) == 'h';
        Predicate<String> and = firstLetter.and(lastletter);
        System.out.println(and.test("Ashish"));

        Predicate<String> or = firstLetter.or(lastletter);
        System.out.println(or.test("Ashishfd"));

        System.out.println(firstLetter.negate().test("Ashish"));

        Predicate<Object> predicate = Predicate.isEqual("Ashish");
        System.out.println(predicate.test("ashish"));

    }
}
