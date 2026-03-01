package org.example.polymorphism;

public class CheckingAccount extends BankAccount{
    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {

        double fee = 5;

        if (amount + fee > balance) {
            System.out.println("Insufficient funds including fee!");
        } else {
            balance -= (amount + fee);
            System.out.println("Checking withdrawal: " + amount + " (Fee: 5)"); //Fee-комиссия
        }
    }
}
