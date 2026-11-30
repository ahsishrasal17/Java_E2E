package org.ashish.learning.Exception_and_Generics.Mini_Project;

import java.util.List;

public class BankDemo {

    static void main() {

        Repository<Account> accountRepo = new InMemoryRepository<>(Account::id);
        Repository<Transaction> transactionRepo = new InMemoryRepository<>(Transaction::id);
        BankService bank = new BankService(accountRepo, transactionRepo);

        try{
            Account acc = bank.openAccount("ACC-01", "Ashish", 5000.00);
            System.out.println("Opened: " + acc);

            try{
                bank.withdraw("ACC-01", 2000.0);
                System.out.println("Withdraw done. New Balance: " + bank.getBalance("ACC-01"));
                bank.withdraw("ACC-01", 9000.0);
            }catch(InsufficientFundsException e){
                System.out.println("Refused: " + e.getMessage());
            }

            try {
                bank.deposit("ACC-01", -500.0);
            }catch(InvalidAmountException e){
                System.out.println("Refused: " + e.getMessage());
            }

            try {
                bank.deposit("ACC-02", 185000.0);
            }catch(AccountNotFoundException e){
                System.out.println("Refused: " + e.getMessage());
            }

            List<Transaction> history = bank.history();
            for(Transaction tx : history){
                System.out.println(tx);
            }
        }finally {
            System.out.println("Demo finished..Finally always Runs" );
        }
    }
}
