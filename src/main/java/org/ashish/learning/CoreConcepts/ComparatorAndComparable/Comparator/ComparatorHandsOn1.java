package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student1{
    public Integer id;
    public String name;

    public Student1(Integer id, String name){
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString(){
        return this.id + ": " + this.name;
    }
}

public class ComparatorHandsOn1 {

    static void main() {
        List<Student1> list = new ArrayList<>();
        list.add(new Student1(2,"Ashish"));
        list.add(new Student1(1,"Pratik"));
        list.add(new Student1(3,"Akshay"));

        Collections.sort(list, (a,b) -> Integer.compare(b.id, a.id));
        System.out.println(list);
    }
}
