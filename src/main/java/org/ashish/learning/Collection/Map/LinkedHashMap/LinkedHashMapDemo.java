package org.ashish.learning.Collection.Map.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

    static void main() {

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Ashish",20);
        linkedHashMap.put("Pratik",10);
        linkedHashMap.put("Akshay",30);

        for(Map.Entry<String, Integer> entry : linkedHashMap.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
