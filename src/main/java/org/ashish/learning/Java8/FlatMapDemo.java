package org.ashish.learning.Java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FlatMapDemo {

    static void main() {
             Employee2 e1 = new Employee2(1,"Ashish", List.of("Pune", "Mumbai", "Bangalore"));
             Employee2 e2 = new Employee2(2, "Pratik", List.of("Bangalore", "Calcutta", "Hyderabad"));
             Employee2 e3 = new Employee2(3, "Akshay", List.of("Pune", "Nagpur"));

             List<Employee2> employee2List = new ArrayList<>();
             employee2List.add(e1);
             employee2List.add(e2);
             employee2List.add(e3);

        System.out.println(employee2List);
        System.out.println();

        List<Integer> result = employee2List.stream()
                .map(emp -> emp.getId())
                .collect(Collectors.toList());

        System.out.println("EMployee Id: " + result);

        List<List<String>> result1 = employee2List.stream()
                .map(emp -> emp.getCitiesWorkedIn())
                .collect(Collectors.toList());

        System.out.println("Total cities List: " + result1);

        Set<List<String>> result2 = employee2List.stream()
                .map(emp -> emp.getCitiesWorkedIn())
                .collect(Collectors.toSet());

        System.out.println("Total cities Set: " + result2);

        Set<String> flatennedMap = employee2List.stream()
                .flatMap(emp -> emp.getCitiesWorkedIn().stream())
                .collect(Collectors.toSet());

        System.out.println("Flatenned map is: " + flatennedMap);
                
    }

}

class Employee2{

    private int id;
    private String name;
    private List<String> citiesWorkedIn;


    public Employee2(int id, String name, List<String> citiesWorkedIn) {
        this.id = id;
        this.name = name;
        this.citiesWorkedIn = citiesWorkedIn;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getCitiesWorkedIn() {
        return citiesWorkedIn;
    }

    public void setCitiesWorkedIn(List<String> citiesWorkedIn) {
        this.citiesWorkedIn = citiesWorkedIn;
    }

    @Override
    public String toString() {
        return "Employee2{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", citiesWorkedIn=" + citiesWorkedIn +
                '}';
    }
}
