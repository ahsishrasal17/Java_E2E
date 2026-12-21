package org.ashish.learning.Collection.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ConcurrentModificationDemo {

    static void main() {
        List<Integer> list = new ArrayList<>(List.of(10,20,30,40));

        Iterator<Integer> i = list.iterator();
        while(i.hasNext()){
            if(i.next() == 20){
                i.remove();
            }
        }
        System.out.println(list);
    }
}
