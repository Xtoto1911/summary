package ru.smirnovkirill.chapternineteen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ParseDemo {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader( new
                InputStreamReader(System.in,System.console().charset()));
        String str;
        int i;
        int sum = 0;

        System.out.println("Вводите числа или 0 для выхода");

        do {
            try {
                str = br.readLine();
                i = Integer.parseInt(str);
            }catch (NumberFormatException exc) {
                System.out.println("Недопустимый формат");
                i = 0;
            } catch (IOException e) {
                System.out.println("Недопустимый формат");
                i = 0;
            }
            sum += i;
            System.out.println("Текущая сумма: " + sum);
        } while (i != 0);
    }
}
