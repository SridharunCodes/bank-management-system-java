package service;

import model.Account;
import java.util.ArrayList;

public class BankService {

    ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully");
    }

    public Account findAccount(int accountNumber) {

        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }

        return null;
    }
    public void viewAllAccounts() {

    if(accounts.isEmpty()) {
        System.out.println("No accounts available");
        return;
    }

    System.out.println("\n--- Account List ---");

    for(Account acc : accounts) {

        System.out.println(
            "Account Number: " + acc.getAccountNumber() +
            " | Name: " + acc.getName() +
            " | Balance: " + acc.getBalance()
        );

    }
}

}