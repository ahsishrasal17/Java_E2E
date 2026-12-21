package org.ashish.learning.Collection.Stack;

import java.util.Stack;

public class StackDemo {

    static void main() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        System.out.println(stack.firstElement());
        System.out.println(stack.search(10));
    }
}
