package org.ashish.learning.Exception_and_Generics.Generics;

import java.util.ArrayList;
import java.util.List;

public class PecsDemo {
    interface BankingEntity{
        int getId();
    }

    static class Account implements BankingEntity {
        private int id;
        Account(int id){
            this.id = id;
        }
        public int getId(){
            return id;
        }
    }

    static class SavingsAccount extends Account{
        public SavingsAccount(int id){
            super(id);
        }
    }

    static void printIds(List< ? extends BankingEntity> source){
        for(BankingEntity e : source){
            System.out.println("Entity id: " + e.getId());
        }
        //source.add(new Account(9)); -> COMPILE ERROR: exact subtype unknown
    }

    static void addDefaults(List<? super Account> sink){
        sink.add(new Account(10));
        // Account a = sink.get(0); -> COMPILE ERROR: get() only returns Object
    }

    static void main() {
        List<SavingsAccount> savings = new ArrayList<>();
        savings.add(new SavingsAccount(5));
        printIds(savings);

        List<BankingEntity> entities = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        addDefaults(entities);               // accepted via ? super
        addDefaults(objects);
        System.out.println("Entities: " + entities.size() + ", Objects: " + objects.size());

    }

}
