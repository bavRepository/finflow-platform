package com.finflow.core.service;

import com.finflow.core.Account;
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

        repository.save(new Account(from.id(), from.ownerName(), from.balance().subtract(amount), from.currency()));
        repository.save(new Account(to.id(), to.ownerName(), to.balance().add(amount), to.currency()));
    }
}
