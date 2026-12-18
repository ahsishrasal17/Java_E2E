package org.ashish.learning.Collection.Map.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheDemo<K,V> extends LinkedHashMap<K,V> {

    private int capacity;

    public LRUCacheDemo(int capacity){
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    static void main() {

        LRUCacheDemo<String, Integer> lru = new LRUCacheDemo<>(3);
        lru.put("Ashish",90);
        lru.put("Pratik",95);
        lru.put("Akshay",89);
        lru.put("Darshan",92);

        System.out.println(lru);

    }
}
