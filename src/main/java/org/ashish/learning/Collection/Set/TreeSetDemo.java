package org.ashish.learning.Collection.Set;


import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class Student implements Comparable<Student>{
    int id;
    String name;

    Student(int id, String name){
        this.id  = id;
        this.name = name;
    }

    @Override
    public int compareTo(Student other){
        int result =  this.name.compareTo(other.name);
        if(result != 0){
            return result;
        }
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString(){
        return id + " : " + name;
    }

}

public class TreeSetDemo {

    static void main() {

        Set<Student> set = new TreeSet<>();
        set.add(new Student(1, "Ashish"));
        set.add(new Student(2, "Pratik"));
        set.add(new Student(3, "Ashish"));

        System.out.println(set);
    }
}
