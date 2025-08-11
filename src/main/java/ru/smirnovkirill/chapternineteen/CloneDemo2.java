package ru.smirnovkirill.chapternineteen;

public class CloneDemo2 {
    public static void main(String[] args) {
        TestClone x1 = new TestClone();
        TestClone x2;

        x1.a = 10;
        x1.b = 20.98;
        //Не хотит напрямую клонировать
        //x2 = x11.clone();
    }
}
