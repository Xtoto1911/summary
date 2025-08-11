package ru.smirnovkirill.chaptertwenty;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<>();
        ll.add("F");
        ll.add("B");
        ll.add("D");
        ll.add("E");
        ll.add("C");
        ll.addLast("Z");
        ll.addFirst("A");
        ll.add(1,"A2");
        System.out.println("Исходное содержимое ll: " + ll);

        ll.remove("F");
        ll.remove(2);

        System.out.println("Содержимое ll после удаления: " + ll);

        ll.removeFirst();
        ll.removeLast();

        System.out.println("Содержимое ll после удаления первого и последнего: " + ll);

        String val = ll.get(2);
        ll.set(2, val + " изменено");

        System.out.println("Содержимое ll после изменения: " + ll);
    }
}
