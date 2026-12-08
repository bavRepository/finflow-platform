package com.finflow.core.service;

import com.finflow.core.Account;
import com.finflow.core.repository.AccountRepository;

import java.math.BigDecimal;

public class AccountService {
    private final AccountRepository repository = new AccountRepository();

    public void transfer(Account from, Account to, BigDecimal amount) {

    }
}
