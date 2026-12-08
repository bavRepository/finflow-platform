package com.finflow.core.service;

import com.finflow.core.Account;
import com.finflow.core.Currency;
import com.finflow.core.exception.CurrencyMismatchException;
import com.finflow.core.exception.InsufficientFundsException;
import com.finflow.core.repository.AccountRepository;

import java.math.BigDecimal;

public class AccountService {
    private final AccountRepository repository = new AccountRepository();

    public void transfer(Account from, Account to, BigDecimal amount) {

        if (from.currency() != to.currency()) {
            throw new CurrencyMismatchException("Currency mismatch: cannot transfer between different currencies");
        }
        if (from.balance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds to complete the transfer");
        }

        Account acc4 = new Account(4L, "Pih", from.balance().subtract(amount), Currency.EUR);
        Account acc5 = new Account(5L, "George", from.balance().add(amount), Currency.EUR);
        repository.save(acc4);
        repository.save(acc5);
    }
}
