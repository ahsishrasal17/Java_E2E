package org.ashish.learning.CoreConcepts.ComparatorAndComparable.Comparator;


import java.util.ArrayList;
import java.util.List;

class Student {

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
}

public class ComparatorHandsOn {

    static void main() {

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Ashish", 8.1));
        studentList.add(new Student("Darshan", 7.9));
        studentList.add(new Student("Pratik", 8.2));
        studentList.add(new Student("Akshay", 8.1));
        studentList.sort((o1, o2) -> {
            if(o2.getGpa() - o1.getGpa() > 0){
                return 1;
            }else if(o2.getGpa() - o1.getGpa() < 0){
                return -1;
            }else {
                return o1.getName().compareTo(o2.getName());
            }
        });

        for(Student s : studentList){
            System.out.println(s.getName() + ":" + s.getGpa());
        }

    }
}
