package com.bankingsystem.service;

import com.bankingsystem.model.Account;
import com.bankingsystem.exception.*;
import com.bankingsystem.util.AccountNumberGenerator;

import java.util.HashMap;
import java.util.Map;

public class BankService {

    // Store accounts by account number
    private Map<String, Account> accounts = new HashMap<>();

    // Create new account
    public Account createAccount(String name) throws InvalidNameException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty!");
        }

        // Generate account number
        String accNumber = AccountNumberGenerator.generate(name);

        // Create Account object
        Account account = new Account(accNumber, name);

        // Put in map
        accounts.put(accNumber, account);

        return account;
    }

    // Deposit money
    public void deposit(String accNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException {

        Account acc = accounts.get(accNumber);

        if (acc == null) {
            throw new AccountNotFoundException("Account not found!");
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive!");
        }

        acc.deposit(amount);
    }

    // Withdraw money
    public void withdraw(String accNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {

        Account acc = accounts.get(accNumber);

        if (acc == null) {
            throw new AccountNotFoundException("Account not found!");
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive!");
        }

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }

        acc.withdraw(amount);
    }

    // Transfer money between accounts
    public void transfer(String fromAcc, String toAcc, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {

        Account src = accounts.get(fromAcc);
        Account dest = accounts.get(toAcc);

        if (src == null) {
            throw new AccountNotFoundException("Source account not found!");
        }

        if (dest == null) {
            throw new AccountNotFoundException("Destination account not found!");
        }

        if (amount <= 0) {
            throw new InvalidAmountException("Transfer amount must be positive!");
        }

        if (src.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance in source account!");
        }

        // Synchronized block to avoid race conditions
        synchronized (src) {
            synchronized (dest) {
                src.withdraw(amount);
                dest.deposit(amount);
            }
        }
    }

    // Show balance
    public double showBalance(String accNumber) throws AccountNotFoundException {

        Account acc = accounts.get(accNumber);

        if (acc == null) {
            throw new AccountNotFoundException("Account not found!");
        }

        return acc.getBalance();
    }

    // Return account object (used in menu later)
    public Account getAccount(String accNumber) throws AccountNotFoundException {

        Account acc = accounts.get(accNumber);

        if (acc == null) {
            throw new AccountNotFoundException("Account not found!");
        }

        return acc;
    }
}

