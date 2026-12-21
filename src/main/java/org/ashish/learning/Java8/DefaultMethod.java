package org.ashish.learning.Java8;

interface Parent{

    default void sayHello(){
        System.out.println("Hello from parent");
    }
}

class Child implements Parent{

    @Override
    public void sayHello(){
        System.out.println("Hello from child");
    }

}

public class DefaultMethod {
    static void main() {
        Parent parent = new Child();
        parent.sayHello();
    }
}
