package org.ashish.learning.Collection.Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {

    static void main() {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack);
    }
}
