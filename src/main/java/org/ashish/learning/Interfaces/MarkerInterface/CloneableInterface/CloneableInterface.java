package org.ashish.learning.Interfaces.MarkerInterface.CloneableInterface;


class Address{

    String city;

    Address(String city){
        this.city = city;
    }
}

class Customer implements Cloneable {

    int id;
    Address address;

    Customer(int id, Address address){
        this.id = id;
        this.address = address;
    }

    @Override
    public Customer clone(){
        try{
            return (Customer) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError();
        }
    }
}

public class CloneableInterface {

    static void main() {
        Customer c1 = new Customer(1, new Address("Pune"));
        Customer c2 = c1.clone();

        c2.id=2;
        c2.address.city = "Bangalore";

        System.out.println(c1.id);
        System.out.println(c1.address.city);
    }

}
