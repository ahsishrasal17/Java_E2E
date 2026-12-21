package org.ashish.learning.Interfaces;


interface Animal{

    int MAX_AGE = 50;

    public abstract void eat();

    void sleep();

    public static void info(){
        System.out.println("This is an Animal Interface");
    }

    public default void run(){
        this.eat();
        System.out.println("Animal is running");
    }
}

class Dog implements Animal {


    @Override
    public void eat() {
        System.out.println("Dog is Eating");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is Sleeping");
    }
}

class Cat implements Animal {


    @Override
    public void eat() {

    }

    @Override
    public void sleep() {

    }
}


public class InterfaceDemo {

    static void main() {
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.eat();
        System.out.println(Animal.MAX_AGE);
        Animal.info();
        dog.run();
    }
}
