package com.finflow.core.repository;

import com.finflow.core.Account;

import java.util.*;

public class AccountRepository implements Repository<Account, Long> {

    // Наша "база данных" в памяти
    private final Map<Long, Account> database = new HashMap<>();

    @Override
    public Account save(Account account) {
        // TODO: положи счет в базу по ключу account.id() и верни его
        database.put(account.id(), account);
        return account;
    }

    @Override
    public Optional<Account> findById(Long id) {
        // TODO: достань счет из базы по id.
        // Оберни результат в Optional.ofNullable(), чтобы избежать NullPointerException
        // Обарачиваем в Optional.ofNullable() и если будет Null он вернет Optional.empty()
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<Account> findAll() {
        // TODO: верни список всех счетов.
        // Подсказка: database.values() возвращает коллекцию счетов.
        // Оберни её в new ArrayList<>(...)
        return new ArrayList<>(database.values());
    }

    @Override
    public void deleteById(Long id) {
        // TODO: удали счет из базы по id
        database.remove(id);
    }
}