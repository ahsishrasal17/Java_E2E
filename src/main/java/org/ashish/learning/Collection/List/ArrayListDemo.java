package org.ashish.learning.Collection.List;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

    static void main() {

        List<Integer> array = new ArrayList(4);
        array.add(10);
        array.add(20);
        array.add(30);
        System.out.println(array);
        System.out.println(array.size());
        array.add(40);
        array.add(50);
        System.out.println(array.size());
    }
}
