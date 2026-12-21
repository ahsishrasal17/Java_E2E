package org.ashish.learning.CoreConcepts.HashcodeAndEquals;


import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
        {
            return true;
        }
        if (!(o instanceof Employee e))
        {
            return false;
        }
        return id == e.id && Objects.equals(name, e.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

}


public class HashCodeAndEqualsDemo {

    static void main() {

        Set<Employee> emp = new HashSet<>();
        emp.add(new Employee(1, "Ashish"));
        emp.add(new Employee(2, "Pratik"));
        emp.add(new Employee(1, "Akshay"));

        System.out.println(emp.size());
        System.out.println(emp.contains(new Employee(2, "Pratik")));
        System.out.println(new Employee(1,"A").equals(new Employee(1, "B")));
        System.out.println(new Employee(1, "A").hashCode() == new Employee(1, "B").hashCode());
    }
}
