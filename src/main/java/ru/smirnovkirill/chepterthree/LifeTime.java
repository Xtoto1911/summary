package ru.smirnovkirill.chepterthree;

public class LifeTime {
    public static void main(String[] args) {
        int x;

        for(x = 0 ; x < 3; x++) {
            int y = -1;
            System.out.println("Значение y равно " + y);
            y = 100;
            System.out.println("Теперь значение y равно " + y);
        }
    }
}
