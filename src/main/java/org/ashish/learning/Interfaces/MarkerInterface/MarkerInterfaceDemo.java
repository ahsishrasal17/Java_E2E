package org.ashish.learning.Interfaces.MarkerInterface;

interface HighValueAuditable{}

interface Transaction{
    double amount();
}

record UpiPayment(double amount) implements Transaction {}

record WireTransfer(double amount) implements Transaction, HighValueAuditable {}


public class MarkerInterfaceDemo {

    static void process(Transaction txn){
        if(txn instanceof HighValueAuditable){
            System.out.println("Adit Logged: " + txn.amount());
        }
        System.out.println("Processed: " + txn.amount());
    }

    static void main() {
        Transaction upi = new UpiPayment(500);
        Transaction wire = new WireTransfer(100000);

        process(upi);
        process(wire);
    }
}
