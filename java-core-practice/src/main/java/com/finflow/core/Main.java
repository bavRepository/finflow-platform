package com.finflow.core;

import com.finflow.core.exception.CurrencyMismatchException;
import com.finflow.core.exception.InsufficientFundsException;
import com.finflow.core.repository.AccountRepository;
import com.finflow.core.service.AccountService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        // 1. Create 2-3 accounts
        Account acc1 = new Account(1L, "Alice", new BigDecimal("100.50"), Currency.USD);
        Account acc2 = new Account(2L, "Bob", new BigDecimal("250.00"), Currency.USD);
        Account acc3 = new Account(3L, "Charlie", new BigDecimal("500.00"), Currency.EUR);

        // 2. Print accounts to console
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);

        System.out.println("--- Balance summ ---");

        // 3. Addition logic
        // First, check if currencies match (compare Enum using ==)
        if (acc1.currency() == acc2.currency()) {

            // Create a variable using var
            var totalBalance = acc1.balance().add(acc2.balance());

            // Print the result
            System.out.println("Total balance: " + totalBalance + " " + acc1.currency());
        } else {
            System.out.println("Error: Account currencies do not match!");
        }

        // --- Testing Repository ---
        System.out.println("\n--- Testing Repository ---");
        var repository = new AccountRepository();

        // Save accounts
        repository.save(acc1);
        repository.save(acc2);
        repository.save(acc3);

        // Find by ID
        System.out.println("Found account ID 1: " + repository.findById(1L));
        System.out.println("Account ID 99 (does not exist): " + repository.findById(99L));

        // Print all accounts
        System.out.println("All accounts: " + repository.findAll());

        // Delete account and print after deletion
        repository.deleteById(1L);
        System.out.println("After deleting account 1: " + repository.findAll());


        // --- Testing AccountService (Exception handling) ---
        System.out.println("\n--- Testing AccountService ---");
        AccountService service = new AccountService();

        // 1. Successful transfer
        try {
            System.out.println("Attempting to transfer 50 USD from Alice to Bob...");
            service.transfer(acc1, acc2, new BigDecimal("50.00"));
            System.out.println("Transfer completed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 2. Failed transfer (Insufficient funds)
        try {
            System.out.println("\nAttempting to transfer 1000000 USD (should fail)...");
            service.transfer(acc1, acc2, new BigDecimal("1000000.00"));
        } catch (InsufficientFundsException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        // 3. Failed transfer (Currency mismatch)
        try {
            System.out.println("\nAttempting to transfer USD to EUR (should fail)...");
            service.transfer(acc1, acc3, new BigDecimal("10.00"));
        } catch (CurrencyMismatchException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

    }

    public static String processTransaction(Object obj) {
        return switch (obj) {
            case Account a -> "Account detected " + a.ownerName();
            case Currency c -> "Currency detected " + c.getSymbol();
            case null -> "Transaction is Null";
            default -> "Unknown transaction type " + obj.getClass().getSimpleName();
        };
    }
}