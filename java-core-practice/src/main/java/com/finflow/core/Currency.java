package com.finflow.core;

public enum Currency {
    // 1. Константы перечисляются в самом начале и вызывают конструктор
    PLN("zł", 2),
    EUR("€", 2),
    USD("$", 2);

    // 2. Объявляем поля (обязательно final)
    private final String symbol;
    private final int decimalPlaces;

    // 3. Конструктор Enum ВСЕГДА приватный (private).
    Currency(String symbol, int decimalPlaces) {
        this.symbol = symbol;
        this.decimalPlaces = decimalPlaces;
    }

    // 4. Геттеры, чтобы получать значения
    public String getSymbol() {
        return symbol;
    }

    public int getDecimalPlaces() {
        return decimalPlaces;
    }
}