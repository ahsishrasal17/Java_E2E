package org.ashish.learning.Collection.Set;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetHandOn {

    static void main() {
        TreeSet<Integer> ts = new TreeSet<>(Comparator.reverseOrder());
        ts.add(20);
        ts.add(30);
        ts.add(60);
        ts.add(10);
        ts.add(40);

        System.out.println(ts);

        TreeSet<Integer> ts1 = new TreeSet<>();
        ts1.add(20);
        ts1.add(30);
        ts1.add(60);
        ts1.add(10);
        ts1.add(40);

        System.out.println(ts1);
        System.out.println();

        System.out.println(ts1.first());
        System.out.println(ts1.last());
        System.out.println();

        System.out.println(ts1.lower(20));
        System.out.println(ts1.floor(35));
        System.out.println(ts1.floor(40));
        System.out.println();

        System.out.println(ts1.ceiling(35));

        System.out.println(ts1.headSet(30));
        System.out.println(ts1.tailSet(30));
        System.out.println();

        System.out.println(ts1.subSet(10,40));
        System.out.println(ts1.pollFirst());
        System.out.println(ts1);




    }
}
