package org.ashish.learning.Java8;


interface Employee {
    String getName();
}

public class FunctionalInterfaceDemo {
    static void main() {
        Employee employee = () -> "Software Engineer";
        System.out.println(employee.getName());
    }
}
