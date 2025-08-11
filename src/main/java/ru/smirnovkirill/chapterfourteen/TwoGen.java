package ru.smirnovkirill.chapterfourteen;

public class TwoGen<T, V> {
    T ob1;
    V ob2;

    TwoGen(T o1, V o2){
        ob1 = o1;
        ob2 = o2;
    }

    public void showTypes() {
        System.out.println("Типом T является " + ob1.getClass().getName());
        System.out.println("Типом V является " + ob2.getClass().getName());
    }

    public T getOb1() {
        return ob1;
    }

    public V getOb2() {
        return ob2;
    }
}
