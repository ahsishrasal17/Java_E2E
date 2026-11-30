package org.ashish.learning.Exception_and_Generics.Mini_Project;

public class AccountNotFoundException extends RuntimeException{

    public AccountNotFoundException(String accountId){
        super("Account not found " + accountId);
    }
}
