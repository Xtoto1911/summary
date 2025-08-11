package ru.smirnovkirill.chaptertwenty;

import java.util.TreeSet;

public class CompDemo {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>(new MyComp());

        ts.add("C");
        ts.add("A");
        ts.add("B");
        ts.add("E");
        ts.add("F");
        ts.add("D");

        for (String el : ts) {
            System.out.println(el + " ");
        }
        System.out.println();
    }
}
