/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atmlab;

/**
 *
 * @author vvtat
 */

import java.util.InputMismatchException;
import java.util.Scanner;

// Custom checked exception for invalid amounts
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

public class ATMLab {
    private static int balance = 0; // current balance

    static int readMenuChoice(Scanner sc) {
        while (true) {
            System.out.print("Choose [1] Deposit  [2] Withdraw  [3] Check Balance  [4] Exit : ");
            try {
                int choice = sc.nextInt();
                if (choice >= 1 && choice <= 4) return choice;
                System.out.println("Please choose 1, 2, 3 or 4.");
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number like 1, 2, 3, or 4.");
                sc.next();
            }
        }
    }

    // Deposit (TODO-1)
    static void deposit(int amount) throws InvalidAmountException {
        // TODO-1: validate amount > 0; else throw InvalidAmountException
        
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance = " + balance);
    }

    // Withdraw (TODO-2 and TODO-3)
    static void withdraw(int amount) throws InvalidAmountException {
        // TODO-2: if amount <= 0 throw InvalidAmountException
        // TODO-3: if amount > balance, print Insufficient funds and return
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance = " + balance);
    }

    static int readAmount(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a whole number amount (e.g., 10, 25, 100).");
                sc.next();
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Welcome to the ATM Mini‑App!");
        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                int choice = readMenuChoice(sc);
                switch (choice) {
                    case 1:
                        int damount = readAmount(sc, "Deposit amount: ");
                        try {
                            // TODO-4: call deposit(damount) and catch InvalidAmountException
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2:
                        int wamount = readAmount(sc, "Withdraw amount: ");
                        try {
                            // TODO-5: call withdraw(wamount) and catch InvalidAmountException
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.println("Current balance = " + balance);
                        break;
                    case 4:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                }
            }
        }
    }
}
