package org.ashish.learning.Collection.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {

    static void main() {

        List<Integer> list = new ArrayList<>(List.of(10,20,30));
        list.add(40);
        System.out.println(list);

        ListIterator<Integer> it = list.listIterator();
        while(it.hasNext()){
            if (it.next() == 20){
                it.add(25);
            }
        }
        System.out.println(list);
    }
}
