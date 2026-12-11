package org.ashish.learning.Java8;

import java.util.Arrays;
import java.util.List;

public class MethodReferences {

    public static void print(String s){
        System.out.println(s);
    }

    static void main() {
        List<String> students = Arrays.asList("Ashish", "Pratik", "Darshan", "Akshay");
        students.forEach(MethodReferences::print);
    }
}
