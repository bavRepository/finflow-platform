package com.finflow.core;

import com.finflow.core.repository.AccountRepository;

import java.math.BigDecimal;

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

        // --- Тестируем Repository ---
        System.out.println("\n--- Тестируем Repository ---");
        var repository = new AccountRepository();

        // Сохраняем счета
        repository.save(acc1);
        repository.save(acc2);
        repository.save(acc3);

        // Ищем по ID
        System.out.println("Найден счет ID 1: " + repository.findById(1L));
        System.out.println("Счет ID 99 (не существует): " + repository.findById(99L));

        // Выводим все счета
        System.out.println("Все счета: " + repository.findAll());

        // Удаляем счет и выводим после удаления
        repository.deleteById(1L);
        System.out.println("После удаления счета 1: " + repository.findAll());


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