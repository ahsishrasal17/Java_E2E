package org.ashish.learning.Exception_and_Generics.Exception;

import java.util.HashMap;
import java.util.Map;

class InsufficientFundsException extends  Exception{
    public InsufficientFundsException(String message){
        super(message);
    }
    public InsufficientFundsException(String message, Throwable cause){
        super(message, cause);
    }
}


public class WithdrawDemo {
    private static final Map<String, Double> accounts = new HashMap<>();

    static void withdraw(String id, double amount) throws InsufficientFundsException{
        double balance = accounts.get(id);

        if(amount > balance){
            throw new InsufficientFundsException("Need " + amount + " but only " + balance + " available");
        }
        accounts.put(id, balance-amount);
        System.out.println("Withdrew " + amount + ", balance: " + balance);
    }

    static void main() {
        accounts.put("ACC-1", 5000.0);
        try {
            withdraw("ACC-1", 2000.0);
            withdraw("ACC-1", 7000.0);
        } catch (InsufficientFundsException e){
            System.out.println("Failed " + e.getMessage());
        }
    }
}
