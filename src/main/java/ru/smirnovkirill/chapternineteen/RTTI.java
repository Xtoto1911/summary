package ru.smirnovkirill.chapternineteen;

public class RTTI {
    public static void main(String[] args) {
        X x = new X();
        Y y = new Y();
        Class<?> clObj;

        clObj = x.getClass();
        System.out.println("x - объект тип " + clObj.getName());

        clObj = y.getClass();
        System.out.println("y - объект типа" + clObj.getName());

        clObj = clObj.getSuperclass();
        System.out.println("Суперклассом y является " + clObj.getName());
    }
}
