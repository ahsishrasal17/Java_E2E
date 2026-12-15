package org.ashish.learning.Collection.List;

import java.util.List;

public class CopyOnWriteArrayList {

    static void main() {

        List<Integer> list = new java.util.concurrent.CopyOnWriteArrayList<>(List.of(10,20,30));

        for(int i : list){
            System.out.println("Reading " + i);
            if(i == 20){
                list.add(2,300);
            }
        }
        System.out.println(list);
    }
}
