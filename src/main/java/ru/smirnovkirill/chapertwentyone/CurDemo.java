package ru.smirnovkirill.chapertwentyone;

import java.util.Currency;
import java.util.Locale;

public class CurDemo {
    public static void main(String[] args) {
        Currency c = Currency.getInstance(Locale.US);
        System.out.println("Символ: " + c.getSymbol());
        System.out.println("Стандартное кол-во цифр после десятичной точки: " + c.getDefaultFractionDigits());
    }
}
