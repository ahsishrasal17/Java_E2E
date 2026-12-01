package org.ashish.learning.Exception_and_Generics.Mini_Project;

public class InsufficientFundsException extends Exception{

    private final double balance;
    private final double requested;

    public InsufficientFundsException(String accountId, double balance, double requested){
        super("Account " + accountId + " has " + balance + " but " + requested + " was requested");
        this.balance = balance;
        this.requested = requested;
    }

    public InsufficientFundsException(String message, Throwable cause){
        super(message, cause);
        this.balance = 0;
        this.requested = 0;
    }

    public double getBalance(){
        return balance;
    }

    public double getRequested(){
        return requested;
    }
}
