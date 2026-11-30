package org.ashish.learning.Exception_and_Generics.Mini_Project;

import java.util.List;

public class BankService {

    private final Repository<Account> accounts;
    private final Repository<Transaction> transactions;

    public BankService (Repository<Account> accounts, Repository<Transaction> transactions){
        this.accounts = accounts;
        this.transactions = transactions;
    }

    public Account openAccount(String id, String holder, double opening){
        requirePositive(opening);
        Account account = new Account(id, holder, opening);
        accounts.save(account);
        return account;
    }

    public void deposit(String id, double amount){
        requirePositive(amount);
        Account acc = findAccount(id);
        accounts.save(acc.withBalance(acc.balance() + amount));
        record (id, "DEPOSIT", amount, "SUCCESS");
    }

    public void withdraw(String id, double amount) throws InsufficientFundsException {
        requirePositive(amount);
        Account acc = findAccount(id);
        if(acc.balance() < amount){
            record (id, "WITHDRAW", amount, "FAILED");
            throw new InsufficientFundsException(id, acc.balance(), amount);
        }
        accounts.save(acc.withBalance(acc.balance() - amount));
        record (id, "WITHDRAW", amount, "SUCCESS");
    }

    public double getBalance(String id){
        return findAccount(id).balance();
    }

    public List<Transaction> history(){
        return transactions.findAll();
    }

    private Account findAccount(String id){
        return accounts.findById(id).orElseThrow( () -> new AccountNotFoundException(id));
    }

    private void requirePositive(double amount){
        if(amount <= 0){
            throw new InvalidAmountException(amount);
        }
    }

    private void record(String accountId, String type, double amount, String status){
        String txId = "TX=" + (transactions.findAll().size() + 1);
        transactions.save(new Transaction(txId,accountId,type,amount,status));
    }

}
