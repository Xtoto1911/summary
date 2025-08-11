package ru.smirnovkirill.chapterfourteen;

public class Gen<T> {
    T ob;

    Gen(T o) {
        ob = o;
    }

    public T getOb() {
        return ob;
    }

    void showType() {
        System.out.println(ob.getClass().getName());
    }
}
