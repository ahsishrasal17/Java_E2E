package org.ashish.learning.DataStructure.String;

class Student{

    String name;
    String address;
    int standard;
    int rollNo;
}


public class StringDemo {



    static void main() {

        Student student = new Student();
        student.name = "Ashish";
        student.address = "India";
        student.standard = 10;
        student.rollNo = 20;

        System.out.println(student.name);


        String name1  = "Ashish";
        String name2 = new String("Ashish");

        System.out.println(name1 == name2);
        System.out.println(name1.equals(name2));
    }
}
