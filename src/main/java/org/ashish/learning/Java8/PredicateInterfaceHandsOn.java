package org.ashish.learning.Java8;

import java.util.function.Predicate;

class Student{
    String name;
    int id;

    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class PredicateInterfaceHandsOn {

    static void main() {
        Student s1 = new Student("Ashish", 1);
        Student s2 = new Student("Pratik", 2);
        Predicate<Student> studentPredicate = x -> x.getId() > 1;
        System.out.println(studentPredicate.test(s1));
    }
}
