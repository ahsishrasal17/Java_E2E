package org.ashish.learning.OOPS.Inheritance;


interface A{

    default void sayHello(){
        System.out.println("Hello From A");
    }
}

interface B{

    default void sayHello(){
        System.out.println("Hello From B");
    }
}


public class MultipleInheritance implements A,B{
    static void main() {
        MultipleInheritance abc = new MultipleInheritance();
        abc.sayHello();
    }

    @Override
    public void sayHello() {
        A.super.sayHello();
    }
}
