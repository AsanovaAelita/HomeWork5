package org.example.constructor;

public class Account {
    private String accountNumber;
    private double balance;


    public Account(String accountNumber, double balance) {

        if (accountNumber == null || accountNumber.isEmpty()) {
            System.out.println("Error: Account number cannot be null or empty.");
            return;
        }

        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative.");
            return;
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

}


