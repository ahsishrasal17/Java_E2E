package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;

import java.util.*;
import java.util.Comparator;


class MyComparator implements Comparator<Integer>{

    public int compare(Integer o1, Integer o2){
        return o1 - o2;
    }
}

class MyStringLength implements Comparator<String>{

    public int compare(String s1, String s2){
        return s2.length() - s1.length();
    }
}

public class ComparatorWorking {

    static void main() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(4);
        list.add(2);
        list.add(3);

        list.sort(new MyComparator());
        System.out.println(list);


        List<String> words = new ArrayList<>(Arrays.asList("banana", "date", "apple"));
        //Collections.sort(words, new MyStringLength());
        words.sort(new MyStringLength());
        System.out.println(words);
    }
}
