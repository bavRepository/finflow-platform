package com.finflow.core.repository;

import com.finflow.core.Account;
import java.util.*;

public class AccountRepository implements Repository<Account, Long> {

    // Наша "база данных" в памяти
    private final Map<Long, Account> database = new HashMap<>();

    @Override
    public Account save(Account account) {
        // TODO: положи счет в базу по ключу account.id() и верни его
        return null;
    }

    @Override
    public Optional<Account> findById(Long id) {
        // TODO: достань счет из базы по id.
        // Оберни результат в Optional.ofNullable(), чтобы избежать NullPointerException
        return Optional.empty();
    }

    @Override
    public List<Account> findAll() {
        // TODO: верни список всех счетов.
        // Подсказка: database.values() возвращает коллекцию счетов.
        // Оберни её в new ArrayList<>(...)
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: удали счет из базы по id
    }
}