package org.ashish.learning.Exception_and_Generics.Mini_Project;

public record Account(String id, String holder, double balance){

    public Account withBalance(double newBalance){
        return new Account(id, holder, newBalance);
    }
}
