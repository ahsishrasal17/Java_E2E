package org.ashish.learning.Collection.List;

import java.util.ArrayList;
import java.util.List;

public class ArrayListBasics {

    static void main(String[] args) {

        List<Integer> array = new ArrayList<>();
        array.add(10);
        array.add(20);
        array.add(30);
        System.out.println(array);
        array.add(0,0);
        System.out.println(array);
        array.set(1, 15);
        System.out.println(array);
        array.remove(0);
        System.out.println(array);
        System.out.println(array.remove(Integer.valueOf(20)));
        System.out.println(array);
        System.out.println(array.isEmpty());
        System.out.println(array.get(1));
        System.out.println(array.indexOf(15));
        array.remove(Integer.valueOf(30));
        array.add(null);
        array.add(null);
        array.add(30);
        System.out.println(array);
    }
}
