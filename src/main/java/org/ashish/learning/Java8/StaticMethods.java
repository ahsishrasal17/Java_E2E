package org.ashish.learning.Java8;


interface C{

    static void sayHello(){
        System.out.println("Interface method run");
    }
}

public class StaticMethods implements C {


    static void sayHello(){
        System.out.println("Class method run");
    }

    static void main() {
        StaticMethods obj = new StaticMethods();
        C.sayHello();
        StaticMethods.sayHello();
    }

}
