package com.finflow.core;

import java.math.BigDecimal;

public record Account(Long id, String ownerName, BigDecimal balance, Currency currency) {

    // Компактный конструктор (без круглых скобок!)
    public Account {
        // 1. Проверка id (не должен быть null)
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }

        // 2. Проверка ownerName (не null и не пустой/пробелы)
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be null or blank");
        }

        // 3. Проверка balance (не null и не меньше нуля)
        // Вспомни теорию: у BigDecimal нельзя использовать < 0, нужен compareTo!
        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be null or negative");
        }

        // 4. Проверка currency (не null)
        if (currency == null) {
            throw new IllegalArgumentException("Currency cannot be null");
        }
    }
}
