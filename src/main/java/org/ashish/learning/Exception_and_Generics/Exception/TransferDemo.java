package org.ashish.learning.Exception_and_Generics.Exception;

import java.util.HashMap;
import java.util.Map;

public class TransferDemo {
    private static final Map<String, Double> accounts = new HashMap<>();

    static void transfer(String from, String to, double amount){
        Double fromBefore = accounts.get(from);
        Boolean success = false;

        try {
            accounts.put(from, fromBefore - amount);
            System.out.println("Debited " + amount + " from " + from);
            if (!accounts.containsKey(to)){
                throw new IllegalStateException("Account Not Found " + to);
            }
            accounts.put(to, accounts.get(to)+amount);
            System.out.println("Credited " + amount + " to       " + to);
            success = true;
        }catch (IllegalStateException e){
            accounts.put(from, fromBefore);
            System.out.println("Roolled Back" + e.getMessage());
        }finally {
            System.out.println("Transfer " + success);
        }
    }

    static void main() {
        accounts.put("A", 1000.0);
        accounts.put("B", 500.0);
        transfer("A","B", 500.0);
        transfer("A", "Z", 300.0);
        System.out.println("A= " + accounts.get("A") + "B= " + accounts.get("B"));
    }

}
