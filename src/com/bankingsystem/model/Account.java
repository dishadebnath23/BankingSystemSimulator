package com.bankingsystem.model;

public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public Account(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Initial balance
    }

    // Deposit money (thread-safe)
    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited %.2f into %s (new balance: %.2f)%n", amount, accountNumber, balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw money (thread-safe)
    public synchronized void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Withdrew %.2f from %s (new balance: %.2f)%n", amount, accountNumber, balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance!");
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format("Account[%s - %s, Balance: %.2f]", accountNumber, accountHolderName, balance);
    }
}

