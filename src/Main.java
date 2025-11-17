//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.bankingsystem;

import com.bankingsystem.exception.*;
import com.bankingsystem.model.Account;
import com.bankingsystem.service.BankService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        System.out.println("====================================");
        System.out.println("     WELCOME TO BANKING SYSTEM");
        System.out.println("====================================");

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show Balance");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1": // create account
                    try {
                        System.out.print("Enter full name: ");
                        String name = sc.nextLine();
                        Account acc = bank.createAccount(name);

                        System.out.println("Account created successfully!");
                        System.out.println("Account Number: " + acc.getAccountNumber());

                    } catch (InvalidNameException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2": // deposit
                    try {
                        System.out.print("Enter account number: ");
                        String accNo = sc.nextLine();

                        System.out.print("Enter amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        bank.deposit(accNo, amount);
                        System.out.println("Deposit successful!");

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    } catch (AccountNotFoundException | InvalidAmountException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "3": // withdraw
                    try {
                        System.out.print("Enter account number: ");
                        String accNo = sc.nextLine();

                        System.out.print("Enter amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        bank.withdraw(accNo, amount);
                        System.out.println("Withdrawal successful!");

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    } catch (AccountNotFoundException | InvalidAmountException | InsufficientBalanceException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "4": // transfer
                    try {
                        System.out.print("From account: ");
                        String from = sc.nextLine();

                        System.out.print("To account: ");
                        String to = sc.nextLine();

                        System.out.print("Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        bank.transfer(from, to, amount);
                        System.out.println("Transfer successful!");

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    } catch (AccountNotFoundException | InvalidAmountException | InsufficientBalanceException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "5": // show balance
                    try {
                        System.out.print("Enter account number: ");
                        String accNo = sc.nextLine();

                        double bal = bank.showBalance(accNo);
                        System.out.println("Current Balance: " + bal);

                    } catch (AccountNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "6": // exit
                    System.out.println("Thank you for using the Banking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
