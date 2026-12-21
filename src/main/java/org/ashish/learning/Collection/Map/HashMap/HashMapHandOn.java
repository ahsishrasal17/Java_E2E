package org.ashish.learning.Collection.Map.HashMap;

import java.util.*;

public class HashMapHandOn {

    static void main() {

        Map<String, Integer> map = new HashMap<>();
        map.put("ACC001", 1000);
        map.put("ACC002", 2000);
        map.put("ACC003", 500);

        map.putIfAbsent("ACC003", 1000);
        map.merge("ACC003", 1000, Integer::sum);
        System.out.println(map);

        System.out.println(map.computeIfPresent("ACC003", (k,v) -> v - 200));


        Map<String, List<String>> txn = new HashMap<>();
        txn.computeIfAbsent("ACC101", k -> new ArrayList<>(Arrays.asList("TXN1","TXN2")));
        System.out.println(txn);
    }
}
