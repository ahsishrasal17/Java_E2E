package org.ashish.learning.Collection.List;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {

    static void main() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);

        list.addFirst(0);
        list.addLast(30);

        list.push(null);
        list.offer(40);

        System.out.println(list);

        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.get(3));
        System.out.println(list.peekFirst());
        System.out.println(list.peekLast());
        System.out.println(list.peek());

        list.add(2,60);
        System.out.println(list);
        list.pop();
        System.out.println(list);
    }
}
