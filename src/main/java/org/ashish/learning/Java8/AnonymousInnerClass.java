package org.ashish.learning.Java8;


interface Employee1{
     String getSalary();
     String getDesignation();
}

public class AnonymousInnerClass {
    static void main() {
        Employee1 employee1 = new Employee1() {
            @Override
            public String getSalary() {
                return "100";
            }

            @Override
            public String getDesignation() {
                return "Software Engineer";
            }
        };
        System.out.println(employee1.getDesignation() + " : " + employee1.getSalary());
    }
}
