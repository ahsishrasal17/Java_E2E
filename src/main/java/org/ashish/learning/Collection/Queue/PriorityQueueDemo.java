package org.ashish.learning.Collection.Queue;

import org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator.Comparator;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {

    static void main() {
        Queue<Integer> pq = new PriorityQueue<>();
        pq.add(20);
        pq.add(10);
        pq.add(30);
        pq.add(40);
        System.out.println(pq);
        System.out.println(pq.poll());
    }
}
