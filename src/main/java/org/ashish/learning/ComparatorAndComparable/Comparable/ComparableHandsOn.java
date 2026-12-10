package org.ashish.learning.ComparatorAndComparable.Comparable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student1 implements Comparable<Student1>{

    private int id;
    private String name;

    public Student1(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    @Override
    public int compareTo(Student1 other) {
            return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString(){
        return this.id + ": " + this.name;
    }
}

public class ComparableHandsOn {

    static void main() {

        List<Student1> list = new ArrayList<>();
        list.add(new Student1(2,"Ashish"));
        list.add(new Student1(4,"Pratik"));
        list.add(new Student1(3, "Akshay"));
        list.add(new Student1(1,"Darshan"));

        list.sort(null);
        System.out.println("By Id (Comparable): " + list);

        list.sort((a,b) -> b.getName().compareTo(a.getName()));
        System.out.println("By desc name (Comparator): " + list);
    }

}
