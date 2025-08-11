package ru.smirnovkirill.chaptertwenty;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> al = new ArrayList<>();
        System.out.println("Начальный размер al: " + al.size());

        al.add("C");
        al.add("A");
        al.add("E");
        al.add("B");
        al.add("D");
        al.add("F");
        al.add(1,"A2");
        System.out.println("Размер al после добавлеия элементов: " + al.size());

        System.out.println("Cодержимое al: " + al);
        al.remove("F");
        al.remove(2);
        System.out.println("Размер al после удаления элементов: " + al.size());
        System.out.println("Содержимое al: " + al);
    }
}
