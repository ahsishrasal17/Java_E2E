package org.ashish.learning.Java8;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

class Student1{

    private int id;
    private String name;

    public Student1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString(){
        return this.id + " : " + this.name;
    }
}

public class FunctionInterfaceHandsOn {

    static void main() {
        Function<String, String> f1 = s -> s.substring(0,3);
        Function<List<Student1>, List<Student1>> studentsWithVipAsPrefix = li -> {
            List<Student1> arr = new ArrayList<>();
            for(Student1 s: li){
                if(f1.apply(s.getName().toLowerCase()).equals("ash")){
                    arr.add(s);
                }
            }
            return arr;
        };

        Student1 s1 = new Student1(1, "Ashish");
         Student1 s2 = new Student1(2, "Pratik");
         Student1 s3 = new Student1(3, "Akshay");

         List<Student1> students = Arrays.asList(s1,s2,s3);
        List<Student1> result = studentsWithVipAsPrefix.apply(students);
        System.out.println(result);

    }
}
