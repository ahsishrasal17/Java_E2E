package org.ashish.learning.Collection.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {

    static void main() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(0);
        dq.add(1);
        dq.add(2);
        dq.add(3);
        dq.addLast(4);

        System.out.println(dq);
        System.out.println(dq.poll());
        System.out.println(dq.pollLast());
        System.out.println(dq);
    }
}
