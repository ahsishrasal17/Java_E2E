package org.ashish.learning.ComparatorAndComparable.Comparable;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {

    private String name;
    private double gpa;

    public Student(String name, double gpa){
        this.name = name;
        this.gpa = gpa;
    }

    public String getName(){
        return name;
    }

    public double getGpa(){
        return gpa;
    }

    @Override
    public int compareTo(Student o) {
        return Double.compare(o.getGpa(), this.getGpa());
    }

    public String toString(){
        return this.getGpa() + ": " + this.getName();
    }
}

public class ComparableDemo {

    static void main() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Ashish", 8.1));
        list.add(new Student("Pratik", 9.2));
        list.add(new Student("Darshan", 8.6));
        list.add(new Student("Akshay", 8.1));

        Collections.sort(list);
        System.out.println(list);
    }
}
