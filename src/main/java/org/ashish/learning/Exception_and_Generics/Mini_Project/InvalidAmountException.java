package org.ashish.learning.Exception_and_Generics.Mini_Project;

public class InvalidAmountException extends RuntimeException{

    public InvalidAmountException(double amount){
        super("Amount must be positive but was " + amount);
    }
}
