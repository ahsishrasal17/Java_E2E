package org.ashish.learning.CoreConcepts.HashcodeAndEquals;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashCodeAndEqualsIssue {

    static void main() {
        Map<Person, String> map = new HashMap<>();
        Person p1 = new Person("Ashish", 1);
        Person p2 = new Person("Pratik", 2);
        Person p3 = new Person("Ashish", 1);

        map.put(p1, "Engineer");
        map.put(p2, "Designer");
        map.put(p3, "Manager");


        System.out.println(map.size());
        System.out.println("Value for p1 " + map.get(p1));
        System.out.println("Value for p3 " + map.get(p3));


    }
}

class Person{
    String name;
    int id;

    Person(String name, int id){
        this.name=name;
        this.id=id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
            return false;
        }
        Person other = (Person) obj;
        return this.id == other.id && Objects.equals(name, other.name);
    }
}
