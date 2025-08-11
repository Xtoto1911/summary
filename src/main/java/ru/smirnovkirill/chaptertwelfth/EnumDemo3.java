package ru.smirnovkirill.chaptertwelfth;

public class EnumDemo3 {
    public static void main(String[] args) {
        Apple ap;
        System.out.println("Яблоки сорта Winesap стоят" + Apple.WINESAP.getPrice() + " центов.\n");
        System.out.println("Цены на все сорта яблок:");
        for(Apple a : Apple.values()) {
            System.out.println("Яблоки сорта " + a + " стоят " + a.getPrice() + " центов.");
        }
    }
}
