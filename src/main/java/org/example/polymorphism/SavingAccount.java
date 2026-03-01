package org.example.polymorphism;

public class SavingAccount extends BankAccount{
    public SavingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount > 1000) {
            System.out.println("Withdrawal limit exceeded for Savings Account!");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Savings withdrawal: " + amount);
        }
    }
}
