package ru.smirnovkirill.chaptersix;

public class Stack {
    private int[] stack = new int[10];
    private int tos;

    public Stack() {
        tos = -1;
    }

    public void push(int item) {
        if(tos == 9) {
            System.out.println("Стек полон");
        }else {
            stack[++tos] = item;
        }
    }

    public int pop() {
        if(tos < 0) {
            System.out.println("Стек пустой");
            return 0;
        } else {
            return  stack[tos--];
        }
    }
}
