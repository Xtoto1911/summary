package ru.smirnovkirill.chapternineteen;

public class TestClone implements Cloneable{
    int a;
    double b;

    TestClone cloneTest() {
        try {
            return (TestClone) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Клонирование не разрешено");
            return this;
        }
    }
}
