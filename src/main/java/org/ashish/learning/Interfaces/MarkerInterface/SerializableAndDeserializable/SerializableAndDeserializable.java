package org.ashish.learning.Interfaces.MarkerInterface.SerializableAndDeserializable;


import java.io.*;

class Account implements Serializable{

    private static final long serialVersionUID = 1l;

    String holder;
    double balance;
    transient String pin;

    Account(String holder, double balance, String pin){
        this.holder = holder;
        this.balance = balance;
        this.pin = pin;
    }
}


public class SerializableAndDeserializable {

    static void main() throws IOException, ClassNotFoundException {
        Account original =new Account("Ashish", 5000, "1234");

        try(ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("account.ser"))) {
            out.writeObject(original);
        }

        try(ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("account.ser"))){
            Account copy = (Account) in.readObject();
            System.out.println(copy.holder);
            System.out.println(copy.balance);
            System.out.println(copy.pin);

        }
    }
}
