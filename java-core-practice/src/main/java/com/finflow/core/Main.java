package com.finflow.core;

import java.math.BigDecimal;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {

        // 1. Создаем 2-3 счета
        Account acc1 = new Account(1L, "Alice", new BigDecimal("100.50"), Currency.USD);
        Account acc2 = new Account(2L, "Bob", new BigDecimal("250.00"), Currency.USD);
        Account acc3 = new Account(3L, "Charlie", new BigDecimal("500.00"), Currency.EUR); // Для проверки разных валют

        // 2. Выводим счета в консоль
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);

        System.out.println("--- Сумма балансов ---");

        // 3. Логика сложения
        // Сначала проверяем, что валюты совпадают (сравниваем Enum через ==)
        if (acc1.currency() == acc2.currency()) {

            // Создаем переменную с помощью var
            var totalBalance = acc1.balance().add(acc2.balance());

            // Выводим результат
            System.out.println("Total balance: " + totalBalance + " " + acc1.currency());
        } else {
            System.out.println("Ошибка: Валюты счетов не совпадают!");
        }

    }
}