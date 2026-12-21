package org.ashish.learning.Collection.Map.HashMap;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

    static void main() {
        Map<String, Integer> map = new HashMap<>();
        map.put("Ashish", 28);
        map.put("Pratik", 26);
        map.put("Ashish",29);
        map.put(null, 30);

        System.out.println(map.get("Ashish"));
        System.out.println(map.size());
        System.out.println(map.containsKey("Darshan"));
        System.out.println(map.get(null));
        System.out.println();


        Map<Integer, String> map1 = new HashMap<>();
        map1.put(31,"Ashish");
        map1.put(2,"Akshay");
        map1.put(19,"Pratik");
        map1.put(null,"Akash");


        System.out.println(map1.get(31));
        System.out.println(map1.get(100));
        System.out.println(map1.containsKey(19));
        System.out.println(map1.containsValue("Darshan"));
        System.out.println(map1.get(null));
        System.out.println();

        map1.put(31,"Unknwon");
        System.out.println(map1.get(31));
        System.out.println();


        Set<String> keys = map.keySet();
        for(String s : keys){
            System.out.println(map.get(s));
        }
        System.out.println();

        for(Map.Entry<Integer,String> entry : map1.entrySet()){
            System.out.println((entry));
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map1);
        System.out.println();


    }
}
