package org.ashish.learning.Collection.Map.WeakHashMap;

import java.lang.ref.WeakReference;

public class WeakReferenceDemo {
    static void main() {
        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("iphone", "18 pro max"));
        System.out.println(phoneWeakReference.get());
        System.gc();
        try{
            Thread.sleep(10000);
        }catch (Exception ignored){

        }
        System.out.println(phoneWeakReference.get());
    }

}

class Phone{
    String name;
    String model;

    public Phone(String name, String model) {
        this.name = name;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "name='" + name + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
